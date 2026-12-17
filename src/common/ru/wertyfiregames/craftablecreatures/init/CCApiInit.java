/**
 * File created on 21:05 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import cpw.mods.fml.common.versioning.DefaultArtifactVersion;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.api.CraftableCreaturesRegistry;
import ru.wertyfiregames.craftablecreatures.api.ICraftableCreaturesAddon;
import ru.wertyfiregames.craftablecreatures.compat.CCRegistrarImpl;

import java.util.HashSet;
import java.util.Set;

public class CCApiInit {
    public static void register() {
        if (new DefaultArtifactVersion(CraftableCreaturesRegistry.apiVersion()).compareTo(new DefaultArtifactVersion(CraftableCreatures.getRequiredApiVersion())) != 0)
            CraftableCreatures.err("Craftable Creatures: required version of API not present. Probably some addon included API with its code!");
        CraftableCreaturesRegistry.setRegistrar(CraftableCreatures.INSTANCE, new CCRegistrarImpl());
        CraftableCreaturesRegistry.registerItemAsSoul(CCItems.soulElement);
    }

    public static void handleAddons() {
        Set<ICraftableCreaturesAddon> addons = CraftableCreaturesRegistry.getAddons();
        if (addons.isEmpty()) {
            CraftableCreatures.info("No addons found");
            return;
        }

        CraftableCreatures.info("Found %s addon(-s)", addons.size());

        Set<String> byName = new HashSet<>(addons.size());
        for (ICraftableCreaturesAddon addon : addons)
            byName.add(addon.getName().toLowerCase());
        int erred = 0;

        for (ICraftableCreaturesAddon addon : addons) {
            StringBuilder missingDependenciesBuilder = new StringBuilder();
            for (String dependency : addon.getDependencies())
                if (!byName.contains(dependency.toLowerCase())) missingDependenciesBuilder.append("'").append(dependency).append("', ");
            String missingDependencies = missingDependenciesBuilder.toString();
            if (!missingDependencies.isEmpty()) {
                CraftableCreatures.info("Addon '%s', version %s missing following dependencies: %s, skipping...", addon.getName(), addon.getVersion(), missingDependencies.substring(0, missingDependencies.lastIndexOf(",")));
                erred++;
                continue;
            }
            try {
                boolean success = addon.loadCompatibility();
                if (success) CraftableCreatures.info("Successfully loaded addon '%s', version %s", addon.getName(), addon.getVersion());
                else {
                    CraftableCreatures.info("Addon '%s', version %s was not loaded", addon.getName(), addon.getVersion());
                    erred++;
                }
            } catch (Exception e) {
                CraftableCreatures.err("Failed to load addon '%s', version %s. Message: %s", addon.getName(), addon.getVersion(), e.getMessage());
                erred++;
            }
        }

        CraftableCreatures.info("Successfully loaded %s/%s addons", addons.size() - erred, addons.size());
    }
}