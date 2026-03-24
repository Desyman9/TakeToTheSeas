package me.desy.tttsea.item;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.entity.ModEntities;
import me.desy.tttsea.item.custom.CutlassItem;
import me.desy.tttsea.item.custom.HookItem;
import me.desy.tttsea.item.custom.SharkToothNecklaceItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.theillusivec4.curios.api.CurioAttributeModifiers;


public class ModItems {
    public static final DeferredRegister.Items ITEMS =DeferredRegister.createItems(TakeToTheSeas.MODID);
    public static final DeferredItem<Item> PANCAKE = ITEMS.register("pancake",
            () -> new Item(new Item.Properties().food(ModFoodProperties.PANCAKE)));

    public static final DeferredItem<Item> PANCAKE_BATTER = ITEMS.register("pancake_batter",
            () -> new Item(new Item.Properties().food(ModFoodProperties.BATTER)));

    public static final DeferredItem<CutlassItem> PIRATE_CUTLASS = ITEMS.register("pirate_cutlass",
            () -> new CutlassItem(ModToolTiers.PIRATESWORD, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.PIRATESWORD, 5, -2.4f))));

    public static final DeferredItem<Item> PRISMARINE_HANDLE = ITEMS.register("prismarine_handle",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PETRIFIED_CORAL_CHUNK = ITEMS.register("petrified_coral_chunk",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> NEPTUNIUM = ITEMS.register("neptunium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("neptunium_upgrade_smithing_template",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> NEPTUNIUM_SCRAP = ITEMS.register("neptunium_scrap",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<SwordItem> NEPTUNIUM_SWORD = ITEMS.register("neptunium_sword",
            () -> new SwordItem(ModToolTiers.NEPTUNIUM, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.NEPTUNIUM, 5, -2.4f))));
    public static final DeferredItem<PickaxeItem> NEPTUNIUM_PICKAXE = ITEMS.register("neptunium_pickaxe",
            () -> new PickaxeItem(ModToolTiers.NEPTUNIUM, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.NEPTUNIUM, 1.0F, -2.8f))));
    public static final DeferredItem<ShovelItem> NEPTUNIUM_SHOVEL = ITEMS.register("neptunium_shovel",
            () -> new ShovelItem(ModToolTiers.NEPTUNIUM, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.NEPTUNIUM, 1.5F, -3.0f))));
    public static final DeferredItem<AxeItem> NEPTUNIUM_AXE = ITEMS.register("neptunium_axe",
            () -> new AxeItem(ModToolTiers.NEPTUNIUM, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.NEPTUNIUM, 6.0F, -3.2f))));
    public static final DeferredItem<HoeItem> NEPTUNIUM_HOE = ITEMS.register("neptunium_hoe",
            () -> new HoeItem(ModToolTiers.NEPTUNIUM, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.NEPTUNIUM, 0F, -3.0f))));

    public static final DeferredItem<Item> SCULKOLODON_SPAWN_EGG = ITEMS.register("sculkolodon_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.SCULKOLODON, 0x31afaf, 0xffac00,
                    new Item.Properties()));
    public static final DeferredItem<Item> FLINTLOCK= ITEMS.register("flintlock",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DUBLOON= ITEMS.register("dubloon",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<HookItem> HOOK= ITEMS.register("hook",
            () -> new HookItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HARPOON= ITEMS.register("harpoon",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SCULK_FANG= ITEMS.register("sculk_fang",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<SharkToothNecklaceItem> SCULK_FANG_NECKLACE= ITEMS.register("sculk_fang_necklace",
            () -> new SharkToothNecklaceItem(new Item.Properties()));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);

    }
}
