/**
 * File created on 17:33 20.09.2026 by Wertyfire
 */

package ru.wertyfiregames.craftablecreatures.proxy;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.World;
import ru.wertyfiregames.craftablecreatures.CraftableCreatures;
import ru.wertyfiregames.craftablecreatures.inventory.container.ContainerCombiner;
import ru.wertyfiregames.craftablecreatures.inventory.container.ContainerSoulExtractor;
import ru.wertyfiregames.craftablecreatures.inventory.gui.GuiCombiner;
import ru.wertyfiregames.craftablecreatures.inventory.gui.GuiScreenGuideBook;
import ru.wertyfiregames.craftablecreatures.inventory.gui.GuiSoulExtractor;
import ru.wertyfiregames.craftablecreatures.tileentity.TileEntityCombiner;
import ru.wertyfiregames.craftablecreatures.tileentity.TileEntitySoulExtractor;

public class CommonProxy implements IGuiHandler {
    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == CraftableCreatures.GUI_SOUL_EXTRACTOR)
            return new GuiSoulExtractor(player.inventory, (TileEntitySoulExtractor) world.getBlockTileEntity(x, y, z));
        else if (ID == CraftableCreatures.GUI_COMBINER)
            return new GuiCombiner(player.inventory, (TileEntityCombiner) world.getBlockTileEntity(x, y, z));
        else if (ID == CraftableCreatures.GUI_GUIDE_BOOK)
            return new GuiScreenGuideBook(player);
        return null;
    }

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == CraftableCreatures.GUI_SOUL_EXTRACTOR)
            return new ContainerSoulExtractor(player.inventory, (TileEntitySoulExtractor) world.getBlockTileEntity(x, y, z));
        else if (ID == CraftableCreatures.GUI_COMBINER)
            return new ContainerCombiner(player.inventory, (TileEntityCombiner) world.getBlockTileEntity(x, y, z));
        return null;
    }

    public void loadTextures() {}
    public void loadTranslations() {}
    public void registerParticles() {}
}