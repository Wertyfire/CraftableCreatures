/**
 * File created on 18:52 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.block;

import net.minecraft.src.Block;
import net.minecraft.src.CreativeTabs;
import net.minecraft.src.Material;
import net.minecraftforge.common.MinecraftForge;
import ru.wertyfiregames.craftablecreatures.init.CCTextures;

public class DefaultBlock extends Block {
    public DefaultBlock(int id, String name, int textureIndex, Material material, CreativeTabs creativeTab, String tool, int level, float hardness, float resistance) {
        this(id, name, material, creativeTab, tool, level, hardness, resistance);
        blockIndexInTexture = textureIndex;
    }

    public DefaultBlock(int id, String name, Material material, CreativeTabs creativeTab, String tool, int level, float hardness, float resistance) {
        super(id, material);
        setTextureFile(CCTextures.blockAtlas);
        setBlockName(name);
        setCreativeTab(creativeTab);
        setHardness(hardness);
        setResistance(resistance);
        MinecraftForge.setBlockHarvestLevel(this, tool, level);
    }
}