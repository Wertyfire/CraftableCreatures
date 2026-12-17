/**
 * File created on 17:50 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.creativetab;

import net.minecraft.src.CreativeTabs;
import net.minecraft.src.Item;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

public class CCCreativeTabs {
    public static final CreativeTabs tabCraftableCreatures = new CreativeTabs("craftableCreatures") {
        @Override
        public Item getTabIconItem() {
            return CCItems.spawnEggTemplate;
        }
    };
}