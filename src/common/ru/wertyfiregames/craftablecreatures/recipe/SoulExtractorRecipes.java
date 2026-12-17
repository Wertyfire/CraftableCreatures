/**
 * File created on 20:08 21.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.recipe;

import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SoulExtractorRecipes {
    private static final SoulExtractorRecipes extractingBase = new SoulExtractorRecipes();
    private final Map<Integer, ItemStack> extractingList = new HashMap<>();
    private final List<ItemStack> extractHelpers = new ArrayList<>();
    private final Map<ItemStack, Float> experienceList = new HashMap<>();

    public static SoulExtractorRecipes get() {
        return extractingBase;
    }

    private SoulExtractorRecipes() {
        addBaseSoul(new ItemStack(CCItems.soulElement, 1, 0));

        extractingList.put(Block.slowSand.blockID, new ItemStack(CCItems.soulElement, 2, 0));
        addRecipe(Item.gunpowder, 1, 0.75f);
        addRecipe(Item.bone, 2, 1.25f);
        addRecipe(Item.spiderEye, 3, 1.25f);
        addRecipe(Item.fermentedSpiderEye, 3, 1.25f);
        addRecipe(Item.rottenFlesh, 4, 0.5f);
        addRecipe(Item.slimeBall, 5, 0.5f);
        addRecipe(Item.ghastTear, 6, 0.875f);
        addRecipe(Item.swordGold, 7, 1.25f);
        addRecipe(Item.enderPearl, 8, 0.875f);
        addRecipe(Item.blazeRod, 11, 1.0f);
        addRecipe(Item.magmaCream, 12, 0.75f);
        addRecipe(Item.porkRaw, 13, 0.25f);
        addRecipe(Block.cloth, 14, 0.25f);
        addRecipe(Item.beefRaw, 15, 0.25f);
        addRecipe(Item.bucketMilk, 15, 0.25f);
        addRecipe(Item.leather, 15, 0.25f);
        addRecipe(Item.chickenRaw, 16, 0.25f);
        addRecipe(Item.egg, 16, 0.25f);
        addRecipe(Item.feather, 16, 0.25f);
        addRecipe(Block.mushroomRed, 19, 1.25f);
        addRecipe(CCItems.ocelotTail, 20, 0.75f);
    }

    public void addRecipe(Item item, int soulIndex, float xp) {
        addRecipe(item.shiftedIndex, new ItemStack(CCItems.soulElement, 1, soulIndex), xp);
    }
    public void addRecipe(Block block, int soulIndex, float xp) {
        addRecipe(block.blockID, new ItemStack(CCItems.soulElement, 1, soulIndex), xp);
    }
    public void addRecipe(int id, ItemStack stack, float xp) {
        extractingList.put(id, stack);
        experienceList.put(stack.copy(), xp);
    }
    public void addBaseSoul(ItemStack helper) {
        extractHelpers.add(helper);
    }

    public ItemStack getExtractingResult(ItemStack ingredient) {
        if (ingredient == null) return null;
        if (ingredient.isItemEqual(new ItemStack(Item.dyePowder)))
            return new ItemStack(CCItems.soulElement, 1, 17);//squid
        else if (ingredient.isItemEqual(new ItemStack(CCItems.soulElement, 1, 3)))
            return new ItemStack(CCItems.soulElement, 1, 9);//spider to cave spider
        else if (ingredient.isItemEqual(new ItemStack(CCItems.soulElement, 1, 2)))
            return new ItemStack(CCItems.soulElement, 1, 18);//skeleton to wolf
        return extractingList.get(ingredient.itemID);
    }
    public float getExtractingExperience(ItemStack result) {
        for (Map.Entry<ItemStack, Float> entry : experienceList.entrySet()) {
            if (areStacksEqual(entry.getKey(), result)) return entry.getValue();
        }
        return 0f;
    }

    private boolean areStacksEqual(ItemStack stack1, ItemStack stack2) {
        return stack1.getItem() == stack2.getItem() && (stack1.getItemDamage() == -1
                || stack2.getItemDamage() == stack1.getItemDamage());
    }

    private boolean extractHelpersStreamAnyMatch(ItemStack stack) {//also mc1.3.2 special
        for (ItemStack helperStack : extractHelpers) {
            if (areStacksEqual(helperStack, stack))
                return true;
        }
        return false;
    }

    public boolean isItemExtractHelper(ItemStack stack) {
//        return extractHelpers.stream().anyMatch(helperStack -> areStacksEqual(helperStack, stack));
        return extractHelpersStreamAnyMatch(stack);
    }

    public Map<Integer, ItemStack> getExtractingList() {
        return extractingList;
    }
}