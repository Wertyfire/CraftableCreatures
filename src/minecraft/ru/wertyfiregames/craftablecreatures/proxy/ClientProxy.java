/**
 * File created on 17:45 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.proxy;

import cpw.mods.fml.common.registry.LanguageRegistry;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.init.CCParticles;
import ru.wertyfiregames.craftablecreatures.init.CCTextures;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class ClientProxy extends CommonProxy {
    public void loadTextures() {
        CCTextures.load();
        CraftableCreatures.debug("Textures preloaded");
    }

    public void loadTranslations() {
        loadLocalization("/craftablecreatures/lang/en_US.lang", "en_US");
        loadLocalization("/craftablecreatures/lang/ru_RU.lang", "ru_RU");
        CraftableCreatures.debug("Translations loaded");
    }

    public void registerParticles() {
        CCParticles.register();
        CraftableCreatures.debug("Particles loaded");
    }

    /*
    * Thanks cwp for not loading translations in UTF-8
    * */
    private void loadLocalization(String localizationFile, String lang) {
        InputStream langStream = null;
        InputStreamReader langReader = null;
        try {
            langStream = getClass().getResourceAsStream(localizationFile);
            langReader = new InputStreamReader(langStream, StandardCharsets.UTF_8);
            Properties langPack = new Properties();
            langPack.load(langReader);
            LanguageRegistry.instance().addStringLocalization(langPack, lang);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (langStream != null) langStream.close();
                if (langReader != null) langReader.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}