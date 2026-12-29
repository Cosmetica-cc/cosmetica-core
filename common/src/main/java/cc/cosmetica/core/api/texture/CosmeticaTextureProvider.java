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

package cc.cosmetica.core.api.texture;

import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureHandle;
import net.minecraft.client.renderer.texture.TextureProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.nio.file.Path;

// TODO don't use TextureManager.release(), then we can use ExternalTextureProvider
public class CosmeticaTextureProvider implements TextureProvider<ExternalTextureProvider.ExternalTexture, CosmeticaTexture> {
    public CosmeticaTextureProvider(CosmeticaTexture handle) {
        this.handle = handle;
    }

    private final CosmeticaTexture handle;

    public ExternalTextureProvider.ExternalTexture prepareState(final ResourceManager resourceManager, final Identifier identifier) throws IOException {
        this.handle.load(resourceManager); // TODO is this right
        return new ExternalTextureProvider.ExternalTexture(this.handle);
    }

    public ExternalTextureProvider.ExternalTexture missingState() {
        return new ExternalTextureProvider.ExternalTexture(this.handle);
    }

    @Override
    public CosmeticaTexture createTexture(ExternalTextureProvider.ExternalTexture state, Identifier identifier) {
        return this.handle;
    }

    @Override
    public void dumpContents(Identifier identifier, Path outputDirectory, CosmeticaTexture texture) {
        // no-op
    }

    @Override
    public void releaseTexture(CosmeticaTexture texture) {
        // FIXME handle it ourselves because we don't need to (and shouldn't) close on resource pack reload
        texture.close();
    }
}
