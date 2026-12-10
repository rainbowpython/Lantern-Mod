package com.example.name.modid.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Blocks;
import net.minecraft.block.LanternBlock;
import net.minecraft.util.DyeColor;

public class Lantern extends LanternBlock {
    private final DyeColor color;
    private final boolean tinted;

    public Lantern(DyeColor color, boolean tinted) {
        super(FabricBlockSettings.copyOf(Blocks.SOUL_LANTERN).luminance(tinted ? 12 : 15));
        this.color = color;
        this.tinted = tinted;
    }

    public DyeColor getColor() {
        return color;
    }

    public boolean isTinted() {
        return tinted;
    }
}
