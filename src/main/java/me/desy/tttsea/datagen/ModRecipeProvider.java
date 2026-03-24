package me.desy.tttsea.datagen;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.block.ModBlocks;
import me.desy.tttsea.item.ModItems;
import me.desy.tttsea.util.ModTags;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
    List<ItemLike> NEPTUNIUM_SMELTABLES = List.of(ModBlocks.NEPTUNIUM_ORE, ModBlocks.NEPTUNIUM_DEEPSLATE_ORE);

    nineBlockStorageRecipes(recipeOutput,RecipeCategory.MISC,Items.KELP,RecipeCategory.MISC,ModBlocks.KELP_BUNDLE.get());
    nineBlockStorageRecipes(recipeOutput,RecipeCategory.MISC,ModItems.NEPTUNIUM,RecipeCategory.MISC,ModBlocks.NEPTUNIUM_BLOCK.get());

    planksFromLog(recipeOutput,ModBlocks.PALM_PLANKS, ModTags.Items.PALM_LOGS,4);
    woodFromLogs(recipeOutput,ModBlocks.PALM_WOOD,ModBlocks.PALM_LOG);
    woodFromLogs(recipeOutput,ModBlocks.STRIPPED_PALM_WOOD,ModBlocks.STRIPPED_PALM_LOG);
    slab(recipeOutput,RecipeCategory.MISC,ModBlocks.PALM_SLAB,ModBlocks.PALM_PLANKS);
    stairBuilder(ModBlocks.PALM_STAIRS,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_stairs");
    fenceBuilder(ModBlocks.PALM_FENCE,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_fence");
    fenceGateBuilder(ModBlocks.PALM_FENCE_GATE,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_fencegate");
    buttonBuilder(ModBlocks.PALM_BUTTON,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_button");
    trapdoorBuilder(ModBlocks.PALM_TRAPDOOR,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_trapdoor");
    pressurePlate(recipeOutput,ModBlocks.PALM_PRESSURE_PLATE,ModBlocks.PALM_PLANKS);
    doorBuilder(ModBlocks.PALM_DOOR,Ingredient.of(ModBlocks.PALM_PLANKS)).unlockedBy("has_palm",this.has(ModBlocks.PALM_PLANKS)).save(recipeOutput,"palm_door");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("ABA")
                .pattern("BCB")
                .pattern("ABA")
                .define('A', Items.DIAMOND)
                .define('B', ModItems.NEPTUNIUM.get())
                .define('C', Items.PRISMARINE)
                .unlockedBy("has_neptunium", has(ModItems.NEPTUNIUM)).save(recipeOutput, "neptunium_upgrade_smithing_template");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PRISMARINE_BRICKS.get())
                .pattern("B")
                .pattern("B")
                .define('B', Blocks.PRISMARINE_BRICK_SLAB)
                .unlockedBy("has_prismarine", has(Items.PRISMARINE_SHARD)).save(recipeOutput, "chiseled_prismarine_bricks");
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRISMARINE_PILLAR.get())
                .pattern("B")
                .pattern("A")
                .pattern("B")
                .define('A', Blocks.PRISMARINE_BRICKS)
                .define('B', Blocks.PRISMARINE_BRICK_SLAB)
                .unlockedBy("has_prismarine", has(Items.PRISMARINE_SHARD)).save(recipeOutput, "prismarine_pillar");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("ABA")
                .pattern("ACA")
                .pattern("AAA")
                .define('A', Items.DIAMOND)
                .define('B', ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get())
                .define('C', Items.PRISMARINE)
                .unlockedBy("has_neptunium", has(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE)).save(recipeOutput, "neptunium_upgrade_smithing_template_duplication");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.HOOK.get())
                .pattern(" AA")
                .pattern("B A")
                .pattern("CB ")
                .define('A', Items.IRON_INGOT)
                .define('B', Items.GOLD_INGOT)
                .define('C', Blocks.GOLD_BLOCK)
                .unlockedBy("has_gold", has(Items.GOLD_INGOT)).save(recipeOutput, "hook");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SCULK_FANG_NECKLACE.get())
                .pattern(" AA")
                .pattern("A A")
                .pattern("BBB")
                .define('A', Items.STRING)
                .define('B', ModItems.SCULK_FANG.get())
                .unlockedBy("has_sculk_fang", has(ModItems.SCULK_FANG)).save(recipeOutput, "sculk_fang_necklace");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.NEPTUNIUM.get(), 2)
                .pattern("AAA")
                .pattern("ABC")
                .pattern("CCC")
                .define('A', ModItems.NEPTUNIUM_SCRAP)
                .define('B', Items.HEART_OF_THE_SEA)
                .define('C', Items.PRISMARINE)
                .unlockedBy("has_neptunium_scrap", has(ModItems.NEPTUNIUM_SCRAP)).save(recipeOutput, "neptunium_ingot_crafting");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.PRISMARINE_HANDLE.get())
                .pattern("ABA")
                .pattern("ACA")
                .pattern("ABA")
                .define('A', Items.PRISMARINE_CRYSTALS)
                .define('B', Items.PRISMARINE_SHARD)
                .define('C', ModItems.NEPTUNIUM_SCRAP)
                .unlockedBy("has_neptunium_scrap", has(ModItems.NEPTUNIUM_SCRAP.get())).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.TRIDENT)
                .pattern(" BB")
                .pattern(" AB")
                .pattern("C  ")
                .define('A', Items.HEART_OF_THE_SEA)
                .define('B', ModItems.PETRIFIED_CORAL_CHUNK.get())
                .define('C', ModItems.PRISMARINE_HANDLE)
                .unlockedBy("has_heart_of_the_sea", has(Items.HEART_OF_THE_SEA)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.FRYINGPAN)
                .pattern(" BB")
                .pattern(" BB")
                .pattern("A  ")
                .define('B', Items.IRON_INGOT)
                .define('A', Items.LEATHER)
                .unlockedBy("has_iron", has(Items.IRON_INGOT))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.PANCAKE_BATTER.get(), 4)
                .requires(Items.EGG)
                .requires(Items.MILK_BUCKET)
                .requires(Items.BOWL)
                .requires(Items.WHEAT)
                .requires(Items.SUGAR)
                .unlockedBy("has_eggs", this.has(Items.EGG))
                .save(recipeOutput);

        stonecutterResultFromBase(recipeOutput,RecipeCategory.MISC,Blocks.WHITE_WOOL,ModBlocks.DESY_PLUSH.get());

        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get()),Ingredient.of(Items.DIAMOND_SWORD),Ingredient.of(ModItems.NEPTUNIUM.get()),RecipeCategory.COMBAT,ModItems.NEPTUNIUM_SWORD.get()).unlocks("has_neptunium", this.has(ModItems.NEPTUNIUM)).save(recipeOutput,"neptunium_upgrade_sword");
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get()),Ingredient.of(Items.DIAMOND_PICKAXE),Ingredient.of(ModItems.NEPTUNIUM.get()),RecipeCategory.COMBAT,ModItems.NEPTUNIUM_PICKAXE.get()).unlocks("has_neptunium", this.has(ModItems.NEPTUNIUM)).save(recipeOutput,"neptunium_upgrade_pickaxe");
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get()),Ingredient.of(Items.DIAMOND_AXE),Ingredient.of(ModItems.NEPTUNIUM.get()),RecipeCategory.COMBAT,ModItems.NEPTUNIUM_AXE.get()).unlocks("has_neptunium", this.has(ModItems.NEPTUNIUM)).save(recipeOutput,"neptunium_upgrade_axe");
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get()),Ingredient.of(Items.DIAMOND_HOE),Ingredient.of(ModItems.NEPTUNIUM.get()),RecipeCategory.COMBAT,ModItems.NEPTUNIUM_HOE.get()).unlocks("has_neptunium", this.has(ModItems.NEPTUNIUM)).save(recipeOutput,"neptunium_upgrade_hoe");
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE.get()),Ingredient.of(Items.DIAMOND_SHOVEL),Ingredient.of(ModItems.NEPTUNIUM.get()),RecipeCategory.COMBAT,ModItems.NEPTUNIUM_SHOVEL.get()).unlocks("has_neptunium", this.has(ModItems.NEPTUNIUM)).save(recipeOutput,"neptunium_upgrade_shovel");

        oreSmelting(recipeOutput, NEPTUNIUM_SMELTABLES, RecipeCategory.MISC, ModItems.NEPTUNIUM_SCRAP.get(), 0.25f, 200, "neptunium");
        oreBlasting(recipeOutput, NEPTUNIUM_SMELTABLES, RecipeCategory.MISC, ModItems.NEPTUNIUM_SCRAP.get(), 0.25f, 100, "neptunium");
    }

    protected static void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                       List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(recipeOutput, TakeToTheSeas.MODID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
}