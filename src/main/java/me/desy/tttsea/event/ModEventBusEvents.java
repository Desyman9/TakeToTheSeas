package me.desy.tttsea.event;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.entity.ModEntities;
import me.desy.tttsea.entity.custom.SculkolodonEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = TakeToTheSeas.MODID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SCULKOLODON.get(), SculkolodonEntity.createAttributes().build());
    }
}
