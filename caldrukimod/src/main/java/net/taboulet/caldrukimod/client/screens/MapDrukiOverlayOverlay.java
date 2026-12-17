package net.taboulet.caldrukimod.client.screens;

import net.taboulet.caldrukimod.procedures.*;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.Minecraft;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

@EventBusSubscriber(Dist.CLIENT)
public class MapDrukiOverlayOverlay {
	private static final ResourceLocation IMAGE_0 = ResourceLocation.parse("caldrukimod:textures/screens/mapdrukioverlay.png");

	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
		RenderSystem.setShaderColor(1, 1, 1, 1);
		if (MapDrukiOverlayShowUpProcedure.execute(entity)) {
			if (MapDrukiTextureBiomeOverlayProcedureProcedure.execute(entity)) {
				event.getGuiGraphics().blit(IMAGE_0, w / 2 + -213, h / 2 + -120, 0, 0, 150, 120, 150, 120);
			}
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					HamsterBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -139, h / 2 + -106, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					FurryBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -138, h / 2 + -87, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					CrineBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -138, h / 2 + -68, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					MapDrukiNoneBiomeOverlayProcedureProcedure.execute(entity), w / 2 + -213, h / 2 + -118, -1, false);
		}
		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableDepthTest();
		RenderSystem.disableBlend();
		RenderSystem.setShaderColor(1, 1, 1, 1);
	}
}