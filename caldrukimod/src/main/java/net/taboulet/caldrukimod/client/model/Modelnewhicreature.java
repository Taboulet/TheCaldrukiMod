package net.taboulet.caldrukimod.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelnewhicreature<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("caldrukimod", "modelnewhicreature"), "main");
	public final ModelPart hi;

	public Modelnewhicreature(ModelPart root) {
		this.hi = root.getChild("hi");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition hi = partdefinition.addOrReplaceChild("hi",
				CubeListBuilder.create().texOffs(88, 130).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(50, 130).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(124, 126)
						.addBox(-1.0F, 1.0F, -9.0F, 2.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(124, 104).addBox(-1.0F, 2.0F, -10.0F, 2.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(0, 108)
						.addBox(-1.0F, 3.0F, -11.0F, 2.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(70, 104).addBox(-1.0F, 4.0F, -12.0F, 2.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(78, 0)
						.addBox(-1.0F, 5.0F, -13.0F, 2.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(70, 74).addBox(-1.0F, 6.0F, -14.0F, 2.0F, 1.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(74, 38)
						.addBox(-1.0F, 7.0F, -15.0F, 2.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(0, 38).addBox(-1.0F, 9.0F, -17.0F, 2.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-1.0F, 10.0F, -18.0F, 2.0F, 1.0F, 37.0F, new CubeDeformation(0.0F)).texOffs(0, 74).addBox(-1.0F, 8.0F, -16.0F, 2.0F, 1.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(0, 132)
						.addBox(-1.0F, -2.0F, -6.0F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(132, 70).addBox(-1.0F, -3.0F, -5.0F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(78, 28)
						.addBox(-1.0F, -4.0F, -4.0F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(100, 28).addBox(-1.0F, -5.0F, -3.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(50, 108)
						.addBox(-1.0F, -6.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(74, 70).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(84, 70)
						.addBox(-1.0F, -8.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 13.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		hi.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}