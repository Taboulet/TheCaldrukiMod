package net.taboulet.caldrukimod.item;

import org.jetbrains.annotations.Nullable;

import net.taboulet.caldrukimod.procedures.BlessingOfTheHiBookItemIsCraftedsmeltedProcedure;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

public class BlessingOfTheHiBookItem extends Item {
	public BlessingOfTheHiBookItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		BlessingOfTheHiBookItemIsCraftedsmeltedProcedure.execute(world, entity);
	}
}