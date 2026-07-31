package com.benbenlaw.bbltcg.data.custom;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.recipe.PackOpeningRecipe;
import com.benbenlaw.bbltcg.recipe.WeightedItemStack;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.criterion.RecipeUnlockedTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


public class PackOpeningBuilder implements RecipeBuilder {

    protected String group;
    protected Ingredient cardPack;
    protected List<WeightedItemStack> cards;
    protected int amountOfCards;
    protected final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public PackOpeningBuilder(Ingredient cardPack, List<WeightedItemStack> cards, int amountOfCards) {
        this.cardPack = cardPack;
        this.cards = cards;
        this.amountOfCards = amountOfCards;
    }

    public static PackOpeningBuilder packOpeningRecipe(Ingredient cardPack, List<WeightedItemStack> cards, int amountOfCards) {
        return new PackOpeningBuilder(cardPack, cards, amountOfCards);
    }

    @Override
    public @NotNull RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public @NotNull RecipeBuilder group(@Nullable String groupName) {
        this.group = groupName;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return ResourceKey.create(
                Registries.RECIPE,
                BBLTCG.identifier("packs/" + Objects.requireNonNull(cardPack.getValues().get(0).getKey()).identifier().getPath())
        );
    }

    @Override
    public void save(@NotNull RecipeOutput recipeOutput, @NotNull String id) {
        save(recipeOutput, ResourceKey.create(Registries.RECIPE, BBLTCG.identifier("packs/" + id)));
    }

    @Override
    public void save(RecipeOutput recipeOutput, @NotNull ResourceKey<Recipe<?>> resourceKey) {
        Advancement.Builder builder = Advancement.Builder.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(resourceKey))
                .rewards(AdvancementRewards.Builder.recipe(resourceKey))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(builder::addCriterion);
        PackOpeningRecipe packOpeningRecipe = new PackOpeningRecipe(cardPack, cards, amountOfCards);
        recipeOutput.accept(resourceKey, packOpeningRecipe, builder.build(resourceKey.identifier().withPrefix("recipes/packs/")));

    }

}
