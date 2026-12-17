/**
 * File created on 20:12 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.world;

import cpw.mods.fml.common.IWorldGenerator;
import net.minecraft.src.Block;
import net.minecraft.src.IChunkProvider;
import net.minecraft.src.World;
import net.minecraft.src.WorldGenMinable;
import ru.wertyfiregames.craftablecreatures.init.CCBlocks;

import java.util.Random;

public class CCWorldOreGenerator implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        switch (world.provider.dimensionId) {
            case -1:
                generateNether(world, random, chunkX * 16, chunkZ * 16);
            case 0:
                generateSurface(world, random, chunkX * 16, chunkZ * 16);
            case 1:
                generateEnd(world, random, chunkX * 16, chunkZ * 16);
        }
    }

    private void generateNether(World world, Random random, int x, int z) {
    }

    private void generateSurface(World world, Random random, int x, int z) {
        addOreSpawn(CCBlocks.bluestoneOre, world, random, x, z, 16, 16, 6, 12,15, 45);
    }

    private void generateEnd(World world, Random random, int x, int z) {
    }

    private void addOreSpawn(Block block, World world, Random random, int blockXPos, int blockZPos, int maxX, int maxZ, int maxVeinSize, int chancesToSpawn, int minY, int maxY) {
        for (int i = 0; i < chancesToSpawn; i++) {
            int posX = blockXPos + random.nextInt(maxX);
            int posY = minY + random.nextInt(maxY - minY);
            int posZ = blockZPos + random.nextInt(maxZ);
            new WorldGenMinable(block.blockID, maxVeinSize).generate(world, random, posX, posY, posZ);
        }
    }
}