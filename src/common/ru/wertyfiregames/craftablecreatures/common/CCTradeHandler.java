/**
 * File created on 20:02 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.common;

import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.src.*;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

import java.util.Random;

public class CCTradeHandler implements VillagerRegistry.IVillageTradeHandler {
    @Override
    public void manipulateTradesForVillager(EntityVillager villager, MerchantRecipeList recipeList, Random random) {
        if (villager.getProfession() == 2)
            recipeList.add(new MerchantRecipe(new ItemStack(Item.emerald, 15),
                    new ItemStack(CCItems.soulElement, 1, 0),
                    new ItemStack(CCItems.soulElement, 1, random.nextInt(22))));
    }
}