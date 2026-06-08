package com.Panzimy.betterbeacons_fix.mixin_support;

import net.minecraft.util.FastColor;
import net.minecraft.world.level.block.Block;

import java.lang.reflect.Field;

public class BetterBeaconsFixCode {

    public static int getTargetColorFixed(Block block) {
        try {
            Class<?> clusterClass = Class.forName(
                    "org.violetmoon.quark.content.world.block.CorundumClusterBlock"
            );

            if (clusterClass.isInstance(block)) {
                Field baseField = clusterClass.getDeclaredField("base");
                baseField.setAccessible(true);
                Object base = baseField.get(block);

                Field colorField = base.getClass().getDeclaredField("color");
                colorField.setAccessible(true);
                return (int) colorField.get(base);
            }

        } catch (Exception ignored) {}

        return FastColor.ARGB32.color(255, 255, 255);
    }
}
