package me.desy.tttsea.worldgen.biome.surface;

import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.worldgen.biome.ModBiomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModSurfaceRules {
    private static final SurfaceRules.RuleSource MUD = makeStateRule(Blocks.MUD);
    private static final SurfaceRules.RuleSource WAVY_SAND = makeStateRule(ModBlocks.WAVY_SAND.get());
    private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);

    public static SurfaceRules.RuleSource makeRules() {
        SurfaceRules.ConditionSource BeachShore=SurfaceRules.stoneDepthCheck(0,true,3, CaveSurface.FLOOR);
        SurfaceRules.ConditionSource BeachShoreSandstone=SurfaceRules.stoneDepthCheck(0,true,6, CaveSurface.FLOOR);
        SurfaceRules.ConditionSource OceanFloor=SurfaceRules.stoneDepthCheck(0,true,6, CaveSurface.FLOOR);

        return SurfaceRules.sequence(
                SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.SCULKED_ABYSS),
                                SurfaceRules.ifTrue(OceanFloor, MUD))
                ),
                SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.isBiome(ModBiomes.TROPICAL_BEACH),
                        SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(),SurfaceRules.sequence(
                        SurfaceRules.ifTrue(BeachShore, WAVY_SAND),
                                SurfaceRules.ifTrue(BeachShoreSandstone, SANDSTONE))))
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
