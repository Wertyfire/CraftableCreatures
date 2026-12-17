/**
 * File created on 13:25 13.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.compat;

import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.api.CCRegistrar;
import ru.wertyfiregames.craftablecreatures.recipe.CombinerRecipes;
import ru.wertyfiregames.craftablecreatures.recipe.SoulExtractorRecipes;

public class CCRegistrarImpl implements CCRegistrar {
    @Override
    public void info(String message) {
        CraftableCreatures.info(message);
    }
    @Override
    public void info(String message, Object... format) {
        CraftableCreatures.info(message, format);
    }
    @Override
    public void err(String message) {
        CraftableCreatures.err(message);
    }
    @Override
    public void err(String message, Object... format) {
        CraftableCreatures.err(message, format);
    }

    @Override
    public void addExtracting(Block input, ItemStack output, float xp) {
        SoulExtractorRecipes.get().addRecipe(input.blockID, output, xp);
    }
    @Override
    public void addExtracting(Item input, ItemStack output, float xp) {
        SoulExtractorRecipes.get().addRecipe(input.shiftedIndex, output, xp);
    }
    @Override
    public void addExtracting(ItemStack input, ItemStack output, float xp) {
        SoulExtractorRecipes.get().addRecipe(input.itemID, output, xp);
    }

    @Override
    public void addCombining(Item firstInput, Item secondInput, ItemStack output, float xp) {
        CombinerRecipes.get().addRecipe(firstInput, secondInput, output, xp);
    }
    @Override
    public void addCombining(ItemStack firstInput, Item secondInput, ItemStack output, float xp) {
        CombinerRecipes.get().addRecipe(firstInput, secondInput, output, xp);
    }
    @Override
    public void addCombining(Item firstInput, ItemStack secondInput, ItemStack output, float xp) {
        CombinerRecipes.get().addRecipe(firstInput, secondInput, output, xp);
    }
    @Override
    public void addCombining(ItemStack firstInput, ItemStack secondInput, ItemStack output, float xp) {
        CombinerRecipes.get().addRecipe(firstInput, secondInput, output, xp);
    }
}