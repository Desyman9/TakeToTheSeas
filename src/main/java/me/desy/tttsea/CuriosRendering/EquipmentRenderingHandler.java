package me.desy.tttsea.CuriosRendering;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public interface EquipmentRenderingHandler {

    void registercurioRenderer(Item item, Supplier<curioRender> rendererSupplier);

    @Nullable
    curioRender getcurioRenderer(Item item);

    void renderArm(PoseStack matrixStack, MultiBufferSource buffer, int light, AbstractClientPlayer player, HumanoidArm side);
}

