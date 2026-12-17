/**
 * File created on 17:16 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import net.minecraftforge.client.MinecraftForgeClient;

public class CCTextures {
    public static final String blockAtlas = "/craftablecreatures/block_textures.png";
    public static final String itemAtlas = "/craftablecreatures/item_textures.png";

    public static void load() {
        MinecraftForgeClient.preloadTexture(blockAtlas);
        MinecraftForgeClient.preloadTexture(itemAtlas);
    }
}