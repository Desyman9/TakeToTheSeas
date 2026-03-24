package me.desy.tttsea.worldgen.tree.custom;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower PALM = new TreeGrower(TakeToTheSeas.MODID+":palm", Optional.empty(),Optional.of(ModConfiguredFeatures.PALM_KEY),Optional.empty());
}
