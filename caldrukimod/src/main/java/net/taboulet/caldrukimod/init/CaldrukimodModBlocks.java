/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.taboulet.caldrukimod.init;

import net.taboulet.caldrukimod.block.*;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class CaldrukimodModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(CaldrukimodMod.MODID);
	public static final DeferredBlock<Block> JONKLERIUM;
	public static final DeferredBlock<Block> DIRT_DRUKI;
	public static final DeferredBlock<Block> CALDRUKIA_PORTAL;
	public static final DeferredBlock<Block> ADRIAN_ORE;
	public static final DeferredBlock<Block> STONE_DRUKI;
	public static final DeferredBlock<Block> ENRIQUE_ORE;
	public static final DeferredBlock<Block> SOUND_BOARD;
	public static final DeferredBlock<Block> FURRY_SUMMONER_BLOCK;
	public static final DeferredBlock<Block> GALAXY_NOTE_SUMMONER_BLOCK;
	public static final DeferredBlock<Block> CALDRUKI_SUMMONER_BLOCK;
	public static final DeferredBlock<Block> JONKL_ANCHOR_PORTAL;
	public static final DeferredBlock<Block> LIGHT_DRUKI;
	public static final DeferredBlock<Block> PUTMEINTHESCREENSHOT_BLOCK;
	static {
		JONKLERIUM = register("jonklerium", JonkleriumBlock::new);
		DIRT_DRUKI = register("dirt_druki", DirtDrukiBlock::new);
		CALDRUKIA_PORTAL = register("caldrukia_portal", CaldrukiaPortalBlock::new);
		ADRIAN_ORE = register("adrian_ore", AdrianOreBlock::new);
		STONE_DRUKI = register("stone_druki", StoneDrukiBlock::new);
		ENRIQUE_ORE = register("enrique_ore", EnriqueOreBlock::new);
		SOUND_BOARD = register("sound_board", SoundBoardBlock::new);
		FURRY_SUMMONER_BLOCK = register("furry_summoner_block", FurrySummonerBlockBlock::new);
		GALAXY_NOTE_SUMMONER_BLOCK = register("galaxy_note_summoner_block", GalaxyNoteSummonerBlockBlock::new);
		CALDRUKI_SUMMONER_BLOCK = register("caldruki_summoner_block", CaldrukiSummonerBlockBlock::new);
		JONKL_ANCHOR_PORTAL = register("jonkl_anchor_portal", JonklAnchorPortalBlock::new);
		LIGHT_DRUKI = register("light_druki", LightDrukiBlock::new);
		PUTMEINTHESCREENSHOT_BLOCK = register("putmeinthescreenshot_block", PutmeinthescreenshotBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}