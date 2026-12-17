/**
 * File created on 20:51 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.compat;

import net.minecraftforge.oredict.OreDictionary;
import ru.wertyfiregames.craftablecreatures.init.CCBlocks;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

public class CCOreDictionary {
    public static void register() {
//        Ores
        OreDictionary.registerOre("oreBluestone", CCBlocks.bluestoneOre);

//        Blocks
        OreDictionary.registerOre("blockBluestone", CCBlocks.bluestoneBlock);

//        Dusts
        OreDictionary.registerOre("dustBluestone", CCItems.bluestone);
    }
}