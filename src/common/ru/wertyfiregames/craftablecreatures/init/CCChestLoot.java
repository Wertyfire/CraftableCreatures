/**
 * File created on 20:53 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import net.minecraft.src.ItemStack;
import net.minecraft.src.WeightedRandomChestContent;
import net.minecraftforge.common.ChestGenHooks;
import net.minecraftforge.common.DungeonHooks;
import ru.wertyfiregames.craftablecreatures.item.ItemSoulElement;

public class CCChestLoot {
    public static void register() {
        for (int i = 0; i < ItemSoulElement.unlocalizedName.length; i++) {
            DungeonHooks.addDungeonLoot(new ItemStack(CCItems.soulElement, 1, i), 20, 0, 1);
            ChestGenHooks.getInfo(ChestGenHooks.MINESHAFT_CORRIDOR).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 1, 3, 2));
            ChestGenHooks.getInfo(ChestGenHooks.PYRAMID_DESERT_CHEST).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 0, 1, 1));
            ChestGenHooks.getInfo(ChestGenHooks.PYRAMID_JUNGLE_CHEST).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 0, 1, 1));
            ChestGenHooks.getInfo(ChestGenHooks.STRONGHOLD_CORRIDOR).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 0, 1, 1));
            ChestGenHooks.getInfo(ChestGenHooks.STRONGHOLD_LIBRARY).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 0, 1, 1));
            ChestGenHooks.getInfo(ChestGenHooks.STRONGHOLD_CROSSING).addItem(new WeightedRandomChestContent(new ItemStack(CCItems.soulElement, 1, i), 0, 1, 1));
        }
    }
}