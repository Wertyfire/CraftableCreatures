/**
 * File created on 20:38 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class CCRecipes {
    public static void register() {
        //Shapeless recipes
        GameRegistry.addShapelessRecipe(new ItemStack(CCItems.spawnEggTemplate),
                new ItemStack(Item.egg), new ItemStack(CCItems.template));
        GameRegistry.addShapelessRecipe(new ItemStack(CCItems.bluestone, 9),
                new ItemStack(CCBlocks.bluestoneBlock));
        GameRegistry.addShapelessRecipe(new ItemStack(CCItems.guideBook),
                new ItemStack(Item.book), new ItemStack(CCItems.soulElement));

        //Shaped recipes
        GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(CCItems.template), true,
                new Object[] {"SR", "RS", 'R', "dustBluestone", 'S', Item.paper})); //keep new Object[]!
        GameRegistry.addRecipe(new ItemStack(CCBlocks.bluestoneBlock),
                "SSS", "SSS", "SSS", 'S', CCItems.bluestone);
        GameRegistry.addRecipe(new ItemStack(CCBlocks.soulExtractor),
                "SSS", "SUS", "SAS", 'S', Block.cobblestone, 'U', CCBlocks.bluestoneBlock, 'A', Block.stoneOvenIdle);
        GameRegistry.addRecipe(new ItemStack(CCBlocks.combiner),
                "SSS", "SUS", "SAS", 'S', Block.cobblestone, 'U', CCItems.template, 'A', Block.torchRedstoneActive);

        //Smelting recipes
        GameRegistry.addSmelting(CCBlocks.bluestoneOre.blockID, new ItemStack(CCItems.bluestone), 0.7f);
    }
}