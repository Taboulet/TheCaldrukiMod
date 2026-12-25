/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.taboulet.caldrukimod.init;

import net.taboulet.caldrukimod.procedures.YapDrukiFirstLogInProcedure;
import net.taboulet.caldrukimod.procedures.MessagesFunnyStuffProcedure;

@SuppressWarnings("InstantiationOfUtilityClass")
public class CaldrukimodModProcedures {
	public static void load() {
		new MessagesFunnyStuffProcedure();
		new YapDrukiFirstLogInProcedure();
	}
}