package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.network.CaldrukimodModVariables;
import net.taboulet.caldrukimod.CaldrukimodMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

public class MapDrukiLocatingFinalProcedureButrlyFinalProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double LocationBiomeX = 0;
		double LocationBiomeY = 0;
		double LocationBiomeZ = 0;
		double ActionAmount = 0;
		double ActionAmountButTemp = 0;
		boolean IsBiomeFound = false;
		if ((entity.level().dimension() + "").equals("ResourceKey[minecraft:dimension / caldrukimod:caldrukia]")) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 20000);
			LocationBiomeX = 0;
			LocationBiomeY = 0;
			LocationBiomeZ = 0;
			ActionAmount = 0;
			IsBiomeFound = false;
			ActionAmountButTemp = 0;
			while (!IsBiomeFound && ActionAmount <= 1500) {
				ActionAmount = ActionAmount + 1;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z + ActionAmount)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x + ActionAmount, y, (z + ActionAmount) - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
							LocationBiomeX = x + ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = (z + ActionAmount) - ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing((x + ActionAmount) - ActionAmountButTemp, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
							LocationBiomeX = (x + ActionAmount) - ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
							LocationBiomeX = x - ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount + ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount + ActionAmountButTemp, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:hamster_biome")) == true) {
							LocationBiomeX = x - ActionAmount + ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z + ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
			}
			if (IsBiomeFound) {
				{
					CaldrukimodModVariables.PlayerVariables _vars = entity.getData(CaldrukimodModVariables.PLAYER_VARIABLES);
					_vars.Closest_Hamsterdam = new Vec3(LocationBiomeX, LocationBiomeY, LocationBiomeZ);
					_vars.markSyncDirty();
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("No Hamster biome was found"), false);
			}
			LocationBiomeX = 0;
			LocationBiomeY = 0;
			LocationBiomeZ = 0;
			ActionAmount = 0;
			IsBiomeFound = false;
			ActionAmountButTemp = 0;
			while (!IsBiomeFound && ActionAmount <= 1500) {
				ActionAmount = ActionAmount + 1;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z + ActionAmount)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x + ActionAmount, y, (z + ActionAmount) - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
							LocationBiomeX = x + ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = (z + ActionAmount) - ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing((x + ActionAmount) - ActionAmountButTemp, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
							LocationBiomeX = (x + ActionAmount) - ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
							LocationBiomeX = x - ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount + ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount + ActionAmountButTemp, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:furry_biome")) == true) {
							LocationBiomeX = x - ActionAmount + ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z + ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
			}
			if (IsBiomeFound) {
				{
					CaldrukimodModVariables.PlayerVariables _vars = entity.getData(CaldrukimodModVariables.PLAYER_VARIABLES);
					_vars.Closest_Furry = new Vec3(LocationBiomeX, LocationBiomeY, LocationBiomeZ);
					_vars.markSyncDirty();
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("No Furry biome was found"), false);
			}
			LocationBiomeX = 0;
			LocationBiomeY = 0;
			LocationBiomeZ = 0;
			ActionAmount = 0;
			IsBiomeFound = false;
			ActionAmountButTemp = 0;
			while (!IsBiomeFound && ActionAmount <= 1500) {
				ActionAmount = ActionAmount + 1;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z + ActionAmount)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x + ActionAmount, y, (z + ActionAmount) - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
							LocationBiomeX = x + ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = (z + ActionAmount) - ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x + ActionAmount, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
					LocationBiomeX = x + ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing((x + ActionAmount) - ActionAmountButTemp, y, z - ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
							LocationBiomeX = (x + ActionAmount) - ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z - ActionAmount;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z - ActionAmount + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
							LocationBiomeX = x - ActionAmount;
							LocationBiomeY = y;
							LocationBiomeZ = z - ActionAmount + ActionAmountButTemp;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				if (world.getBiome(BlockPos.containing(x - ActionAmount, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
					LocationBiomeX = x - ActionAmount;
					LocationBiomeY = y;
					LocationBiomeZ = z + ActionAmountButTemp;
					IsBiomeFound = true;
				} else {
					while (!IsBiomeFound && ActionAmountButTemp != ActionAmount * 2) {
						if (world.getBiome(BlockPos.containing(x - ActionAmount + ActionAmountButTemp, y, z + ActionAmountButTemp)).is(ResourceLocation.parse("caldrukimod:crine_biome")) == true) {
							LocationBiomeX = x - ActionAmount + ActionAmountButTemp;
							LocationBiomeY = y;
							LocationBiomeZ = z + ActionAmount;
							IsBiomeFound = true;
						} else {
							ActionAmountButTemp = ActionAmountButTemp + 1;
						}
					}
				}
				ActionAmountButTemp = 0;
				CaldrukimodMod.LOGGER.info(("Loading MapDruki Request : " + (ActionAmount + "/1500")));
			}
			if (IsBiomeFound) {
				{
					CaldrukimodModVariables.PlayerVariables _vars = entity.getData(CaldrukimodModVariables.PLAYER_VARIABLES);
					_vars.Closest_Crine = new Vec3(LocationBiomeX, LocationBiomeY, LocationBiomeZ);
					_vars.markSyncDirty();
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("No crine biome was found"), false);
			}
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 1000);
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cThe MapDruki only works in Caldrukia"), false);
		}
	}
}