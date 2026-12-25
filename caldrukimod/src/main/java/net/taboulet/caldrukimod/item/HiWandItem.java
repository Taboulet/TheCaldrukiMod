package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.procedures.HiWandRightclickedProcedure;
import net.taboulet.caldrukimod.procedures.HiWandLivingEntityIsHitWithItemProcedure;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;

public class HiWandItem extends Item {
	public HiWandItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public int getUseDuration(ItemStack itemstack, LivingEntity livingEntity) {
		return 5;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		entity.startUsingItem(hand);
		HiWandRightclickedProcedure.execute(entity);
		return ar;
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		HiWandLivingEntityIsHitWithItemProcedure.execute(entity, sourceentity);
	}
}