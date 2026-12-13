package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.resources.Identifier;

public class HiItemRunItem extends Item {
	public HiItemRunItem(Item.Properties properties) {
		super(properties.attributes(ItemAttributeModifiers.builder()
				.add(Attributes.MOVEMENT_SPEED, new AttributeModifier(Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, "hi_item_run_0"), 2.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.OFFHAND).build()));
	}
}