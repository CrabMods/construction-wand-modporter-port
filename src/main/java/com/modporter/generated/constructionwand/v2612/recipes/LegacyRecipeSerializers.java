// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.constructionwand.v2612.recipes;
public final class LegacyRecipeSerializers {
    private LegacyRecipeSerializers() {}
    public static <T extends net.minecraft.world.item.crafting.CraftingRecipe> net.minecraft.world.item.crafting.RecipeSerializer<T> simple(
            java.util.function.Function<net.minecraft.world.item.crafting.CraftingBookCategory, T> factory) {
        com.mojang.serialization.MapCodec<T> codec = com.mojang.serialization.codecs.RecordCodecBuilder.mapCodec(instance -> instance.group(
            net.minecraft.world.item.crafting.CraftingBookCategory.CODEC.fieldOf("category").orElse(net.minecraft.world.item.crafting.CraftingBookCategory.MISC)
                .forGetter(net.minecraft.world.item.crafting.CraftingRecipe::category)).apply(instance, factory));
        net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, T> stream = net.minecraft.network.codec.StreamCodec.composite(
            net.minecraft.world.item.crafting.CraftingBookCategory.STREAM_CODEC, net.minecraft.world.item.crafting.CraftingRecipe::category, factory);
        return new net.minecraft.world.item.crafting.RecipeSerializer<>(codec, stream);
    }
}
