/*
 * Copyright 2024, 2025 Cosmetica
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package cc.cosmetica.core.mixin;

import cc.cosmetica.core.CosmeticaCore;
import cc.cosmetica.core.impl.BlockModelManager;
import cc.cosmetica.core.impl.MasterCosmeticManager;
import cc.cosmetica.core.util.LifetimeResources;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tick the {@link cc.cosmetica.core.impl.BlockModelManager} gc and up the master cosmetic manager tick count.
 */
@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Inject(at = @At("HEAD"), method="tick")
	private void onTick(CallbackInfo ci) {
		MasterCosmeticManager.tickCount++;
		BlockModelManager.gc();

		if ((MasterCosmeticManager.tickCount & 16383) == 0) { // about every 13.6 minutes
			BlockModelManager.IMAGE_CACHE_MANAGER.saveAsync();
		}

		LifetimeResources.tickTextures();
	}

	@Inject(method="close", at = @At(value="INVOKE", target="Lnet/minecraft/server/packs/resources/ReloadableResourceManager;close()V", shift=At.Shift.AFTER))
	private void onShutdown(CallbackInfo ci) {
		CosmeticaCore.onShutdown();
	}
}
