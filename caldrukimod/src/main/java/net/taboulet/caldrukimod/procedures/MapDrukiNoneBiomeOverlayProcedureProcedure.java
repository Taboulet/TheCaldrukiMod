package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

public class MapDrukiNoneBiomeOverlayProcedureProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).Closest_Hamsterdam.equals((new Vec3(0, 0, 0)))) {
			return "Please first right click with the MapDruki in Caldrukia";
		} else {
			return "";
		}
	}
}