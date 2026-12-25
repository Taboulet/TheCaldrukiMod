package net.taboulet.caldrukimod.item;

import net.taboulet.caldrukimod.procedures.NoSayingHiInFandrukisPhonkDiskRightclickedOnBlockProcedure;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionResult;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class NoSayingHiInFandrukisPhonkDiskItem extends Item {
	public NoSayingHiInFandrukisPhonkDiskItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, "no_saying_hi_in_fandrukis_phonk_disk"))));
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		NoSayingHiInFandrukisPhonkDiskRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getLevel().getBlockState(context.getClickedPos()),
				context.getPlayer());
		return InteractionResult.SUCCESS;
	}
}