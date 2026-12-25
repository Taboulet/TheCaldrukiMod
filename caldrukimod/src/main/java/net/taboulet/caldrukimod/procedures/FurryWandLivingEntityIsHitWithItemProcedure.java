package net.taboulet.caldrukimod.procedures;

import net.taboulet.caldrukimod.init.CaldrukimodModMobEffects;
import net.taboulet.caldrukimod.entity.FurryBossEntity;
import net.taboulet.caldrukimod.entity.CaptEntity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class FurryWandLivingEntityIsHitWithItemProcedure {
	public static void execute(Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (sourceentity instanceof FurryBossEntity || sourceentity instanceof CaptEntity) {
			if (Mth.nextInt(RandomSource.create(), 1, 4) == 4) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CaldrukimodModMobEffects.FURRY_EFFECT, 60, 1));
			}
		} else {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(CaldrukimodModMobEffects.FURRY_EFFECT, 60, 1));
		}
	}
}