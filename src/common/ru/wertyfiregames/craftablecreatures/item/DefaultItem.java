/**
 * File created on 17:13 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.item;

import net.minecraft.src.CreativeTabs;
import net.minecraft.src.Item;
import ru.wertyfiregames.craftablecreatures.init.CCTextures;

public class DefaultItem extends Item {
    public DefaultItem(int id, String name, int textureIndex, CreativeTabs creativeTab) {
        this(id, name, creativeTab);
        setIconIndex(textureIndex);
    }

    public DefaultItem(int id, String name, CreativeTabs creativeTab) {
        super(id);
        setTextureFile(CCTextures.itemAtlas);
        setItemName(name);
        setCreativeTab(creativeTab);
    }
}