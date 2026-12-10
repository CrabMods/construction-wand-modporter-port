package thetadev.constructionwand.items;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;
import thetadev.constructionwand.ConstructionWand;
import thetadev.constructionwand.basics.option.WandOptions;
import thetadev.constructionwand.crafting.RecipeWandUpgrade;
import thetadev.constructionwand.items.core.ItemCoreAngel;
import thetadev.constructionwand.items.core.ItemCoreDestruction;
import thetadev.constructionwand.items.wand.ItemWand;
import thetadev.constructionwand.items.wand.ItemWandBasic;
import thetadev.constructionwand.items.wand.ItemWandInfinity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.resources.Identifier;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, ConstructionWand.MODID);

    // Wands
    public static final DeferredHolder<Item, Item> WAND_STONE = ITEMS.register("stone_wand",  modporterRegistrationId -> new ItemWandBasic(propWand().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId)).useItemDescriptionPrefix(), ToolMaterial.STONE));
    public static final DeferredHolder<Item, Item> WAND_IRON = ITEMS.register("iron_wand",  modporterRegistrationId1 -> new ItemWandBasic(propWand().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId1)).useItemDescriptionPrefix(), ToolMaterial.IRON));
    public static final DeferredHolder<Item, Item> WAND_DIAMOND = ITEMS.register("diamond_wand",  modporterRegistrationId2 -> new ItemWandBasic(propWand().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId2)).useItemDescriptionPrefix(), ToolMaterial.DIAMOND));
    public static final DeferredHolder<Item, Item> WAND_INFINITY = ITEMS.register("infinity_wand",  modporterRegistrationId3 -> new ItemWandInfinity(propWand().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId3)).useItemDescriptionPrefix()));

    // Cores
    public static final DeferredHolder<Item, Item> CORE_ANGEL = ITEMS.register("core_angel",  modporterRegistrationId4 -> new ItemCoreAngel(propUpgrade().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId4)).useItemDescriptionPrefix()));
    public static final DeferredHolder<Item, Item> CORE_DESTRUCTION = ITEMS.register("core_destruction",  modporterRegistrationId5 -> new ItemCoreDestruction(propUpgrade().setId(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, modporterRegistrationId5)).useItemDescriptionPrefix()));

    // Collections
    public static final DeferredHolder<Item, Item>[] WANDS = new DeferredHolder[] {WAND_STONE, WAND_IRON, WAND_DIAMOND, WAND_INFINITY};
    public static final DeferredHolder<Item, Item>[] CORES = new DeferredHolder[] {CORE_ANGEL, CORE_DESTRUCTION};

    public static Item.Properties propWand() {
        return new Item.Properties();
    }

    private static Item.Properties propUpgrade() {
        return new Item.Properties().stacksTo(1);
    }

    public static void registerRecipeSerializers(RegisterEvent event) {
        event.register(Registries.RECIPE_SERIALIZER, registry -> {
            registry.register(Identifier.fromNamespaceAndPath("constructionwand", "wand_upgrade"), RecipeWandUpgrade.SERIALIZER);
        });
    }

    public static void registerModelProperties() {
        if (net.neoforged.fml.loading.FMLLoader.getCurrent().getDist() != net.neoforged.api.distmarker.Dist.CLIENT) {
            throw new java.lang.NoSuchMethodError("Client-only method: thetadev.constructionwand.items.ModItems.registerModelProperties()");
        }
        ModporterClientOnly.modporterClientRegisterModelProperties();
    }

    public static void registerItemColors(net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {
        if (net.neoforged.fml.loading.FMLLoader.getCurrent().getDist() != net.neoforged.api.distmarker.Dist.CLIENT) {
            throw new java.lang.NoSuchMethodError("Client-only method: thetadev.constructionwand.items.ModItems.registerItemColors(net.neoforged.neoforge.client.event.RegisterColorHandlersEvent.Item)");
        }
        ModporterClientOnly.modporterClientRegisterItemColors(event);
    }

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for(DeferredHolder<Item, Item> itemSupplier : WANDS) {
                event.accept(itemSupplier.get());
            }
        } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            for(DeferredHolder<Item, Item> itemSupplier : CORES) {
                event.accept(itemSupplier.get());
            }
        }
    }
    
    private static final class ModporterClientOnly {
    
    static void modporterClientRegisterModelProperties() {
        for(DeferredHolder<Item, Item> itemSupplier : WANDS) {
            Item item = itemSupplier.get();
            com.modporter.generated.constructionwand.v2612.client.LegacyItemVisuals.registerProperty(
                    item, ConstructionWand.loc("using_core"),
                    (stack, world, entity, n) -> entity == null || !(stack.getItem() instanceof ItemWand) ? 0 :
                            new WandOptions(stack).cores.get().getColor() > -1 ? 1 : 0
            );
        }
    }
    
    static void modporterClientRegisterItemColors(net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {
        for(DeferredHolder<Item, Item> itemSupplier : WANDS) {
            Item item = itemSupplier.get();
            com.modporter.generated.constructionwand.v2612.client.LegacyItemVisuals.registerColor((stack, layer) -> (layer == 1 && stack.getItem() instanceof ItemWand) ?
                    new WandOptions(stack).cores.get().getColor() : -1, item);
        }
    }
    }
}
