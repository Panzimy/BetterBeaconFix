package com.Panzimy.betterbeacons_fix.mixin;

import com.Panzimy.betterbeacons_fix.mixin_support.BetterBeaconsFixCode;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(com.cerbon.better_beacons.util.mixin.BeaconRedirectionAndTransparency.class)
public class BeaconRedirectionAndTransparencyMixin {
    @Redirect(
            method = "tickBeacon",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/cerbon/better_beacons/util/mixin/BeaconRedirectionAndTransparency;getTargetColor(Lnet/minecraft/world/level/block/Block;)I"
            )
    )
    private static int betterBeacons$overrideTargetColor(Block block) {
        // sem dáš svoji opravenou verzi
        return com.Panzimy.betterbeacons_fix.mixin_support.BetterBeaconsFixCode.getTargetColorFixed(block);
    }
}
