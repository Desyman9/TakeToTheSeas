package me.desy.tttsea.item;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TakeToTheSeas.MODID);

    public static final Supplier<CreativeModeTab> TAKETOTHESEAS_TAB = CREATIVE_MODE_TAB.register("taketotheseas",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.PIRATE_CUTLASS.get()))
                    .title(Component.translatable("creativetab.tttsea.taketotheseas"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.PRISMARINE_HANDLE);
                        output.accept(ModItems.PETRIFIED_CORAL_CHUNK);
                        output.accept(ModItems.NEPTUNIUM);
                        output.accept(ModItems.NEPTUNIUM_UPGRADE_SMITHING_TEMPLATE);
                        output.accept(ModItems.NEPTUNIUM_SCRAP);

                        output.accept(ModItems.NEPTUNIUM_SWORD);
                        output.accept(ModItems.NEPTUNIUM_PICKAXE);
                        output.accept(ModItems.NEPTUNIUM_AXE);
                        output.accept(ModItems.NEPTUNIUM_SHOVEL);
                        output.accept(ModItems.NEPTUNIUM_HOE);

                        output.accept(ModBlocks.FRYINGPAN);
                        output.accept(ModItems.DUBLOON);
                        output.accept(ModItems.HARPOON);
                        output.accept(ModItems.HOOK);
                        output.accept(ModItems.SCULK_FANG);
                        output.accept(ModItems.SCULK_FANG_NECKLACE);
                        output.accept(ModItems.PANCAKE);
                        output.accept(ModItems.PANCAKE_BATTER);

                        output.accept(ModItems.PIRATE_CUTLASS);
                        output.accept(ModItems.FLINTLOCK);

                        output.accept(ModItems.SCULKOLODON_SPAWN_EGG);
                        output.accept(ModBlocks.DESY_PLUSH);

                        output.accept(ModBlocks.PALM_LOG);
                        output.accept(ModBlocks.PALM_WOOD);
                        output.accept(ModBlocks.STRIPPED_PALM_LOG);
                        output.accept(ModBlocks.STRIPPED_PALM_WOOD);
                        output.accept(ModBlocks.PALM_LEAVES);
                        output.accept(ModBlocks.PALM_SAPLING);
                        output.accept(ModBlocks.PALM_PLANKS);
                        output.accept(ModBlocks.PALM_STAIRS);
                        output.accept(ModBlocks.PALM_SLAB);
                        output.accept(ModBlocks.PALM_BUTTON);
                        output.accept(ModBlocks.PALM_FENCE);
                        output.accept(ModBlocks.PALM_FENCE_GATE);
                        output.accept(ModBlocks.PALM_BUTTON);
                        output.accept(ModBlocks.PALM_DOOR);
                        output.accept(ModBlocks.PALM_TRAPDOOR);
                        output.accept(ModBlocks.PALM_PRESSURE_PLATE);

                        output.accept(ModBlocks.VINE_CORAL_BLOCK);
                        output.accept(ModBlocks.DEAD_VINE_CORAL_BLOCK);
                        output.accept(ModBlocks.KELP_BUNDLE);
                        output.accept(ModBlocks.NAUTILUS_CRATE);

                        output.accept(ModBlocks.NEPTUNIUM_BLOCK);
                        output.accept(ModBlocks.NEPTUNIUM_ORE);
                        output.accept(ModBlocks.NEPTUNIUM_DEEPSLATE_ORE);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
