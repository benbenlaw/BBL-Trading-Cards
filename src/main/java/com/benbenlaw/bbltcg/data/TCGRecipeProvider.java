package com.benbenlaw.bbltcg.data;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.data.custom.PackOpeningBuilder;
import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.recipe.PackOpeningRecipe;
import com.benbenlaw.bbltcg.recipe.WeightedItemStack;
import com.benbenlaw.bbltcg.util.CardRarity;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class TCGRecipeProvider extends RecipeProvider {

    public TCGRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
        super(provider, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> provider) {
            super(packOutput, provider);
        }

        @Override
        protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider provider, @NotNull RecipeOutput recipeOutput) {
            return new TCGRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NotNull String getName() {
            return BBLTCG.MOD_ID + " Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        PackOpeningBuilder.packOpeningRecipe(
                Ingredient.of(TCGItems.BASIC_CARD_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.STONE),
                        card(CardRarity.COMMON, 100, Items.COBBLESTONE),
                        card(CardRarity.COMMON, 100, Items.DIRT),
                        card(CardRarity.COMMON, 100, Items.GRAVEL),
                        card(CardRarity.COMMON, 100, Items.SAND)
                ),
                5
        ).save(output);
    }

    private WeightedItemStack card(CardRarity rarity, int weight, ItemLike item) {
        return new WeightedItemStack(new ItemStackTemplate(item.asItem()), weight, rarity);
    }
}

