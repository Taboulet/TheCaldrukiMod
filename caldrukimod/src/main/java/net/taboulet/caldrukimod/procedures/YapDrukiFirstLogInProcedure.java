package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;
import net.taboulet.caldrukimod.init.CaldrukimodModItems;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public class YapDrukiFirstLogInProcedure {
	public static boolean eventResult = true;

	public YapDrukiFirstLogInProcedure() {
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			execute(handler.getPlayer());
		});
	}

	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES).DidPlayerReceiveYapDruki) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(CaldrukimodModItems.THE_YAP_DRUKI).copy();
				_setstack.setCount(1);
				_player.addItem(_setstack);
			}
			{
				CaldrukimodModVariables.PlayerVariables _vars = entity.getAttachedOrCreate(CaldrukimodModVariables.PLAYER_VARIABLES);
				_vars.DidPlayerReceiveYapDruki = true;
				_vars.markSyncDirty();
			}
		}
	}
}