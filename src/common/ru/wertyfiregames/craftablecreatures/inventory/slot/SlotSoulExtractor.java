/**
 * File created on 20:53 21.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.inventory.slot;

import net.minecraft.src.*;
import ru.wertyfiregames.craftablecreatures.api.CraftableCreaturesRegistry;
import ru.wertyfiregames.craftablecreatures.init.CCAchievementList;
import ru.wertyfiregames.craftablecreatures.recipe.SoulExtractorRecipes;

public class SlotSoulExtractor extends Slot {
    private EntityPlayer player;
    private int xpGained;

    public SlotSoulExtractor(EntityPlayer player, IInventory inv, int index, int x, int y) {
        super(inv, index, x, y);
        this.player = player;
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return false;
    }

    @Override
    public ItemStack decrStackSize(int amount) {
        if (getHasStack()) xpGained += Math.min(amount, getStack().stackSize);
        return super.decrStackSize(amount);
    }

    @Override
    public void onPickupFromSlot(ItemStack stack) {
        onCrafting(stack);
        super.onPickupFromSlot(stack);
    }

    @Override
    protected void onCrafting(ItemStack stack, int amount) {
        xpGained += amount;
        onCrafting(stack);
    }

    @Override
    protected void onCrafting(ItemStack stack) {
        stack.onCrafting(player.worldObj, player, xpGained);
        if (!player.worldObj.isRemote) {
            int remainingXp = xpGained;
            float xps = SoulExtractorRecipes.get().getExtractingExperience(stack);
            int orbs;

            if (xps == 0f) remainingXp = 0;
            else if (xps < 1f) {
                orbs = MathHelper.floor_float(remainingXp * xps);
                if (orbs < MathHelper.ceiling_float_int(remainingXp * xps) && Math.random() < remainingXp * xps - orbs) ++orbs;
                remainingXp = orbs;
            }

            while (remainingXp > 0) {
                orbs = EntityXPOrb.getXPSplit(remainingXp);
                remainingXp -= orbs;
                player.worldObj.spawnEntityInWorld(new EntityXPOrb(player.worldObj, player.posX, player.posY + 0.5d, player.posZ + 0.5d, orbs));
            }
        }

        xpGained = 0;

        CraftableCreaturesRegistry.onSoulExtractedEvent(player, stack);

        player.triggerAchievement(CCAchievementList.extractSoul);
    }
}