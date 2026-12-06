package thetadev.constructionwand.data;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import com.modporter.generated.constructionwand.v2612.datagen.LegacyItemModelProvider;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import thetadev.constructionwand.ConstructionWand;
import thetadev.constructionwand.items.ModItems;

import javax.annotation.Nonnull;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ItemModelGenerator extends LegacyItemModelProvider
{
    public ItemModelGenerator(PackOutput packOutput, ResourceManager existingFileHelper) {
        super(packOutput, ConstructionWand.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for(DeferredHolder<Item, ? extends Item> itemObject : ModItems.ITEMS.getEntries()) {
            Item item = itemObject.get();
            String name = BuiltInRegistries.ITEM.getKey(item).getPath();

            if(item instanceof ICustomItemModel)
                ((ICustomItemModel) item).generateCustomItemModel(this, name);
            else if(item instanceof BlockItem)
                withExistingParent(name, modLoc("block/" + name));
            else withExistingParent(name, "item/generated").texture("layer0", "item/" + name);
        }
    }

    @Nonnull
    @Override
    public String getName() {
        return ConstructionWand.MODNAME + " item models";
    }
}
