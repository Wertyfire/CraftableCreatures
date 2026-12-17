/**
 * File created on 20:04 22.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.common;

import cpw.mods.fml.common.ITickHandler;
import cpw.mods.fml.common.TickType;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import ru.wertyfiregames.craftablecreatures.init.CCAchievementList;
import ru.wertyfiregames.craftablecreatures.init.CCBlocks;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

import java.util.EnumSet;

public class CCTickHandler implements ITickHandler {
    @Override
    public void tickEnd(EnumSet<TickType> type, Object... tickData) {
        EntityPlayer player = (EntityPlayer) tickData[0];
        if (player != null) {
            for (ItemStack stack : player.inventory.mainInventory) {
                if (stack != null) {
                    if (stack.getItem().shiftedIndex == CCItems.bluestone.shiftedIndex) {
                        player.triggerAchievement(CCAchievementList.bluedustCollector);
                        continue;
                    }

                    if (stack.getItem().shiftedIndex == CCItems.template.shiftedIndex) {
                        player.triggerAchievement(CCAchievementList.templateManager);
                        continue;
                    }

                    if (stack.getItem().shiftedIndex == CCItems.spawnEggTemplate.shiftedIndex) {
                        player.triggerAchievement(CCAchievementList.mobSpawner);
                        continue;
                    }

                    if (stack.getItem().shiftedIndex == CCBlocks.soulExtractor.blockID) {
                        player.triggerAchievement(CCAchievementList.soulExtractor);
                        continue;
                    }

                    if (stack.getItem().shiftedIndex == CCBlocks.combiner.blockID)
                        player.triggerAchievement(CCAchievementList.combiner);
                }
            }
        }
    }

    @Override
    public EnumSet<TickType> ticks() {
        return EnumSet.of(TickType.PLAYER);
    }

    @Override
    public String getLabel() {
        return "CC Achievement Handler";
    }

    public void tickStart(EnumSet<TickType> type, Object... tickData) {}
}