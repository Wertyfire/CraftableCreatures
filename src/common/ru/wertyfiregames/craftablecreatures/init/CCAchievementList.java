/**
 * File created on 20:25 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import net.minecraft.src.Achievement;
import net.minecraft.src.Item;
import net.minecraftforge.common.AchievementPage;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;

public class CCAchievementList {
    public static final Achievement thanksForDownload = new Achievement(CCConfig.thanksForDownloadAchID,
            "craftableCreatures.thanksForDownload", 2, -1,
            CCItems.guideBook, null).registerAchievement();
    public static final Achievement bluedustCollector = new Achievement(CCConfig.bluestoneCollectorID,
            "craftableCreatures.bluedustCollector", 0, 0, CCItems.bluestone, thanksForDownload).registerAchievement();
    public static final Achievement templateManager = new Achievement(CCConfig.templateManagerID,
            "craftableCreatures.templateManager", 1, 2, CCItems.template, bluedustCollector).registerAchievement();
    public static final Achievement mobSpawner = new Achievement(CCConfig.mobSpawnerID,
            "craftableCreatures.mobSpawner", 2, 1, CCItems.spawnEggTemplate, templateManager).registerAchievement();
    public static final Achievement soulExtractor = new Achievement(CCConfig.soulExtractorAchID, "craftableCreatures.soulExtractor",
            0, -2, CCBlocks.litSoulExtractor, bluedustCollector).registerAchievement();
    public static final Achievement extractSoul = new Achievement(CCConfig.extractSoulID, "craftableCreatures.extractSoul",
            0, -4, CCItems.soulElement, soulExtractor).registerAchievement();
    public static final Achievement combiner = new Achievement(CCConfig.combinerAchID, "craftableCreatures.combiner",
            -2, 0, CCBlocks.litCombiner, bluedustCollector).registerAchievement();
    public static final Achievement combineItem = new Achievement(CCConfig.combineItemsID, "craftableCreatures.combineItem",
            -4, 0, Item.monsterPlacer, combiner).registerAchievement();
    public static void register() {
        AchievementPage.registerAchievementPage(new AchievementPage("Craftable Creatures", thanksForDownload, bluedustCollector, templateManager, mobSpawner, soulExtractor, extractSoul, combiner, combineItem));
    }
}