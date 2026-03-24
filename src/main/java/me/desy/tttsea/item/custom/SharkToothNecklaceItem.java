package me.desy.tttsea.item.custom;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class SharkToothNecklaceItem extends Item implements ICurioItem {
    public SharkToothNecklaceItem(Properties properties){
        super(properties.stacksTo(1));
    }

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(
            SlotContext slotContext, ResourceLocation id, ItemStack stack) {
        ImmutableMultimap.Builder<Holder<Attribute>, AttributeModifier> builder = ImmutableMultimap.builder();

        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(
                Item.BASE_ATTACK_DAMAGE_ID,
                1.5,
                AttributeModifier.Operation.ADD_VALUE
        ));
        builder.put(Attributes.WATER_MOVEMENT_EFFICIENCY, new AttributeModifier(
                ResourceLocation.withDefaultNamespace("generic.water_movement_efficiency"),
                2.0,
                AttributeModifier.Operation.ADD_VALUE
        ));

        return builder.build();
    }
}
