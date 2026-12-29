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

package cc.cosmetica.core.mixin.nametags;

import cc.cosmetica.core.impl.NametagRenderer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPortraitWidget.class)
public class InventoryScreenMixin {
	@Inject(at = @At("HEAD"), method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFFLnet/minecraft/client/renderer/entity/state/EntityRenderState;)V")
	private static void disableOwnNametagTemporarilyIfShown(
			final GuiGraphicsExtractor graphics,
			final int x0,
			final int y0,
			final int x1,
			final int y1,
			final float size,
			final float offsetY,
			final float rotationScale,
			final EntityRenderState entity,
			CallbackInfo info
	) {
		NametagRenderer.setRenderingInventoryEntity(true);
	}

	@Inject(at = @At("RETURN"), method = "extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIFFFLnet/minecraft/client/renderer/entity/state/EntityRenderState;)V")
	private static void reenableNametag(
			final GuiGraphicsExtractor graphics,
			final int x0,
			final int y0,
			final int x1,
			final int y1,
			final float size,
			final float offsetY,
			final float rotationScale,
			final EntityRenderState entity,
			CallbackInfo info
	) {
		NametagRenderer.setRenderingInventoryEntity(false);
	}
}
