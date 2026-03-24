package me.desy.tttsea.entity;

import me.desy.tttsea.entity.custom.SculkolodonEntity;
import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, TakeToTheSeas.MODID);

    public static final Supplier<EntityType<SculkolodonEntity>> SCULKOLODON =
            ENTITY_TYPES.register("sculkolodon", () -> EntityType.Builder.of(SculkolodonEntity::new, MobCategory.MONSTER)
                    .sized(3f, 2f).build("sculkolodon"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}