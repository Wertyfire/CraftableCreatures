/**
 * File created on 18:10 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.version;

import argo.jdom.JdomParser;
import argo.jdom.JsonNode;
import argo.jdom.JsonNodeFactories;
import argo.jdom.JsonRootNode;
import com.google.common.io.ByteStreams;
import cpw.mods.fml.common.versioning.ArtifactVersion;
import cpw.mods.fml.common.versioning.DefaultArtifactVersion;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static ru.wertyfiregames.craftablecreatures.CraftableCreatures.METADATA;

public class CCVersionChecker {
    private static final String mcVersion = "1.3.2";

    private static UpdateResult updateResult = UpdateResult.PENDING;
    private static String target = null;
    private static String changelog = null;
    private static String homepage = null;
    private static String downloadLink = null;

    public static String getTarget() {
        return target;
    }
    public static String getChangelog() {
        return changelog;
    }
    public static String getHomepageUrl() {
        return homepage;
    }
    public static String getDownloadLink() {
        return downloadLink;
    }
    public static UpdateResult getStatus() {
        return updateResult;
    }

    public enum UpdateResult {
        PENDING,
        FAILED,
        UP_TO_DATE,
        OUTDATED,
        AHEAD,
        BETA,
        BETA_OUTDATED
    }

    public static void check(final /*REMOVE!*/String currentVersion) {
        if (CCConfig.checkForUpdates) new Thread("CC Version Check") {
            @SuppressWarnings("unchecked")
            @Override
            public void run() {
                try {
                    info("Checking Craftable Creatures version...");
                    info("Current version: %s", currentVersion);

                    URL url = new URL(METADATA.updateUrl);
                    InputStream con = url.openStream();
                    String data = new String(ByteStreams.toByteArray(con), StandardCharsets.UTF_8);
                    con.close();

                    JsonRootNode json = new JdomParser().parse(data);
                    homepage = json.getStringValue("homepage");
                    JsonNode promos = json.getNode("promos");
                    JsonNode changes = json.getNode(mcVersion);

                    String rec = promos.getStringValue(mcVersion + "-recommended");
                    String lat = promos.getStringValue(mcVersion + "-latest");
                    ArtifactVersion current = new DefaultArtifactVersion(currentVersion);

                    if (rec != null) {
                        ArtifactVersion recommended = new DefaultArtifactVersion(rec);
                        int diff = recommended.compareTo(current);

                        if (diff == 0) {
                            updateResult = UpdateResult.UP_TO_DATE;
                            info("Version up to date");
                        }
                        else if (diff < 0) {
                            updateResult = UpdateResult.AHEAD;
                            if (lat != null) {
                                if (current.compareTo(new DefaultArtifactVersion(lat)) < 0) {
                                    updateResult = UpdateResult.OUTDATED;
                                    downloadLink = homepage + "/versions/" + lat;
                                    target = lat;
                                    changelog = changes.getStringValue(lat);
                                    info("Found new version: %s", lat);
                                }
                            }
                        } else {
                            updateResult = UpdateResult.OUTDATED;
                            downloadLink = homepage + "/versions/" + rec;
                            target = rec;
                            changelog = changes.getStringValue(rec);
                            info("Found new version: %s", rec);
                        }
                    } else if (lat != null) {
                        if (current.compareTo(new DefaultArtifactVersion(lat)) < 0) {
                            updateResult = UpdateResult.BETA_OUTDATED;
                            downloadLink = homepage + "/versions/" + lat;
                            target = lat;
                            changelog = changes.getStringValue(lat);
                            info("Found new version: %s", lat);
                        } else
                            updateResult = UpdateResult.BETA;
                    } else
                        updateResult = UpdateResult.BETA;
                } catch (Exception e) {
                    CraftableCreatures.err("Failed to check for updates: %s", e.getMessage());
                    updateResult = UpdateResult.FAILED;
                }
            }
        }.start();
    }

    private static void info(String info, Object... format) {
        System.out.println("[CC Version Check]: " + String.format(info, format));
    }
}