/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.taboulet.caldrukimod.init;

import net.taboulet.caldrukimod.client.gui.*;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(Dist.CLIENT)
public class CaldrukimodModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(CaldrukimodModMenus.SOUNDBOARD_NORMAL.get(), SoundboardNormalScreen::new);
		event.register(CaldrukimodModMenus.YAP_DRUKI_PAGE_1.get(), YapDrukiPage1Screen::new);
		event.register(CaldrukimodModMenus.JONKLANCHORTEST.get(), JonklanchortestScreen::new);
		event.register(CaldrukimodModMenus.JONKLANCHORT_PORTAL_GUI.get(), JonklanchortPortalGUIScreen::new);
		event.register(CaldrukimodModMenus.YAP_DRUKI_PAGE_2.get(), YapDrukiPage2Screen::new);
		event.register(CaldrukimodModMenus.YAP_DRUKI_PAGE_3.get(), YapDrukiPage3Screen::new);
		event.register(CaldrukimodModMenus.YAP_DRUKI_PAGE_4.get(), YapDrukiPage4Screen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}