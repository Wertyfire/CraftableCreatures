/**
 * File created on 16:12 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.config;

import net.minecraftforge.common.Configuration;
import net.minecraftforge.common.Property;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;

public class CCConfig {
    public static boolean checkForUpdates;
    public static int
            bluestoneBlockID,
            bluestoneOreID,
            soulExtractorID,
            litSoulExtractorID,
            combinerID,
            litCombinerID;
    public static int
            bluestoneID,
            templateID,
            spawnEggTemplateID,
            ocelotTailID,
            soulElementID,
            guideBookID;
    public static int
            thanksForDownloadAchID,
            bluestoneCollectorID,
            templateManagerID,
            mobSpawnerID,
            soulExtractorAchID,
            extractSoulID,
            combinerAchID,
            combineItemsID;

    public static void load() {
        checkForUpdates = getBoolean(Configuration.CATEGORY_GENERAL, "checkForUpdates",
                "Allow this mod to check for updates (needs access to internet)", true);

        bluestoneBlockID = getBlockId("bluestoneBlock", 210);
        bluestoneOreID = getBlockId("bluestoneOre", 211);
        soulExtractorID = getBlockId("soulExtractor", 212);
        litSoulExtractorID = getBlockId("litSoulExtractor", 213);
        combinerID = getBlockId("combiner", 214);
        litCombinerID = getBlockId("litCombiner", 215);

        bluestoneID = getItemId("bluestone", 544);
        templateID = getItemId("template", 545);
        spawnEggTemplateID = getItemId("spawnEggTemplate", 546);
        ocelotTailID = getItemId("ocelotTail", 549);
        soulElementID = getItemId("soulElement", 547);
        guideBookID = getItemId("guideBook", 548);

        thanksForDownloadAchID = getIntId(Configuration.CATEGORY_GENERAL, "thanksForDownloadAch", 210); //TODO replace
        bluestoneCollectorID = getIntId(Configuration.CATEGORY_GENERAL, "bluestoneCollectorAch", 211);
        templateManagerID = getIntId(Configuration.CATEGORY_GENERAL, "templateManagerAch", 212);
        mobSpawnerID = getIntId(Configuration.CATEGORY_GENERAL, "mobSpawnerAch", 213);
        soulExtractorAchID = getIntId(Configuration.CATEGORY_GENERAL, "soulExtractorAch", 214);
        extractSoulID = getIntId(Configuration.CATEGORY_GENERAL, "extractSoulAch", 215);
        combinerAchID = getIntId(Configuration.CATEGORY_GENERAL, "combinerAch", 216);
        combineItemsID = getIntId(Configuration.CATEGORY_GENERAL, "combineItemsAch", 217);

        CraftableCreatures.getConfig().save();
    }

    private static int getIntId(String category, String key, int def) {
        Property prop = CraftableCreatures.getConfig().get(category, key, def);
        return prop.getInt(def);
    }

    private static int getItemId(String key, int def) {
        return CraftableCreatures.getConfig().getItem(key, def).getInt();
    }

    private static int getBlockId(String key, int def) {
        return CraftableCreatures.getConfig().getBlock(key, def).getInt();
    }

    @SuppressWarnings("SameParameterValue")
    private static boolean getBoolean(String category, String key, String comment, boolean def) {
        Property prop = CraftableCreatures.getConfig().get(category, key, def);
        prop.comment = comment;
        return prop.getBoolean(def);
    }
}