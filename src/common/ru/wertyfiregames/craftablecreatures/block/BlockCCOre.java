/**
 * File created on 19:16 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.block;

import net.minecraft.src.CreativeTabs;
import net.minecraft.src.Material;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;
import ru.wertyfiregames.craftablecreatures.init.CCBlocks;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

import java.util.Random;

public class BlockCCOre extends DefaultBlock {
    public BlockCCOre(int id, String name, int textureIndex, CreativeTabs creativeTab, int level, float hardness, float resistance) {
        super(id, name, textureIndex, Material.rock, creativeTab, "pickaxe", level, hardness, resistance);
    }

    @Override
    public int idDropped(int metadata, Random random, int fortune) {
        return this.blockID == CCBlocks.bluestoneOre.blockID ? CCItems.bluestone.shiftedIndex : this.blockID;
    }

    @Override
    public int quantityDropped(Random random) {
        return this.blockID == CCBlocks.bluestoneOre.blockID ? random.nextInt(2) + 1 : super.quantityDropped(random);
    }

    @Override
    public int quantityDroppedWithBonus(int fortune, Random random) {
        int quantity = this.quantityDropped(random);
        return quantity + random.nextInt(fortune + 1);
    }

    @Override
    public void dropBlockAsItemWithChance(World world, int x, int y, int z, int metadata, float par6, int fortune) {
        super.dropBlockAsItemWithChance(world, x, y, z, metadata, par6, fortune);

        if (idDropped(metadata, world.rand, fortune) != this.blockID) {
            int exp = 0;

            if (this.blockID == CCBlocks.bluestoneOre.blockID) exp = MathHelper.getRandomIntegerInRange(world.rand, 0, 2);

            dropXpOnBlockBreak(world, x, y, z, exp);
        }
    }
}