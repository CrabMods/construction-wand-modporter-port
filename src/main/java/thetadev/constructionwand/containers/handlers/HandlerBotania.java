package thetadev.constructionwand.containers.handlers;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import thetadev.constructionwand.api.IContainerHandler;
import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.item.BlockProvider;

public class HandlerBotania implements IContainerHandler {

    @Override
    public boolean matches(Player player, ItemStack itemStack, ItemStack inventoryStack) {
        return inventoryStack != null && inventoryStack.getCapability(BotaniaCapabilities.BLOCK_PROVIDER) != null;
    }

    @Override
    public int countItems(Player player, ItemStack itemStack, ItemStack inventoryStack) {
        velrondevs.botania.api.item.BlockProvider provOptional = inventoryStack.getCapability(BotaniaCapabilities.BLOCK_PROVIDER);
        if (provOptional == null)
            return 0;
        velrondevs.botania.api.item.BlockProvider prov = provOptional;
        int provCount = prov.getBlockCount(player, inventoryStack, Block.byItem(itemStack.getItem()));
        if (provCount == -1)
            return Integer.MAX_VALUE;
        return provCount;
    }

    @Override
    public int useItems(Player player, ItemStack itemStack, ItemStack inventoryStack, int count) {
        velrondevs.botania.api.item.BlockProvider provOptional = inventoryStack.getCapability(BotaniaCapabilities.BLOCK_PROVIDER);
        if (provOptional == null)
            return 0;
        velrondevs.botania.api.item.BlockProvider prov = provOptional;
        if (prov.provideBlock(player, inventoryStack, Block.byItem(itemStack.getItem()), true))
            return 0;
        return count;
    }
}
