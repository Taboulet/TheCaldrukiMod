/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.taboulet.caldrukimod.init;

import net.taboulet.caldrukimod.block.EnriqueOreBlock;
import net.taboulet.caldrukimod.block.AdrianOreBlock;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;

import java.util.function.Predicate;

import com.mojang.serialization.MapCodec;

public class CaldrukimodModFeatures {
	public static void load() {
		addToBiomes("adrian_ore", AdrianOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
		addToBiomes("enrique_ore", EnriqueOreBlock.GENERATE_BIOMES, GenerationStep.Decoration.UNDERGROUND_ORES);
	}

	private static void addToBiomes(String registryname, Predicate<BiomeSelectionContext> biomes, GenerationStep.Decoration stage) {
		BiomeModifications.addFeature(biomes, stage, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, registryname)));
	}

	private static void registerType(String registryname, MapCodec<? extends Feature> codec) {
		Registry.register(BuiltInRegistries.FEATURE_TYPE, Identifier.fromNamespaceAndPath(CaldrukimodMod.MODID, registryname), codec);
	}
}