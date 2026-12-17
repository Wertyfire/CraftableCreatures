/**
 * File created on 14:55 19.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.ModMetadata;
import cpw.mods.fml.common.Side;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkMod;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.TickRegistry;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraftforge.common.Configuration;
import net.minecraftforge.common.MinecraftForge;
import ru.wertyfiregames.craftablecreatures.common.CCEventListener;
import ru.wertyfiregames.craftablecreatures.common.CCTickHandler;
import ru.wertyfiregames.craftablecreatures.common.CCTradeHandler;
import ru.wertyfiregames.craftablecreatures.compat.CCOreDictionary;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.init.*;
import ru.wertyfiregames.craftablecreatures.proxy.CommonProxy;
import ru.wertyfiregames.craftablecreatures.version.CCVersionChecker;
import ru.wertyfiregames.craftablecreatures.world.CCWorldOreGenerator;

import java.io.File;

import static ru.wertyfiregames.craftablecreatures.CraftableCreatures.*;

@NetworkMod(clientSideRequired = true, serverSideRequired = true)
@Mod(modid = modId, version = modVersion, name = name)
public class CraftableCreatures {//TODO api version check
//    Version
    protected static final String modId = "craftable_creatures";
    protected static final String modVersion = "1.0.0";
    protected static final String buildNumber = "01";
    protected static final String modStatus = "r";
    protected static final String matchingApiVersion = "2.1";

//    Name
    protected static final String name = "Craftable Creatures";

//    Config
    private static Configuration config;

//    Gui
    public static final int GUI_SOUL_EXTRACTOR = 0;
    public static final int GUI_COMBINER = 1;
    public static final int GUI_GUIDE_BOOK = 2;

//    Logger
    private static boolean debugMode = Boolean.getBoolean("craftablecreatures.debug");

//    Proxy
    public static final String clientProxy = "ru.wertyfiregames.craftablecreatures.proxy.ClientProxy";
    public static final String commonProxy = "ru.wertyfiregames.craftablecreatures.proxy.CommonProxy";
    @SidedProxy(clientSide = clientProxy, serverSide = commonProxy)
    public static CommonProxy proxy;

//    Instance and metadata
    @Mod.Instance(modId)
    public static CraftableCreatures INSTANCE;
    @Mod.Metadata(modId)
    public static ModMetadata METADATA;

    @Mod.PreInit
    public void preInit(FMLPreInitializationEvent event) {
        File configFile = new File(event.getModConfigurationDirectory().toString() + "/craftableCreatures.cfg");
        config = new Configuration(configFile);
        CCConfig.load();
        debug("Config loaded");
        proxy.loadTextures();
        proxy.loadTranslations();
        CCItems.register();
        debug("Items loaded");
        CCBlocks.register();
        debug("Blocks loaded");
        CCTileEntities.register();
        debug("Tile entities loaded");
        CCVersionChecker.check(getVersion());
        info("Pre initialization of Craftable Creatures complete");
    }

    @Mod.Init
    public void init(FMLInitializationEvent event) {
        CCEventListener eventListener = new CCEventListener();
        MinecraftForge.EVENT_BUS.register(eventListener);
        GameRegistry.registerPlayerTracker(eventListener);
        TickRegistry.registerTickHandler(new CCTickHandler(), Side.SERVER);
        debug("Event handlers loaded");
        NetworkRegistry.instance().registerGuiHandler(this, new CommonProxy());
        debug("Gui handler loaded");
        for (int i = 0; i < 5; i++) {
            VillagerRegistry.instance().registerVillageTradeHandler(i, new CCTradeHandler());
        }
        debug("Villager trades loaded");
        GameRegistry.registerWorldGenerator(new CCWorldOreGenerator());
        debug("Ore generation loaded");
        CCAchievementList.register();
        debug("Achievements loaded");
        CCRecipes.register();
        debug("Recipes loaded");
        proxy.registerParticles();
        CCOreDictionary.register();
        debug("Ore dictionary loaded");
        CCChestLoot.register();
        CCApiInit.register();
        info("Initialization of Craftable Creatures complete");
    }

    @Mod.PostInit
    public void postInit(FMLPostInitializationEvent event) {
        CCApiInit.handleAddons();
        debug("Post initialization of Craftable Creatures complete");
    }

//    Logging
    public static void info(String info) {
        System.out.println("[Craftable Creatures]: " + info);
    }
    public static void info(String info, Object... format) {
        info(String.format(info, format));
    }
    public static void err(String err) {
        System.out.println("[Craftable Creatures]: " + err);
    }
    public static void err(String err, Object... format) {
        info(String.format(err, format));
    }
    public static void debug(String debug) {
        if (debugMode) System.out.println("[Craftable Creatures debug]: " + debug);
    }

//    Getters
    public static String getVersion() {
        return modVersion;
    }
    public static String getModId() {
        return modId;
    }
    public static String getName() {
        return name;
    }
    public static String getRequiredApiVersion() {
        return matchingApiVersion;
    }
    public static int getMajorVersion() {
        String[] version = getVersion().split("-");
        String[] parts = version[0].split("\\.");
        return Integer.parseInt(parts[0]);
    }
    public static int getMinorVersion() {
        String[] version = getVersion().split("-");
        String[] parts = version[0].split("\\.");
        return Integer.parseInt(parts[1]);
    }
    public static int getPatchVersion() {
        String[] version = getVersion().split("-");
        String[] parts = version[0].split("\\.");
        return Integer.parseInt(parts[2]);
    }
    public static String getBuildNum() {
        return buildNumber;
    }
    public static int getBuildNumInt() {
        return Integer.parseInt(buildNumber);
    }
    public static String getModStatus() {
        return modStatus;
    }

    public static Configuration getConfig() {
        return config;
    }
}