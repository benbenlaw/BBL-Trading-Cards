package com.benbenlaw.bbltcg.data;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.data.custom.PackOpeningBuilder;
import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.recipe.WeightedItemStack;
import com.benbenlaw.bbltcg.util.CardRarity;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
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

        //Basic
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.BASIC_CARD_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.STONE),
                        card(CardRarity.COMMON, 100, Items.COBBLESTONE),
                        card(CardRarity.COMMON, 100, Items.DIRT),
                        card(CardRarity.COMMON, 75, Items.GRAVEL),
                        card(CardRarity.COMMON, 100, Items.SAND),
                        card(CardRarity.COMMON, 50, Items.CLAY),
                        card(CardRarity.COMMON, 25, Items.ACACIA_LOG),
                        card(CardRarity.COMMON, 25, Items.BIRCH_LOG),
                        card(CardRarity.COMMON, 25, Items.CHERRY_LOG),
                        card(CardRarity.COMMON, 25, Items.OAK_LOG),
                        card(CardRarity.COMMON, 25, Items.JUNGLE_LOG),
                        card(CardRarity.COMMON, 25, Items.DARK_OAK_LOG),
                        card(CardRarity.COMMON, 25, Items.MANGROVE_LOG),
                        card(CardRarity.COMMON, 25, Items.PALE_OAK_LOG),
                        card(CardRarity.COMMON, 25, Items.SPRUCE_LOG)
                ),
                5
        ).save(output);

        //Ocean Expansion
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.OCEAN_EXPANSION_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.SAND),
                        card(CardRarity.COMMON, 100, Items.GRAVEL),
                        card(CardRarity.COMMON, 100, Items.DIRT),
                        card(CardRarity.COMMON, 80, Items.SALMON),
                        card(CardRarity.COMMON, 80, Items.COD),
                        card(CardRarity.COMMON, 80, Items.INK_SAC),

                        card(CardRarity.UNCOMMON, 50, Items.KELP),
                        card(CardRarity.UNCOMMON, 50, Items.SEAGRASS),

                        card(CardRarity.RARE, 25, Items.PUFFERFISH),
                        card(CardRarity.RARE, 25, Items.SEA_PICKLE),
                        card(CardRarity.RARE, 20, Items.TROPICAL_FISH),

                        card(CardRarity.EPIC, 10, Items.PRISMARINE_SHARD),
                        card(CardRarity.EPIC, 10, Items.PRISMARINE_CRYSTALS),

                        card(CardRarity.LEGENDARY, 1, Items.TRIDENT)
                ),
                5
        ).save(output);

        //Nether Expansion
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.NETHER_EXPANSION_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.NETHERRACK),
                        card(CardRarity.COMMON, 90, Items.SOUL_SAND),
                        card(CardRarity.COMMON, 80, Items.SOUL_SOIL),
                        card(CardRarity.COMMON, 80, Items.NETHER_BRICK),

                        card(CardRarity.UNCOMMON, 50, Items.CRIMSON_FUNGUS),
                        card(CardRarity.UNCOMMON, 50, Items.WARPED_FUNGUS),

                        card(CardRarity.RARE, 25, Items.GLOWSTONE),
                        card(CardRarity.RARE, 25, Items.GLOWSTONE_DUST),

                        card(CardRarity.EPIC, 10, Items.QUARTZ),
                        card(CardRarity.EPIC, 10, Items.GOLD_NUGGET),
                        card(CardRarity.EPIC, 10, Items.BLAZE_ROD),

                        card(CardRarity.EPIC, 1, Items.ANCIENT_DEBRIS),
                        card(CardRarity.EPIC, 1, Items.WITHER_SKELETON_SKULL)
                ),
                5
        ).save(output);

        //End Expansion
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.END_EXPANSION_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.END_STONE),

                        card(CardRarity.UNCOMMON, 50, Items.CHORUS_PLANT),
                        card(CardRarity.UNCOMMON, 50, Items.PURPUR_BLOCK),

                        card(CardRarity.RARE, 25, Items.CHORUS_FRUIT),

                        card(CardRarity.EPIC, 10, Items.ELYTRA),

                        card(CardRarity.LEGENDARY, 1, Items.DRAGON_EGG),
                        card(CardRarity.LEGENDARY, 1, Items.DRAGON_HEAD)
                ),
                5
        ).save(output);

        //Ores Expansion
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.ORES_EXPANSION_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.COAL_ORE),

                        card(CardRarity.UNCOMMON, 50, Items.COPPER_ORE),
                        card(CardRarity.UNCOMMON, 50, Items.IRON_ORE),
                        card(CardRarity.UNCOMMON, 50, Items.LAPIS_ORE),

                        card(CardRarity.RARE, 25, Items.GOLD_ORE),
                        card(CardRarity.RARE, 25, Items.REDSTONE_ORE),

                        card(CardRarity.EPIC, 10, Items.DIAMOND_ORE),

                        card(CardRarity.LEGENDARY, 1, Items.EMERALD_ORE)
                ),
                5
        ).save(output);

        //Farming Expansion
        PackOpeningBuilder.packOpeningRecipe(Ingredient.of(TCGItems.FARMING_EXPANSION_PACK.get()),
                List.of(
                        card(CardRarity.COMMON, 100, Items.WOODEN_HOE),
                        card(CardRarity.COMMON, 100, Items.WHEAT_SEEDS),
                        card(CardRarity.COMMON, 100, Items.SUGAR_CANE),
                        card(CardRarity.COMMON, 100, Items.CACTUS),

                        card(CardRarity.UNCOMMON, 50, Items.STONE_HOE),
                        card(CardRarity.UNCOMMON, 50, Items.COPPER_HOE),
                        card(CardRarity.UNCOMMON, 50, Items.IRON_HOE),
                        card(CardRarity.UNCOMMON, 50, Items.CARROT),
                        card(CardRarity.UNCOMMON, 50, Items.POTATO),
                        card(CardRarity.UNCOMMON, 50, Items.BEETROOT_SEEDS),

                        card(CardRarity.RARE, 25, Items.GOLDEN_HOE),
                        card(CardRarity.RARE, 25, Items.MELON_SEEDS),
                        card(CardRarity.RARE, 25, Items.PUMPKIN_SEEDS),

                        card(CardRarity.EPIC, 10, Items.DIAMOND_HOE),
                        card(CardRarity.EPIC, 10, Items.SWEET_BERRIES),

                        card(CardRarity.LEGENDARY, 1, Items.NETHERITE_HOE)
                ),
                5
        ).save(output);
    }

    private WeightedItemStack card(CardRarity rarity, int weight, ItemLike item) {
        return new WeightedItemStack(new ItemStackTemplate(item.asItem()), weight, rarity);
    }
}

