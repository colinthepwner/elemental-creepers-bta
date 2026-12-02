package com.elementalcreepers.mixin;

import com.elementalcreepers.entity.WaterDrain;
import net.minecraft.core.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = World.class, remap = false)
public abstract class WorldTickMixin {
	@Inject(method = "tick", at = @At("TAIL"))
	private void elementalcreepers$drain(CallbackInfo ci) {
		World w = (World) (Object) this;
		if (!w.isClientSide) WaterDrain.tick(w);
	}
}
