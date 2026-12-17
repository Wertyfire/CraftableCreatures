/**
 * File created on 19:43 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.common;

import cpw.mods.fml.common.IPlayerTracker;
import net.minecraft.server.MinecraftServer;
import net.minecraft.src.*;
import net.minecraftforge.event.ForgeSubscribe;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.init.CCAchievementList;
import ru.wertyfiregames.craftablecreatures.init.CCItems;
import ru.wertyfiregames.craftablecreatures.util.ChatUtils;
import ru.wertyfiregames.craftablecreatures.version.CCVersionChecker;

public class CCEventListener implements IPlayerTracker {
    @ForgeSubscribe
    public void onLivingDrop(LivingDropsEvent event) {
        if (event.entityLiving instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) event.entityLiving;

            event.drops.add(new EntityItem(player.worldObj, player.posX, player.posY, player.posZ,
                    new ItemStack(CCItems.soulElement, 1, 0)));
        }

        if (event.entityLiving instanceof EntityOcelot) {
            EntityOcelot ocelot = (EntityOcelot) event.entityLiving;

            event.drops.add(new EntityItem(ocelot.worldObj, ocelot.posX, ocelot.posY, ocelot.posZ,
                    new ItemStack(CCItems.ocelotTail)));
        }
    }

    @Override
    public void onPlayerLogin(EntityPlayer player) {
        player.triggerAchievement(CCAchievementList.thanksForDownload);

        if (CCConfig.checkForUpdates) {
            MinecraftServer server = MinecraftServer.getServer();
            if (server != null && !server.isSinglePlayer()) return;
            String homepage = CCVersionChecker.getHomepageUrl();
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.FAILED) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.failedToCheckUpdates"));
            }
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.UP_TO_DATE) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.latest"));
            }
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.OUTDATED) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.outdated"));
                ChatUtils.sendMessageWithLink(player, "craftableCreatures.chat.getUpdate", homepage, homepage, "");
                ChatUtils.sendUpdateChangelogMessage(player, CCVersionChecker.getChangelog());
            }
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.AHEAD) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.ahead"));
            }
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.BETA) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.beta"));
            }
            if (CCVersionChecker.getStatus() == CCVersionChecker.UpdateResult.BETA_OUTDATED) {
                player.addChatMessage(StringTranslate.getInstance().translateKey("craftableCreatures.chat.betaOutdated"));
                ChatUtils.sendMessageWithLink(player, "craftableCreatures.chat.getUpdate", homepage, homepage, "");
                ChatUtils.sendUpdateChangelogMessage(player, CCVersionChecker.getChangelog());
            }
        }
    }

    public void onPlayerLogout(EntityPlayer player) {}
    public void onPlayerChangedDimension(EntityPlayer player) {}
    public void onPlayerRespawn(EntityPlayer player) {}
}