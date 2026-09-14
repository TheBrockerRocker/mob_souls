package net.brocker.mob_souls;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.serialization.Codec;
import net.brocker.mob_souls.command.PowerCommand;
import net.brocker.mob_souls.power.*;
import net.brocker.mob_souls.power.mob.BlazePower;
import net.brocker.mob_souls.power.mob.ChickenPower;
import net.brocker.mob_souls.power.mob.SpiderPower;
import net.brocker.mob_souls.power.mob.StriderPower;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.brocker.mob_souls.MobPowerId.POWER_ID;

public class mobSouls implements ModInitializer {
	public static final String MOD_ID = "mob_souls";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		MobTotemItem.registerAll();

		PayloadTypeRegistry.serverboundPlay().register(PrimaryAbilityPayload.TYPE, PrimaryAbilityPayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(SecondaryAbilityPayload.TYPE, SecondaryAbilityPayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(MountAbilityPayload.TYPE, MountAbilityPayload.CODEC);

		PayloadTypeRegistry.clientboundPlay().register(PowerSyncPayload.TYPE, PowerSyncPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PrimaryAbilityPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			MobPower power = PlayerPowerTracker.getPower(player);
			if (power != null) {
				power.onPrimary(player);
			}
		});
		ServerPlayNetworking.registerGlobalReceiver(SecondaryAbilityPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			MobPower power = PlayerPowerTracker.getPower(player);
			if (power != null) {
				power.onSecondary(player);
			}
		});
		ServerPlayNetworking.registerGlobalReceiver(MountAbilityPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			Entity target = raycastForEntity(player, 5.0); // 5 blocks reach, tune as needed
			if (target instanceof ServerPlayer targetPlayer
					&& PlayerPowerTracker.getPower(targetPlayer) instanceof StriderPower) {
				player.startRiding(targetPlayer);
			}
		});

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.getPlayer();
			MobPower power = PlayerPowerTracker.getPower(player);
			boolean isBlaze = power instanceof BlazePower;
			boolean isSpider = power instanceof SpiderPower;
			ServerPlayNetworking.send(player, new PowerSyncPayload(isBlaze, isSpider));
		});

		ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
			String id = oldPlayer.getAttachedOrElse(POWER_ID, "steve");
			newPlayer.setAttached(POWER_ID, id);
		});

		MobPowerId.init_();


		CommandRegistrationCallback.EVENT.register((dispatcher,
													registryAccess, environment)
				-> PowerCommand.register(dispatcher));
		ServerTickEvents.END_SERVER_TICK.register((server) -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				MobPower power = PlayerPowerTracker.getPower(player);

				if (power != null) {
					power.tick(player);
				}
			}
		});

//		UseEntityCallback.EVENT.register(((player, level, interactionHand, entity, entityHitResult) -> {
//			if (!level.isClientSide() && entity instanceof ServerPlayer target && PlayerPowerTracker.getPower(target) instanceof StriderPower) {
//				player.startRiding(target);
//				return InteractionResult.SUCCESS;
//			}
//			return InteractionResult.PASS;
//		}));

		UseEntityCallback.EVENT.register((player, level, hand, target, hitResult) -> {
			mobSouls.LOGGER.info("UseEntityCallback fired, target=" + target.getClass().getSimpleName() + " isClientSide=" + level.isClientSide());
			if (!level.isClientSide() && target instanceof ServerPlayer targetPlayer
					&& PlayerPowerTracker.getPower(targetPlayer) instanceof StriderPower) {
				mobSouls.LOGGER.info("Mount conditions met, starting ride");
				player.startRiding(targetPlayer);
				return InteractionResult.SUCCESS;
			}
			return InteractionResult.PASS;
		});


		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, damageSource, baseDamageTaken, damageTaken, blocked) -> {
			if (damageSource.getEntity() instanceof ServerPlayer player) {
				MobPower power = PlayerPowerTracker.getPower(player);
				if (power != null) {
					power.onAttack(player, entity);
				}
			}
		});
		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, damageSource, baseDamageTaken, damageTaken, blocked) -> {
			if (damageSource.getEntity() instanceof ServerPlayer player && damageSource.is(DamageTypes.ARROW)) {
				MobPower power = PlayerPowerTracker.getPower(player);
				if (power != null) {
					power.onArrowHit(player, entity);
				}
			}
		});
	}

	public static Entity raycastForEntity(ServerPlayer player, double reach) {
		Vec3 eyePos = player.getEyePosition();
		Vec3 lookVec = player.getLookAngle();
		Vec3 endPos = eyePos.add(lookVec.scale(reach));

		AABB searchBox = player.getBoundingBox().expandTowards(lookVec.scale(reach)).inflate(1.0);

		EntityHitResult hitResult = ProjectileUtil.getEntityHitResult(
				player, eyePos, endPos, searchBox,
				entity -> entity != player && !entity.isSpectator(),
				reach * reach
		);

		return hitResult != null ? hitResult.getEntity() : null;
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
