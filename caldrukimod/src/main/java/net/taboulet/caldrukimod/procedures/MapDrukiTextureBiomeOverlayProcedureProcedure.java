package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;

public class MapDrukiTextureBiomeOverlayProcedureProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return !entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).Closest_Hamsterdam.equals((new Vec3(0, 0, 0)));
	}
}