package me.desy.tttsea.CuriosRendering;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import me.desy.tttsea.TakeToTheSeas;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

import java.util.function.Function;

public class hook3d extends HumanoidModel<LivingEntity> {

	public hook3d(ModelPart part, Function<ResourceLocation, RenderType> renderType) {
		super(part, renderType);
	}
	public hook3d(ModelPart part) {
		this(part, RenderType::entityCutoutNoCull);
	}
	public void renderArm(HumanoidArm handSide, PoseStack matrixStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
		getArm(handSide).visible = true;
		getArm(handSide.getOpposite()).visible = false;
		renderToBuffer(matrixStack, buffer, packedLight, packedOverlay, color);
	}
	public static MeshDefinition createGoldenHook(boolean hasSlimArms) {
		CubeListBuilder leftArm = CubeListBuilder.create();
		CubeListBuilder rightArm = CubeListBuilder.create();

		//base
				rightArm.texOffs(0, 0);
				rightArm.addBox(-2.5F, -8.5F, -0.25F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F));
				leftArm.texOffs(14, 0);
				leftArm.addBox(-2.5F, -8.5F, -0.25F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F));
				//handle
				rightArm.texOffs(0, 12);
				rightArm.addBox(-0.5F, 5.5F, -1.25F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F));
				leftArm.texOffs(14, 12);
				leftArm.addBox(-0.5F, 5.5F, -1.25F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F));
				//hook
				rightArm.texOffs(0, 7);
				rightArm.addBox(-1.5F, 5.5F, -5.25F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F));
				leftArm.texOffs(14, 7);
				leftArm.addBox(-1.5F, 5.5F, -5.25F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F));

		return createSleevedArms(leftArm, rightArm, hasSlimArms);
	}
	public static hook3d createGoldenHookModel(boolean hasSlimArms) {
		return new hook3d(bakeLayer(HookLayer.goldenHook(hasSlimArms)));
	}
	public static ModelPart bakeLayer(ModelLayerLocation layerLocation) {
		return Minecraft.getInstance().getEntityModels().bakeLayer(layerLocation);
	}
	public static MeshDefinition createEmptyArms(CubeListBuilder leftArm, CubeListBuilder rightArm, boolean hasSlimArms) {
		MeshDefinition mesh = createMesh(CubeDeformation.NONE, 0);

		mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
		mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);

		float armWidth = hasSlimArms ? 3 : 4;
		mesh.getRoot().getChild("left_arm").addOrReplaceChild(
				"artifact",
				leftArm,
				PartPose.offset(- 1 + armWidth / 2, 10, 0)
		);
		mesh.getRoot().getChild("right_arm").addOrReplaceChild(
				"artifact",
				rightArm,
				PartPose.offset(1 - armWidth / 2, 10, 0)
		);

		return mesh;
	}

	public static MeshDefinition createArms(CubeListBuilder leftArm, CubeListBuilder rightArm, boolean hasSlimArms) {
		float armWidth = hasSlimArms ? 3 : 4;

		leftArm.texOffs(0, 0);
		leftArm.addBox(-armWidth / 2, -12, -2, armWidth, 12, 4, new CubeDeformation(0.5F));
		rightArm.texOffs(16, 0);
		rightArm.addBox(-armWidth / 2, -12, -2, armWidth, 12, 4, new CubeDeformation(0.5F));

		return createEmptyArms(leftArm, rightArm, hasSlimArms);
	}

	public static MeshDefinition createSleevedArms(CubeListBuilder leftArm, CubeListBuilder rightArm, boolean hasSlimArms) {
		float armWidth = hasSlimArms ? 3 : 4;

		leftArm.texOffs(0, 16);
		leftArm.addBox(-armWidth / 2, -12, -2, armWidth, 12, 4, new CubeDeformation(0.75F));
		rightArm.texOffs(16, 16);
		rightArm.addBox(-armWidth / 2, -12, -2, armWidth, 12, 4, new CubeDeformation(0.75F));

		return createArms(leftArm, rightArm, hasSlimArms);
	}
}