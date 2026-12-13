package com.jett.client.module;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Hides every block except ores and a few valuables; adds client-side night vision so they are visible. */
public class Xray extends Module {
	public Xray() {
		super("Xray", "See ores, debris, spawners and chests through the terrain.", Category.RENDER);
	}

	public static boolean isTarget(BlockState s) {
		return s.is(Blocks.COAL_ORE) || s.is(Blocks.DEEPSLATE_COAL_ORE)
			|| s.is(Blocks.IRON_ORE) || s.is(Blocks.DEEPSLATE_IRON_ORE)
			|| s.is(Blocks.GOLD_ORE) || s.is(Blocks.DEEPSLATE_GOLD_ORE)
			|| s.is(Blocks.COPPER_ORE) || s.is(Blocks.DEEPSLATE_COPPER_ORE)
			|| s.is(Blocks.REDSTONE_ORE) || s.is(Blocks.DEEPSLATE_REDSTONE_ORE)
			|| s.is(Blocks.LAPIS_ORE) || s.is(Blocks.DEEPSLATE_LAPIS_ORE)
			|| s.is(Blocks.DIAMOND_ORE) || s.is(Blocks.DEEPSLATE_DIAMOND_ORE)
			|| s.is(Blocks.EMERALD_ORE) || s.is(Blocks.DEEPSLATE_EMERALD_ORE)
			|| s.is(Blocks.NETHER_QUARTZ_ORE) || s.is(Blocks.NETHER_GOLD_ORE)
			|| s.is(Blocks.ANCIENT_DEBRIS) || s.is(Blocks.SPAWNER)
			|| s.is(Blocks.CHEST) || s.is(Blocks.TRAPPED_CHEST) || s.is(Blocks.ENDER_CHEST);
	}

	@Override
	protected void onEnable(Minecraft mc) { reload(mc); }

	@Override
	protected void onDisable(Minecraft mc) {
		if (mc.player != null && mc.player.hasEffect(BuiltInRegistries.MOB_EFFECT.wrapAsHolder(MobEffects.NIGHT_VISION.value()))) {
			mc.player.removeEffect(BuiltInRegistries.MOB_EFFECT.wrapAsHolder(MobEffects.NIGHT_VISION.value()));
		}
		reload(mc);
	}

	private void reload(Minecraft mc) {
		if (mc.levelExtractor != null) mc.execute(mc.levelExtractor::allChanged);
	}

	@Override
	public void onTick(Minecraft mc) {
		if (mc.player == null) return;
		var nv = BuiltInRegistries.MOB_EFFECT.wrapAsHolder(MobEffects.NIGHT_VISION.value());
		MobEffectInstance current = mc.player.getEffect(nv);
		if (current == null || current.getDuration() < 300) {
			mc.player.addEffect(new MobEffectInstance(nv, 420, 0));
		}
	}
}
