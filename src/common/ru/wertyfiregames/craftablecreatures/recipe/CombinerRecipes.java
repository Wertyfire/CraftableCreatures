/**
 * File created on 21:27 21.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.recipe;

import net.minecraft.src.*;
import ru.wertyfiregames.craftablecreatures.init.CCItems;

import java.util.HashMap;
import java.util.Map;

public class CombinerRecipes {
    private static final CombinerRecipes combiningBase = new CombinerRecipes();
    private final Map<Pair<ItemStack, ItemStack>, ItemStack> combiningRecipes = new HashMap<>();
    private final Map<ItemStack, Float> experienceList = new HashMap<>();

    public static CombinerRecipes get() {
        return combiningBase;
    }

    public CombinerRecipes() {
        addRecipe(soul(1), CCItems.spawnEggTemplate, spawnEgg(new EntityCreeper(null)), 1f);
        addRecipe(soul(2), CCItems.spawnEggTemplate, spawnEgg(new EntitySkeleton(null)), 1f);
        addRecipe(soul(3), CCItems.spawnEggTemplate, spawnEgg(new EntitySpider(null)), 1f);
        addRecipe(soul(4), CCItems.spawnEggTemplate, spawnEgg(new EntityZombie(null)), 1f);
        addRecipe(soul(5), CCItems.spawnEggTemplate, spawnEgg(new EntitySlime(null)), 1f);
        addRecipe(soul(6), CCItems.spawnEggTemplate, spawnEgg(new EntityGhast(null)), 1f);
        addRecipe(soul(7), CCItems.spawnEggTemplate, spawnEgg(new EntityPigZombie(null)), 1f);
        addRecipe(soul(8), CCItems.spawnEggTemplate, spawnEgg(new EntityEnderman(null)), 1f);
        addRecipe(soul(9), CCItems.spawnEggTemplate, spawnEgg(new EntityCaveSpider(null)), 1f);
        addRecipe(soul(10), CCItems.spawnEggTemplate, spawnEgg(new EntitySilverfish(null)), 1f);
        addRecipe(soul(11), CCItems.spawnEggTemplate, spawnEgg(new EntityBlaze(null)), 1f);
        addRecipe(soul(12), CCItems.spawnEggTemplate, spawnEgg(new EntityMagmaCube(null)), 1f);
        addRecipe(soul(13), CCItems.spawnEggTemplate, spawnEgg(new EntityPig(null)), 0.5f);
        addRecipe(soul(14), CCItems.spawnEggTemplate, spawnEgg(new EntitySheep(null)), 0.5f);
        addRecipe(soul(15), CCItems.spawnEggTemplate, spawnEgg(new EntityCow(null)), 0.5f);
        addRecipe(soul(16), CCItems.spawnEggTemplate, spawnEgg(new EntityChicken(null)), 0.5f);
        addRecipe(soul(17), CCItems.spawnEggTemplate, spawnEgg(new EntitySquid(null)), 0.5f);
        addRecipe(soul(18), CCItems.spawnEggTemplate, spawnEgg(new EntityWolf(null)), 0.75f);
        addRecipe(soul(19), CCItems.spawnEggTemplate, spawnEgg(new EntityMooshroom(null)), 0.75f);
        addRecipe(soul(20), CCItems.spawnEggTemplate, spawnEgg(new EntityOcelot(null)), 0.5f);
        addRecipe(soul(21), CCItems.spawnEggTemplate, spawnEgg(new EntityVillager(null)), 0.5f);
    }

    public void addRecipe(Item firstInput, Item secondInput, ItemStack output, float xp) {
        addRecipe(new ItemStack(firstInput), new ItemStack(secondInput), output, xp);
    }
    public void addRecipe(ItemStack firstInput, Item secondInput, ItemStack output, float xp) {
        addRecipe(firstInput, new ItemStack(secondInput), output, xp);
    }
    public void addRecipe(Item firstInput, ItemStack secondInput, ItemStack output, float xp) {
        addRecipe(new ItemStack(firstInput), secondInput, output, xp);
    }
    public void addRecipe(ItemStack firstInput, ItemStack secondInput, ItemStack output, float xp) {
        Pair<ItemStack, ItemStack> ingredients = new Pair<>(firstInput.copy(), secondInput.copy());
        combiningRecipes.put(ingredients, output);
        experienceList.put(output.copy(), xp);
    }

    private boolean areStacksEqual(ItemStack stack1, ItemStack stack2) {
        return stack1.getItem() == stack2.getItem() && (stack1.getItemDamage() == -1
                || stack2.getItemDamage() == stack1.getItemDamage());
    }

    private ItemStack soul(int id) {
        return new ItemStack(CCItems.soulElement, 1, id);
    }
    private ItemStack spawnEgg(Entity entity) {
        return new ItemStack(Item.monsterPlacer, 1, EntityList.getEntityID(entity));
    }

    public boolean isIngredient(ItemStack item, int ingredientNumber) {
        if (ingredientNumber == 1 || ingredientNumber == 2) {
            for (Pair<ItemStack, ItemStack> ingredientPair : combiningRecipes.keySet()) {
                if (ingredientNumber == 1)
                    if (areStacksEqual(item, ingredientPair.getKey())) return true;
                if (ingredientNumber == 2)
                    if (areStacksEqual(item, ingredientPair.getValue())) return true;
            }
        }
        return false;
    }

    public ItemStack getCombiningResult(ItemStack firstIngredient, ItemStack secondIngredient) {
        for (Map.Entry<Pair<ItemStack, ItemStack>, ItemStack> entry : combiningRecipes.entrySet()) {
            ItemStack output = entry.getValue();

            ItemStack first = entry.getKey().getKey();
            ItemStack second = entry.getKey().getValue();

            if (areStacksEqual(firstIngredient.copy(), first) && areStacksEqual(secondIngredient.copy(), second)) return output;
        }
        return null;
    }
    public float getCombiningExperience(ItemStack result) {
        for (Map.Entry<ItemStack, Float> entry : experienceList.entrySet()) {
            if (areStacksEqual(entry.getKey(), result)) return entry.getValue();
        }
        return 0f;
    }

    private static final class Pair<L, R> {
        private final L key;
        private final R value;

        public Pair(L key, R value) {
            this.key = key;
            this.value = value;
        }

        public L getKey() {
            return key;
        }

        public R getValue() {
            return value;
        }
    }
}