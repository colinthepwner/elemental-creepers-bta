package com.elementalcreepers.entity;

import net.minecraft.core.block.Blocks;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class WaterDrain {
	public static final int LIFE_TICKS = 30 * 20;

	private record Puddle(long expire, int[] cells) {}

	private static final Map<World, List<Puddle>> pending = new WeakHashMap<>();
	private static final TilePos pos = new TilePos();

	private WaterDrain() {}

	static void schedule(World world, int[] cells) {
		if (cells.length == 0) return;
		pending.computeIfAbsent(world, w -> new ArrayList<>()).add(new Puddle(world.getWorldTime() + LIFE_TICKS, cells));
	}

	public static void tick(World world) {
		List<Puddle> list = pending.get(world);
		if (list == null || list.isEmpty()) return;
		long now = world.getWorldTime();
		for (Iterator<Puddle> it = list.iterator(); it.hasNext(); ) {
			Puddle p = it.next();

			if (now < p.expire && p.expire - now <= LIFE_TICKS) continue;
			int[] c = p.cells;
			for (int i = 0; i < c.length; i += 3) {
				pos.set(c[i], c[i + 1], c[i + 2]);

				if (world.getBlockType(pos) == Blocks.FLUID_WATER_STILL) world.setBlockTypeNotify(pos, Blocks.AIR);
			}
			it.remove();
		}
	}
}
