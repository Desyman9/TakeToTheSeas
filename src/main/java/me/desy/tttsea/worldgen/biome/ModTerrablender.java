package me.desy.tttsea.worldgen.biome;

import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.resources.ResourceLocation;
import terrablender.api.Regions;

public class ModTerrablender {
    public static void registerBiomes() {
        Regions.register(new ModOverworldRegion(ResourceLocation.fromNamespaceAndPath(TakeToTheSeas.MODID, "overworld"), 5));
    }
}
