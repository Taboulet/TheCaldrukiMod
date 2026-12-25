package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.procedures.BlessingOfTheHiBookItemIsCraftedsmeltedProcedure;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Entity;

public class BlessingOfTheHiBookItem extends Item {
	public BlessingOfTheHiBookItem() {
		super(new Item.Properties().stacksTo(1));
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		BlessingOfTheHiBookItemIsCraftedsmeltedProcedure.execute(world, entity);
	}
}