package net.taboulet.caldrukimod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

public class JonklanchorFabricProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof ServerPlayer _player)
			_player.sendSystemMessage(Component.literal("\u00A7cThe Jonklanchor/Jonklanchor Portal doesn't work in the Fabric version"), false);
	}
}