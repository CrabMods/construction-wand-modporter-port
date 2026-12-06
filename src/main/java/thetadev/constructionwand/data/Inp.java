package thetadev.constructionwand.data;

import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

public class Inp
{
    public final String name;
    public final Ingredient ingredient;
    public final net.minecraft.advancements.criterion.ItemPredicate predicate;

    public Inp(String name, Ingredient ingredient, net.minecraft.advancements.criterion.ItemPredicate predicate) {
        this.name = name;
        this.ingredient = ingredient;
        this.predicate = predicate;
    }

    public static Inp fromItem(net.minecraft.core.HolderGetter<net.minecraft.world.item.Item> modporterItems, ItemLike in) {
        return new Inp(BuiltInRegistries.ITEM.getKey(in.asItem()).getPath(), Ingredient.of(in), ItemPredicate.Builder.item().of(modporterItems, in).build());
    }

    public static Inp fromTag(net.minecraft.core.HolderGetter<net.minecraft.world.item.Item> modporterItems, TagKey<Item> in) {
        return new Inp(in.location().getPath(), Ingredient.of(modporterItems.getOrThrow(in)), ItemPredicate.Builder.item().of(modporterItems, in).build());
    }
}