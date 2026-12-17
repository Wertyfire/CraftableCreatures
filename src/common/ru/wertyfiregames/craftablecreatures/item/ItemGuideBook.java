/**
 * File created on 18:31 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.item;

import cpw.mods.fml.common.Side;
import cpw.mods.fml.common.asm.SideOnly;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.StringTranslate;
import net.minecraft.src.World;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.creativetab.CCCreativeTabs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemGuideBook extends DefaultItem {
    public static final Map<String, Short> lastPageForPlayers = new HashMap<>();

    public ItemGuideBook() {
        super(CCConfig.guideBookID, "craftableCreaturesGuideBook", 3, CCCreativeTabs.tabCraftableCreatures);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, List tooltip) {
        tooltip.add(StringTranslate.getInstance().translateKey("craftableCreatures.guide.page1.author")
                + " " + "Wertyfire");
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        player.openGui(CraftableCreatures.INSTANCE, CraftableCreatures.GUI_GUIDE_BOOK, world, (int) player.posX, (int) player.posY, (int) player.posZ);
        return stack;
    }

    public static void setLastPageForPlayer(String uuid, short page) {
        lastPageForPlayers.put(uuid, page);
    }
    public static short getLastPageForPlayer(String uuid) {
        return lastPageForPlayers.get(uuid);
    }
}