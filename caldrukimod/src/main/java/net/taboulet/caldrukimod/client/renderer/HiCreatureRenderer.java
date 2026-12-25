package net.taboulet.caldrukimod.client.renderer;

import net.taboulet.caldrukimod.entity.HiCreatureEntity;
import net.taboulet.caldrukimod.client.model.animations.newhicreatureAnimation;
import net.taboulet.caldrukimod.client.model.Modelnewhicreature;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

public class HiCreatureRenderer extends MobRenderer<HiCreatureEntity, Modelnewhicreature<HiCreatureEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("caldrukimod:textures/entities/newhicreaturetexture.png");

	public HiCreatureRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelnewhicreature.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(HiCreatureEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends Modelnewhicreature<HiCreatureEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<HiCreatureEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(HiCreatureEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animateWalk(newhicreatureAnimation.animation, limbSwing, limbSwingAmount, 1f, 1f);
				this.animate(entity.animationState1, newhicreatureAnimation.idle, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(HiCreatureEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}