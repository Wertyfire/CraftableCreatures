/**
 * File created on 18:31 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.item;

import net.minecraft.src.*;
import ru.wertyfiregames.craftablecreatures.config.CCConfig;
import ru.wertyfiregames.craftablecreatures.creativetab.CCCreativeTabs;
import ru.wertyfiregames.craftablecreatures.init.CCItems;
import ru.wertyfiregames.craftablecreatures.recipe.CombinerRecipes;

import java.util.List;

public class ItemSoulElement extends DefaultItem {
    public static final String[] unlocalizedName = new String[] {"", ".creeper", ".skeleton", ".spider", ".zombie", ".slime", ".ghast", ".zombiePigman", ".enderman", ".caveSpider", ".silverfish", ".blaze", ".magmaCube", ".pig", ".sheep", ".cow", ".chicken", ".squid", ".wolf", ".mooshroom", ".ocelot", ".villager"};
    public static final int[] textures = new int[23]; //why not 22???

    public ItemSoulElement() {
        super(CCConfig.soulElementID, "soul", CCCreativeTabs.tabCraftableCreatures);
        setHasSubtypes(true);
        setMaxDamage(0);
        for (int i = 0; i < textures.length; i++) textures[i] = 4 + i;
    }

    @Override
    public int getIconFromDamage(int i) { //welcome to hell
        int id = MathHelper.clamp_int(i, 0, unlocalizedName.length - 1);

        if (id == 0) return textures[id];
        else if (id < 7) return textures[id + 1];
        else if (id < 9) return textures[id + 2];
        else if (id == 9) return textures[id + 3];
        else if (id == 10) return textures[id + 4];
        else if (id == 11) return textures[id + 5];
        else if (id == 12) return textures[id + 6];
        else if (id == 13) return textures[id - 2];
        else if (id == 14) return textures[id - 1];
        else if (id == 15) return textures[id];
        else if (id == 16) return textures[id + 1];
        else if (id < 19) return textures[id + 2];
        else if (id == 19) return textures[id - 18];
        else return textures[id + 1]; //weird shit happened here
    }

    @Override
    public String getItemNameIS(ItemStack itemStack) {
        int meta = MathHelper.clamp_int(itemStack.getItemDamage(), 0, unlocalizedName.length - 1);
        return getItemName() + unlocalizedName[meta];
    }

    @Override
    public void getSubItems(int itemID, CreativeTabs creativeTab, List list) {
        for (int x = 0; x < unlocalizedName.length; x++) {
            list.add(new ItemStack(this, 1, x));
        }
    }

    /*
    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side, float xOffset, float yOffset, float zOffset) {
        if (world.getBlockTileEntity(x, y, z) instanceof TileEntityMobSpawner) {
            if (!world.isRemote) {
                TileEntityMobSpawner tile = (TileEntityMobSpawner) world.getBlockTileEntity(x, y, z);
                ItemStack spawnEggStack = CombinerRecipes.get().getCombiningResult(stack, new ItemStack(CCItems.spawnEggTemplate));
                if (spawnEggStack == null) return false;
                String mobID = EntityList.getStringFromID(spawnEggStack.getItemDamage());
                tile.setMobID(mobID == null ? "Pig" : mobID);
                tile.onInventoryChanged();
                world.markBlockNeedsUpdate(x, y, z);
                --stack.stackSize;
            }

            return true;
        }
        return super.onItemUse(stack, player, world, x, y, z, side, xOffset, yOffset, zOffset);
    }
    */
}