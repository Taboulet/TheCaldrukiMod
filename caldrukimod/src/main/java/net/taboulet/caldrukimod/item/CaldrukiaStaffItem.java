package net.taboulet.caldrukimod.item;

import org.jetbrains.annotations.Nullable;

import net.taboulet.caldrukimod.procedures.HiWandRightclickedProcedure;
import net.taboulet.caldrukimod.procedures.CaldrukiaStaffLivingEntityIsHitWithItemProcedure;
import net.taboulet.caldrukimod.procedures.CaldrukiaStaffItemInInventoryTickProcedure;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;

public class CaldrukiaStaffItem extends Item {
	public CaldrukiaStaffItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1).attributes(ItemAttributeModifiers.builder()
				.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, "caldrukia_staff_0"), 1.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.ANY).build()));
	}

	@Override
	public int getUseDuration(ItemStack itemstack, LivingEntity livingEntity) {
		return 2;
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
		CaldrukiaStaffLivingEntityIsHitWithItemProcedure.execute(entity);
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		CaldrukiaStaffItemInInventoryTickProcedure.execute(entity, itemstack);
	}
}