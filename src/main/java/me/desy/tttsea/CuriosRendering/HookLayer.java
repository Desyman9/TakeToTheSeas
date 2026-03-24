package me.desy.tttsea.CuriosRendering;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.item.ModItems;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class HookLayer {
    public static final ModelLayerLocation
            GOLDEN_HOOK_WIDE = createLayerLocation("golden_hook_wide"),
            GOLDEN_HOOK_SLIM = createLayerLocation("golden_hook_slim");
    public static ModelLayerLocation createLayerLocation(String name) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(TakeToTheSeas.MODID, name),name);
    }
    public static ModelLayerLocation goldenHook(boolean hasSlimArms) {
        return hasSlimArms ? GOLDEN_HOOK_SLIM : GOLDEN_HOOK_WIDE;
    }
    public static void register(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> registration) {
        registration.accept(GOLDEN_HOOK_WIDE, layer(() -> hook3d.createGoldenHook(false), 64, 64));
        registration.accept(GOLDEN_HOOK_SLIM, layer(() -> hook3d.createGoldenHook(true), 64, 64));

    }
    private static Supplier<LayerDefinition> layer(Supplier<MeshDefinition> mesh, int textureWidth, int textureHeight) {
        return () -> LayerDefinition.create(mesh.get(), textureWidth, textureHeight);
    }
    public static void register() {
        register(ModItems.HOOK.get(), () -> new HookRenderer("hook3d", hook3d::createGoldenHookModel));
    }
    public static void register(Item item, Supplier<curioRender> rendererFactory) {
        EquipmentRenderingManager.registercurioRender(item, rendererFactory);
    }
}
