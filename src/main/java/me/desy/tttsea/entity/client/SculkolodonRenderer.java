package me.desy.tttsea.entity.client;

import me.desy.tttsea.entity.custom.SculkolodonEntity;
import me.desy.tttsea.entity.geoModels.SculkolodonGeo;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SculkolodonRenderer extends GeoEntityRenderer<SculkolodonEntity> {
    public SculkolodonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new SculkolodonGeo());
    }
}
