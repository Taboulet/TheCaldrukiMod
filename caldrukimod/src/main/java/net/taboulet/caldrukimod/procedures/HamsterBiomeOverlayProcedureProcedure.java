package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

public class HamsterBiomeOverlayProcedureProcedure {
	public static String execute(double x, double z, Entity entity) {
		if (entity == null)
			return "";
		if (entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).Closest_Hamsterdam.equals((new Vec3(0, 0, 0)))) {
			return "";
		} else {
			return Math.round(entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).Closest_Hamsterdam.distanceTo((new Vec3(x, (entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).Closest_Hamsterdam.y()), z)))) + "";
		}
	}
}