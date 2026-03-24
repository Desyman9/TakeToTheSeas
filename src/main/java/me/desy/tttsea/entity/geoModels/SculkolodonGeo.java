package me.desy.tttsea.entity.geoModels;

import me.desy.tttsea.TakeToTheSeas;
import me.desy.tttsea.entity.custom.SculkolodonEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class SculkolodonGeo extends DefaultedEntityGeoModel<SculkolodonEntity>{
    public SculkolodonGeo(){
        super(ResourceLocation.fromNamespaceAndPath("tttsea", "sculkolodon"));
    }
}
