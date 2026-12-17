/**
 * File created on 17:08 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import net.minecraft.src.Item;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.creativetab.CCCreativeTabs;
import ru.wertyfiregames.craftablecreatures.item.DefaultItem;
import ru.wertyfiregames.craftablecreatures.item.ItemGuideBook;
import ru.wertyfiregames.craftablecreatures.item.ItemSoulElement;

public class CCItems {
    public static final Item bluestone = new DefaultItem(CCConfig.bluestoneID, "bluestone", 0, CCCreativeTabs.tabCraftableCreatures);
    public static final Item template = new DefaultItem(CCConfig.templateID, "template", 1, CCCreativeTabs.tabCraftableCreatures);
    public static final Item spawnEggTemplate = new DefaultItem(CCConfig.spawnEggTemplateID, "spawnEggTemplate", 2, CCCreativeTabs.tabCraftableCreatures);
    public static final Item ocelotTail = new DefaultItem(CCConfig.ocelotTailID, "ocelotTail", 29, CCCreativeTabs.tabCraftableCreatures);
    public static final Item guideBook = new ItemGuideBook();
    public static final Item soulElement = new ItemSoulElement();

    public static void register() {}
}