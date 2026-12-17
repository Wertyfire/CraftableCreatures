/**
 * File created on 18:05 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.src.Block;
import net.minecraft.src.Material;
import ru.wertyfiregames.craftablecreatures.block.BlockCCOre;
import ru.wertyfiregames.craftablecreatures.block.BlockCombiner;
import ru.wertyfiregames.craftablecreatures.block.BlockSoulExtractor;
import ru.wertyfiregames.craftablecreatures.block.DefaultBlock;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.creativetab.CCCreativeTabs;

public class CCBlocks {
    public static final Block bluestoneBlock = new DefaultBlock(CCConfig.bluestoneBlockID, "bluestoneBlock",
            0, Material.iron, CCCreativeTabs.tabCraftableCreatures, "pickaxe", 2, 5f, 10f);
    public static final Block bluestoneOre = new BlockCCOre(CCConfig.bluestoneOreID, "bluestoneOre",
            1, CCCreativeTabs.tabCraftableCreatures, 2, 3f, 5f);
    public static final Block soulExtractor = new BlockSoulExtractor(CCConfig.soulExtractorID, false);
    public static final Block litSoulExtractor = new BlockSoulExtractor(CCConfig.litSoulExtractorID, true);
    public static final Block combiner = new BlockCombiner(CCConfig.combinerID, false);
    public static final Block litCombiner = new BlockCombiner(CCConfig.litCombinerID, true);

    public static void register() {
        GameRegistry.registerBlock(bluestoneBlock);
        GameRegistry.registerBlock(bluestoneOre);
        GameRegistry.registerBlock(soulExtractor, BlockSoulExtractor.SoulExtractorItemBlock.class);
        GameRegistry.registerBlock(litSoulExtractor);
        GameRegistry.registerBlock(combiner, BlockCombiner.CombinerItemBlock.class);
        GameRegistry.registerBlock(litCombiner);
    }
}