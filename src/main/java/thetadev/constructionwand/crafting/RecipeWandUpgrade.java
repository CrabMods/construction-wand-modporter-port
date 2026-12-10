package thetadev.constructionwand.crafting;

import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import thetadev.constructionwand.api.IWandUpgrade;
import thetadev.constructionwand.basics.ConfigServer;
import thetadev.constructionwand.basics.option.WandOptions;
import thetadev.constructionwand.items.wand.ItemWand;

import javax.annotation.Nonnull;
import net.minecraft.world.item.crafting.CraftingInput;


public class RecipeWandUpgrade extends CustomRecipe
{
    public static final RecipeSerializer<RecipeWandUpgrade> SERIALIZER = com.modporter.generated.constructionwand.v2612.recipes.LegacyRecipeSerializers.simple(RecipeWandUpgrade::new);

    public RecipeWandUpgrade(CraftingBookCategory category) {
        super();
        this.modporterRecipeCategory = category;
    }

    @Override
    public boolean matches(@Nonnull CraftingInput inv, @Nonnull Level worldIn) {
        ItemStack wand = null;
        IWandUpgrade upgrade = null;

        for(int i = 0; i < inv.size(); i++) {
            ItemStack stack = inv.getItem(i);
            if(!stack.isEmpty()) {
                if(wand == null && stack.getItem() instanceof ItemWand) wand = stack;
                else if(upgrade == null && stack.getItem() instanceof IWandUpgrade)
                    upgrade = (IWandUpgrade) stack.getItem();
                else return false;
            }
        }

        if(wand == null || upgrade == null) return false;
        return !new WandOptions(wand).hasUpgrade(upgrade) && ConfigServer.getWandProperties(wand.getItem()).isUpgradeable();
    }

    @Nonnull
    public ItemStack assemble(@Nonnull CraftingInput inv, @Nonnull HolderLookup.Provider registryAccess) {
        return assemble(inv);
    }

    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Nonnull
    @Override
    public net.minecraft.world.item.crafting.RecipeSerializer<? extends net.minecraft.world.item.crafting.CustomRecipe> getSerializer() {
        return SERIALIZER;
    }
    
    private final net.minecraft.world.item.crafting.CraftingBookCategory modporterRecipeCategory;
    
    @Override
public net.minecraft.world.item.crafting.CraftingBookCategory category() {
    return this.modporterRecipeCategory;
}
    
    @Nonnull
@Override
public ItemStack assemble(@Nonnull CraftingInput inv) {
    ItemStack wand = null;
    IWandUpgrade upgrade = null;
    for (int i = 0; i < inv.size(); i++) {
        ItemStack stack = inv.getItem(i);
        if (!stack.isEmpty()) {
            if (stack.getItem() instanceof ItemWand)
                wand = stack;
            else if (stack.getItem() instanceof IWandUpgrade)
                upgrade = (IWandUpgrade) stack.getItem();
        }
    }
    if (wand == null || upgrade == null)
        return ItemStack.EMPTY;
    ItemStack newWand = wand.copy();
    new WandOptions(newWand).addUpgrade(upgrade);
    return newWand;
}
}
