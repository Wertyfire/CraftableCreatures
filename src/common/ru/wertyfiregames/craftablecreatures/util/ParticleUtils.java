/**
 * File created on 20:44 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.util;

import net.minecraft.client.Minecraft;
import net.minecraft.src.EntityFX;
import net.minecraft.src.World;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class ParticleUtils {
    private ParticleUtils() {}

    private static final Map<String, Class<? extends EntityFX>> effects = new HashMap<>();

    public static void register(Class<? extends EntityFX> particle, String name) {
        effects.put(name, particle);
    }

    public static void spawnParticle(String name, double x, double y, double z, double motionX, double motionY, double motionZ) {
        Class<? extends EntityFX> clazz = effects.get(name);
        EntityFX particle = null;
        try {
            Constructor<? extends EntityFX> constructor = clazz.getDeclaredConstructor(World.class, double.class, double.class, double.class, double.class, double.class, double.class);
            particle = constructor.newInstance(Minecraft.getMinecraft().theWorld, x, y, z, motionX, motionY, motionZ);
        } catch (Exception e) {
            CraftableCreatures.err("Could not create particle: %s", e.getMessage());
        }

        if (particle != null) Minecraft.getMinecraft().effectRenderer.addEffect(particle);
    }
}