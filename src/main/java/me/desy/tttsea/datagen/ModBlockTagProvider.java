package me.desy.tttsea.datagen;

import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.util.ModTags;
import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, TakeToTheSeas.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.NEPTUNIUM_BLOCK.get())
                .add(ModBlocks.PRISMARINE_CRYSTAL.get())
                .add(ModBlocks.FRYINGPAN.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.NEPTUNIUM_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.KELP_BUNDLE.get())
                .add(ModBlocks.PALM_LEAVES.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.NEPTUNIUM_ORE.get())
                .add(ModBlocks.NEPTUNIUM_DEEPSLATE_ORE.get());

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.NEPTUNIUM_ORE.get())
                .add(ModBlocks.NEPTUNIUM_DEEPSLATE_ORE.get());


        this.tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get())
                .add(ModBlocks.PALM_PLANKS.get())
                .add(ModBlocks.PALM_FENCE.get())
                .add(ModBlocks.PALM_FENCE_GATE.get())
                .add(ModBlocks.PALM_SLAB.get())
                .add(ModBlocks.PALM_STAIRS.get())
                .add(ModBlocks.PALM_DOOR.get())
                .add(ModBlocks.PALM_PRESSURE_PLATE.get())
                .add(ModBlocks.PALM_TRAPDOOR.get());

        tag(BlockTags.LOGS)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get());

        tag(BlockTags.SNAPS_GOAT_HORN)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get());

        tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get())
                .add(ModBlocks.PALM_LEAVES.get());

        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get())
                .add(ModBlocks.PALM_LEAVES.get());

        tag(BlockTags.PLANKS).add(ModBlocks.PALM_PLANKS.get());

        tag(ModTags.Blocks.PALM_LOGS)
                .add(ModBlocks.PALM_LOG.get())
                .add(ModBlocks.PALM_WOOD.get())
                .add(ModBlocks.STRIPPED_PALM_LOG.get())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get());

        tag(BlockTags.LEAVES).add(ModBlocks.PALM_LEAVES.get());

        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.PALM_FENCE.get());
        tag(BlockTags.FENCES).add(ModBlocks.PALM_FENCE.get());
        tag(Tags.Blocks.FENCES_WOODEN).add(ModBlocks.PALM_FENCE.get());
        tag(Tags.Blocks.FENCES).add(ModBlocks.PALM_FENCE.get());

        tag(BlockTags.FENCE_GATES).add(ModBlocks.PALM_FENCE_GATE.get());
        tag(Tags.Blocks.FENCE_GATES).add(ModBlocks.PALM_FENCE_GATE.get());
        tag(Tags.Blocks.FENCE_GATES_WOODEN).add(ModBlocks.PALM_FENCE_GATE.get());

        tag(BlockTags.BUTTONS).add(ModBlocks.PALM_BUTTON.get());
        tag(BlockTags.WOODEN_BUTTONS).add(ModBlocks.PALM_BUTTON.get());

        tag(BlockTags.DOORS).add(ModBlocks.PALM_DOOR.get());
        tag(BlockTags.WOODEN_DOORS).add(ModBlocks.PALM_DOOR.get());
        tag(BlockTags.MOB_INTERACTABLE_DOORS).add(ModBlocks.PALM_DOOR.get());

        tag(BlockTags.TRAPDOORS).add(ModBlocks.PALM_TRAPDOOR.get());
        tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.PALM_TRAPDOOR.get());

        tag(BlockTags.STAIRS).add(ModBlocks.PALM_STAIRS.get());
        tag(BlockTags.WOODEN_STAIRS).add(ModBlocks.PALM_STAIRS.get());

        tag(BlockTags.SLABS).add(ModBlocks.PALM_SLAB.get());
        tag(BlockTags.WOODEN_SLABS).add(ModBlocks.PALM_SLAB.get());

        tag(BlockTags.PRESSURE_PLATES).add(ModBlocks.PALM_PRESSURE_PLATE.get());
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.PALM_PRESSURE_PLATE.get());
        tag(BlockTags.WALL_POST_OVERRIDE).add(ModBlocks.PALM_PRESSURE_PLATE.get());
    }
}