package net.taboulet.caldrukimod.client.screens;

import net.taboulet.caldrukimod.procedures.*;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

@EventBusSubscriber(Dist.CLIENT)
public class MapDrukiOverlayOverlay {
	private static final Identifier IMAGE_0 = Identifier.parse("caldrukimod:textures/screens/mapdrukioverlay.png");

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
		if (MapDrukiOverlayShowUpProcedure.execute(entity)) {
			if (MapDrukiTextureBiomeOverlayProcedureProcedure.execute(entity)) {
				event.getGuiGraphics().blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, w / 2 + -213, h / 2 + -120, 0, 0, 150, 120, 150, 120);
			}
			event.getGuiGraphics().text(Minecraft.getInstance().font,

					HamsterBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -139, h / 2 + -106, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font,

					FurryBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -138, h / 2 + -87, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font,

					CrineBiomeOverlayProcedureProcedure.execute(x, z, entity), w / 2 + -138, h / 2 + -68, -1, false);
			event.getGuiGraphics().text(Minecraft.getInstance().font,

					MapDrukiNoneBiomeOverlayProcedureProcedure.execute(entity), w / 2 + -213, h / 2 + -118, -1, false);
		}
	}
}