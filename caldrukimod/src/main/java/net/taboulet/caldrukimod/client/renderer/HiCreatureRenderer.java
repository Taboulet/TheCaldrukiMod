package net.taboulet.caldrukimod.client.renderer;

import net.taboulet.caldrukimod.entity.HiCreatureEntity;
import net.taboulet.caldrukimod.client.model.Modelgalaxynote;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class HiCreatureRenderer extends MobRenderer<HiCreatureEntity, Modelgalaxynote<HiCreatureEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("caldrukimod:textures/entities/galaxynote.png");

	public HiCreatureRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgalaxynote<HiCreatureEntity>(context.bakeLayer(Modelgalaxynote.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(HiCreatureEntity entity) {
		return entityTexture;
	}
}