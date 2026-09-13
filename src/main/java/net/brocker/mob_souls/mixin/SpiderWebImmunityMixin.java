package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.ClientPowerState;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.SpiderPower;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.minecraft.commands.arguments.coordinates.Vec3Argument.vec3;

@Mixin(WebBlock.class)
public class SpiderWebImmunityMixin {

    @Inject(method = "entityInside", at = @At("head"), cancellable = true)
    private void skipWebSlowdown(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier applier, boolean isPrecise, CallbackInfo ci){
        boolean hasSpider = entity.level().isClientSide()
                ? ClientPowerState.HasAntiCobwebPower
                : (entity instanceof ServerPlayer sp && PlayerPowerTracker.getPower(sp) instanceof SpiderPower);

        if (entity instanceof Player player && hasSpider) {
            ci.cancel();
        }
    }
}
