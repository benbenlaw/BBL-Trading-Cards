package com.benbenlaw.bbltcg.recipe;

import com.benbenlaw.bbltcg.item.component.CardContent;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public record PackOpeningRecipe(Ingredient cardPack, List<WeightedItemStack> cards, int amountOfCards) implements Recipe<RecipeInput> {

    public static final MapCodec<PackOpeningRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("card_pack").forGetter(PackOpeningRecipe::cardPack),
                    WeightedItemStack.CODEC.listOf().fieldOf("cards").forGetter(PackOpeningRecipe::cards),
                    Codec.INT.fieldOf("amount_of_cards").forGetter(PackOpeningRecipe::amountOfCards)
            ).apply(instance, PackOpeningRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PackOpeningRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, PackOpeningRecipe::cardPack,
            WeightedItemStack.STREAM_CODEC.apply(ByteBufCodecs.list()), PackOpeningRecipe::cards,
            ByteBufCodecs.INT, PackOpeningRecipe::amountOfCards,
            PackOpeningRecipe::new
    );

    public static final RecipeType<PackOpeningRecipe> TYPE = new RecipeType<>() {};

    public static final RecipeSerializer<PackOpeningRecipe> SERIALIZER =
            new RecipeSerializer<>(CODEC, STREAM_CODEC);

    public List<CardContent> roll(RandomSource random) {
        int totalWeight = cards.stream().mapToInt(WeightedItemStack::weight).sum();
        List<CardContent> results = new ArrayList<>();

        for (int i = 0; i < amountOfCards; i++) {
            int roll = random.nextInt(totalWeight);
            int cumulative = 0;
            for (WeightedItemStack entry : cards) {
                cumulative += entry.weight();
                if (roll < cumulative) {
                    results.add(new CardContent(entry.stack().create().copy(), entry.cardRarity()));
                    break;
                }
            }
        }
        return results;
    }

    @Override
    public boolean matches(@NotNull RecipeInput input, @NotNull Level level) {
        return cardPack.test(input.getItem(0));
    }

    @Override
    public @NonNull ItemStack assemble(RecipeInput recipeInput) {
        return ItemStack.EMPTY;
    }

    @Override
    public @NotNull RecipeSerializer<? extends Recipe<RecipeInput>> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public @NotNull RecipeType<? extends Recipe<RecipeInput>> getType() {
        return TYPE;
    }

    @Override
    public @NotNull PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public @NonNull String group() {
        return "";
    }
}
