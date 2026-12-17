/**
 * File created on 20:46 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.init;

import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.particle.EntitySoulFX;
import ru.wertyfiregames.craftablecreatures.util.ParticleUtils;

public class CCParticles {
    public static final String soul = CraftableCreatures.getModId() + ":soul";

    public static void register() {
        ParticleUtils.register(EntitySoulFX.class, soul);
    }
}