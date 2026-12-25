package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.procedures.FurryWandLivingEntityIsHitWithItemProcedure;
import net.taboulet.caldrukimod.procedures.FurryWandEveryTickWhileUsingItemProcedure;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class FurryWandItem extends Item {
	public FurryWandItem() {
		super(new Item.Properties().stacksTo(1));
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return UseAnim.BRUSH;
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		FurryWandLivingEntityIsHitWithItemProcedure.execute(entity, sourceentity);
		return retval;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		FurryWandEveryTickWhileUsingItemProcedure.execute(entity, itemstack);
	}
}