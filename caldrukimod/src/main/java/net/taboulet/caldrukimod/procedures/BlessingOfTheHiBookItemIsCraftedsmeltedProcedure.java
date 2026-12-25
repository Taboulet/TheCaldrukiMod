package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.init.CaldrukimodModItems;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class BlessingOfTheHiBookItemIsCraftedsmeltedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack book = ItemStack.EMPTY;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(CaldrukimodModItems.BLESSING_OF_THE_HI_BOOK.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
		book = new ItemStack(Items.ENCHANTED_BOOK).copy();
		book.enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("caldrukimod:blessing_of_the_hi"))), 1);
		if (entity instanceof Player _player) {
			ItemStack _setstack = book.copy();
			_setstack.setCount(1);
			_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
		}
	}
}