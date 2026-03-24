package me.desy.tttsea.item;

import me.desy.tttsea.util.ModTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier NEPTUNIUM = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_NEPTUNIUM_TOOL,
            2000, 4f, 3f, 28, () -> Ingredient.of(ModItems.NEPTUNIUM));

    public static final Tier PIRATESWORD = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_NEPTUNIUM_TOOL,
            2000, 4f, 5f, 28, () -> Ingredient.of(Items.IRON_INGOT));


}