package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.procedures.JonklanchorFabricProcedure;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;

public class JonklanchorItem extends Item {
	public JonklanchorItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		JonklanchorFabricProcedure.execute(entity);
		return ar;
	}
}