package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.init.CaldrukimodModMobEffects;
import net.taboulet.caldrukimod.init.CaldrukimodModItems;
import net.taboulet.caldrukimod.init.CaldrukimodModEntities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;

public class MessagesFunnyStuffProcedure {
	public static boolean eventResult = true;

	public MessagesFunnyStuffProcedure() {
		ServerMessageEvents.ALLOW_CHAT_MESSAGE.register((message, sender, params) -> {
			execute(sender.level(), sender.getX(), sender.getY(), sender.getZ(), sender, message.decoratedContent().getString());
			boolean result = eventResult;
			eventResult = true;
			return result;
		});
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, String text) {
		if (entity == null || text == null)
			return;
		if (text.contains("hi ") || text.endsWith("hi")) {
			if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getEnchantments()
					.getLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, Identifier.parse("caldrukimod:blessing_of_the_hi")))) != 0) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(CaldrukimodModItems.HI_FRAGMENT).copy();
					_setstack.setCount(1);
					_player.addItem(_setstack);
				}
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CaldrukimodModMobEffects.HICURSE, 40, 1));
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = CaldrukimodModEntities.HI_CREATURE.spawn(_level, BlockPos.containing(x, y + 5, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
			}
		}
	}
}