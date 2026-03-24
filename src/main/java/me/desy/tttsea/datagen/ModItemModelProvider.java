package me.desy.tttsea.datagen;

import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.item.ModItems;
import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TakeToTheSeas.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        basicItem(ModItems.PRISMARINE_HANDLE.get());
        basicItem(ModItems.PETRIFIED_CORAL_CHUNK.get());
        basicItem(ModItems.NEPTUNIUM.get());
        basicItem(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get());
        basicItem(ModItems.NEPTUNIUM_SCRAP.get());

        basicItem(ModItems.DUBLOON.get());
        basicItem(ModItems.HOOK.get());
        basicItem(ModItems.HARPOON.get());
        basicItem(ModItems.SCULK_FANG.get());
        basicItem(ModItems.SCULK_FANG_NECKLACE.get());

        basicItem(ModItems.PANCAKE.get());
        basicItem(ModItems.PANCAKE_BATTER.get());

        fenceItem(ModBlocks.PALM_FENCE,ModBlocks.PALM_PLANKS);
        buttonItem(ModBlocks.PALM_BUTTON,ModBlocks.PALM_PLANKS);
        basicItem(ModBlocks.PALM_DOOR.get().asItem());

        handheldItem(ModItems.NEPTUNIUM_AXE.get());
        handheldItem(ModItems.NEPTUNIUM_SWORD.get());
        handheldItem(ModItems.NEPTUNIUM_PICKAXE.get());
        handheldItem(ModItems.NEPTUNIUM_HOE.get());
        handheldItem(ModItems.NEPTUNIUM_SHOVEL.get());

        withExistingParent(ModItems.SCULKOLODON_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }
    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(TakeToTheSeas.MODID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(TakeToTheSeas.MODID,
                        "block/" + baseBlock.getId().getPath()));
    }
}