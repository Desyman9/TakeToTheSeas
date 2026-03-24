package me.desy.tttsea.datagen;

import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {


        this.dropSelf(ModBlocks.VINE_CORAL_BLOCK.get());
        this.dropSelf(ModBlocks.DEAD_VINE_CORAL_BLOCK.get());
        this.dropSelf(ModBlocks.KELP_BUNDLE.get());
        this.dropSelf(ModBlocks.NAUTILUS_CRATE.get());
        this.dropSelf(ModBlocks.WAVY_SAND.get());
        this.dropSelf(ModBlocks.FRYINGPAN.get());
        this.dropSelf(ModBlocks.POLISHED_ANDESITE_PEDESTAL.get());
        this.dropSelf(ModBlocks.DESY_PLUSH.get());
        this.add(ModBlocks.PRISMARINE_CRYSTAL.get(),
                block -> createMultipleOreDrops(ModBlocks.PRISMARINE_CRYSTAL.get(), Items.PRISMARINE_CRYSTALS,4f,7f));
        this.dropSelf(ModBlocks.PRISMARINE_PILLAR.get());
        this.dropSelf(ModBlocks.WAVY_SAND.get());
        this.dropSelf(ModBlocks.CHISELED_PRISMARINE_BRICKS.get());
        this.dropSelf(ModBlocks.ABYSS_STONE.get());

        this.dropSelf(ModBlocks.NEPTUNIUM_BLOCK.get());
        this.add(ModBlocks.NEPTUNIUM_ORE.get(),
                block -> createOreDrop(ModBlocks.NEPTUNIUM_ORE.get(), ModItems.NEPTUNIUM_SCRAP.get()));
        this.add(ModBlocks.NEPTUNIUM_DEEPSLATE_ORE.get(),
                block -> createOreDrop(ModBlocks.NEPTUNIUM_DEEPSLATE_ORE.get(), ModItems.NEPTUNIUM_SCRAP.get()));

        this.dropSelf(ModBlocks.PALM_LOG.get());
        this.dropSelf(ModBlocks.PALM_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_PALM_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_PALM_WOOD.get());
        this.dropSelf(ModBlocks.PALM_LEAVES.get());
        this.add(ModBlocks.PALM_LEAVES.get(),block -> createLeavesDrops(ModBlocks.PALM_LEAVES.get(),ModBlocks.PALM_SAPLING.get(),0.1f));
        this.dropSelf(ModBlocks.PALM_PLANKS.get());
        this.dropSelf(ModBlocks.PALM_STAIRS.get());
        this.add(ModBlocks.PALM_SLAB.get(), block -> createSlabItemTable(ModBlocks.PALM_SLAB.get()));
        this.dropSelf(ModBlocks.PALM_FENCE_GATE.get());
        this.dropSelf(ModBlocks.PALM_TRAPDOOR.get());
        this.dropSelf(ModBlocks.PALM_PRESSURE_PLATE.get());
        this.add(ModBlocks.PALM_DOOR.get(),block -> createDoorTable(ModBlocks.PALM_DOOR.get()));
        this.dropSelf(ModBlocks.PALM_BUTTON.get());
        this.dropSelf(ModBlocks.PALM_FENCE.get());
        this.dropSelf(ModBlocks.PALM_SAPLING.get());



    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}