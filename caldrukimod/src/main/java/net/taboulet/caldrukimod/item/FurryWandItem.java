package net.taboulet.caldrukimod.item;

import org.jetbrains.annotations.Nullable;

import net.taboulet.caldrukimod.procedures.FurryWandLivingEntityIsHitWithItemProcedure;
import net.taboulet.caldrukimod.procedures.FurryWandEveryTickWhileUsingItemProcedure;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

public class FurryWandItem extends Item {
	public FurryWandItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.BRUSH;
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		FurryWandLivingEntityIsHitWithItemProcedure.execute(entity, sourceentity);
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		FurryWandEveryTickWhileUsingItemProcedure.execute(entity, itemstack);
	}
}