/**
 * File created on 21:53 22.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.util;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.StatCollector;
import net.minecraft.src.StringTranslate;

public class ChatUtils {
    private ChatUtils() {}

    public static void sendMessageWithLink(EntityPlayer player, String beforeLinkKey, String url, String urlKey, String afterLinkKey) {
        String beforeLinkText = StatCollector.translateToLocal(beforeLinkKey) + " ";
        String urlText = urlKey.startsWith("http") ? url : StatCollector.translateToLocal(urlKey);
        String afterLinkText = StatCollector.translateToLocal(afterLinkKey);

        beforeLinkText += urlText;
        beforeLinkText += afterLinkText;

        player.addChatMessage(beforeLinkText);
    }

    public static void sendUpdateChangelogMessage(EntityPlayer player, String s) {
//        Order: 0-en_US;1-ru_RU
        String[] message = s.split("<lang>");
        String currentLanguage = StringTranslate.getInstance().getCurrentLanguage();

        if (currentLanguage.equals("ru_RU")) {
            for (String change : message[1].split("<n>")) {
                change = change.replace("<t>", "    ");
                player.addChatMessage(change);
            }
        }
        else {
            for (String change : message[0].split("<n>")) {
                change = change.replace("<t>", "    ");
                player.addChatMessage(change);
            }
        }
    }
}