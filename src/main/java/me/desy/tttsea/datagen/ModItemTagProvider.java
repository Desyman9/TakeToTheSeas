package me.desy.tttsea.datagen;

import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.item.ModItems;
import me.desy.tttsea.util.ModTags;
import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, TakeToTheSeas.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(CuriosTags.NECKLACE).add(ModItems.SCULK_FANG_NECKLACE.get());
        tag(CuriosTags.HANDS).add(ModItems.HOOK.get());

        tag(ModTags.Items.PALM_LOGS)
                .add(ModBlocks.PALM_LOG.get().asItem())
                .add(ModBlocks.PALM_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get().asItem());

        tag(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.PALM_LOG.get().asItem())
                .add(ModBlocks.PALM_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get().asItem());

        tag(ItemTags.LOGS)
                .add(ModBlocks.PALM_LOG.get().asItem())
                .add(ModBlocks.PALM_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get().asItem());

        tag(ItemTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(ModBlocks.PALM_LOG.get().asItem())
                .add(ModBlocks.PALM_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALM_WOOD.get().asItem());

        tag(ItemTags.PLANKS).add(ModBlocks.PALM_PLANKS.get().asItem());
        tag(ItemTags.FENCE_GATES).add(ModBlocks.PALM_FENCE_GATE.get().asItem());
        tag(Tags.Items.FENCE_GATES).add(ModBlocks.PALM_FENCE_GATE.get().asItem());
        tag(Tags.Items.FENCE_GATES_WOODEN).add(ModBlocks.PALM_FENCE_GATE.get().asItem());

        tag(ItemTags.FENCES).add(ModBlocks.PALM_FENCE.get().asItem());
        tag(ItemTags.WOODEN_FENCES).add(ModBlocks.PALM_FENCE.get().asItem());
        tag(Tags.Items.FENCES).add(ModBlocks.PALM_FENCE.get().asItem());
        tag(Tags.Items.FENCES_WOODEN).add(ModBlocks.PALM_FENCE.get().asItem());

        tag(ItemTags.BUTTONS).add(ModBlocks.PALM_BUTTON.get().asItem());
        tag(ItemTags.WOODEN_BUTTONS).add(ModBlocks.PALM_BUTTON.get().asItem());

        tag(ItemTags.DOORS).add(ModBlocks.PALM_DOOR.get().asItem());
        tag(ItemTags.WOODEN_DOORS).add(ModBlocks.PALM_DOOR.get().asItem());

        tag(ItemTags.TRAPDOORS).add(ModBlocks.PALM_TRAPDOOR.get().asItem());
        tag(ItemTags.WOODEN_TRAPDOORS).add(ModBlocks.PALM_TRAPDOOR.get().asItem());

        tag(ItemTags.SLABS).add(ModBlocks.PALM_SLAB.get().asItem());
        tag(ItemTags.WOODEN_SLABS).add(ModBlocks.PALM_SLAB.get().asItem());

        tag(ItemTags.STAIRS).add(ModBlocks.PALM_STAIRS.get().asItem());
        tag(ItemTags.WOODEN_STAIRS).add(ModBlocks.PALM_STAIRS.get().asItem());

        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.PALM_PRESSURE_PLATE.get().asItem());
    }
}