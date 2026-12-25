package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;
import net.taboulet.caldrukimod.init.CaldrukimodModItems;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;

import javax.annotation.Nullable;

@EventBusSubscriber
public class YapDrukiFirstLogInProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (!entity.getData(CaldrukimodModVariables.PLAYER_VARIABLES).DidPlayerReceiveYapDruki) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(CaldrukimodModItems.THE_YAP_DRUKI.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
			{
				CaldrukimodModVariables.PlayerVariables _vars = entity.getData(CaldrukimodModVariables.PLAYER_VARIABLES);
				_vars.DidPlayerReceiveYapDruki = true;
				_vars.markSyncDirty();
			}
		}
	}
}