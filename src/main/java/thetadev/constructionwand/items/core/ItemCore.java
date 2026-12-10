package thetadev.constructionwand.items.core;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import thetadev.constructionwand.ConstructionWand;
import thetadev.constructionwand.api.IWandCore;

import javax.annotation.Nonnull;
import java.util.List;

public abstract class ItemCore extends Item implements IWandCore
{
    public ItemCore(Properties properties) {
        super(properties);
    }

    public void appendHoverText(@Nonnull ItemStack itemstack, Item.TooltipContext worldIn, net.minecraft.world.item.component.TooltipDisplay modporterTooltipDisplay, @Nonnull java.util.function.Consumer<net.minecraft.network.chat.Component> lines, @Nonnull TooltipFlag extraInfo) {
        if (net.neoforged.fml.loading.FMLLoader.getCurrent().getDist() != net.neoforged.api.distmarker.Dist.CLIENT) {
            super.appendHoverText(itemstack, worldIn, modporterTooltipDisplay, lines, extraInfo);
            return;
        }
        ModporterClientOnly.modporterClientAppendHoverText(this, itemstack, worldIn, modporterTooltipDisplay, lines, extraInfo);
    }
    
    private static final class ModporterClientOnly {
    
    static void modporterClientAppendHoverText(ItemCore modporterSelf, @Nonnull ItemStack itemstack, Item.TooltipContext worldIn, net.minecraft.world.item.component.TooltipDisplay modporterTooltipDisplay, @Nonnull java.util.function.Consumer<net.minecraft.network.chat.Component> lines, @Nonnull TooltipFlag extraInfo) {
        lines.accept(
                Component.translatable(ConstructionWand.MODID + ".option.cores." + modporterSelf.getRegistryName().toString() + ".desc")
                        .withStyle(ChatFormatting.GRAY)
        );
        lines.accept(
                Component.translatable(ConstructionWand.MODID + ".tooltip.core_tip").withStyle(ChatFormatting.AQUA)
        );
    }
    }
}
