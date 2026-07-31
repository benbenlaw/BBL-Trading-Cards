package com.benbenlaw.bbltcg.recipe;

import com.benbenlaw.bbltcg.BBLTCG;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TCGRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZER = DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, BBLTCG.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, BBLTCG.MOD_ID);

    //Laser
    public static final Supplier<RecipeSerializer<PackOpeningRecipe>> PACK_OPENING_SERIALIZER =
            SERIALIZER.register("pack_opening", () -> PackOpeningRecipe.SERIALIZER);
    public static final Supplier<RecipeType<PackOpeningRecipe>> PACK_OPENING_TYPE =
            TYPES.register("pack_opening", () -> PackOpeningRecipe.TYPE);


}
