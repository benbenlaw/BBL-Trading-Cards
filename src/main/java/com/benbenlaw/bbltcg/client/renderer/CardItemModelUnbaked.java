package com.benbenlaw.bbltcg.client.renderer;

import com.benbenlaw.bbltcg.util.CardRarity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.client.renderer.item.ModelRenderProperties;
import net.minecraft.client.resources.model.ResolvedModel;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4fc;

import java.util.EnumMap;
import java.util.Map;

public record CardItemModelUnbaked(Map<CardRarity, Identifier> base, Map<CardRarity, ItemModel.Unbaked> frames) implements ItemModel.Unbaked {

    public static final MapCodec<CardItemModelUnbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.unboundedMap(CardRarity.CODEC, Identifier.CODEC).fieldOf("base").forGetter(CardItemModelUnbaked::base),
                    Codec.unboundedMap(CardRarity.CODEC, ItemModels.CODEC).fieldOf("frames").forGetter(CardItemModelUnbaked::frames)
            ).apply(instance, CardItemModelUnbaked::new)
    );

    @Override
    public void resolveDependencies(Resolver resolver) {
        base.values().forEach(resolver::markDependency);
        frames.values().forEach(f -> f.resolveDependencies(resolver));
    }

    @Override
    public ItemModel bake(ItemModel.BakingContext context, Matrix4fc transformation) {
        Map<CardRarity, ItemModel> bakedFrames = new EnumMap<>(CardRarity.class);
        frames.forEach((rarity, unbaked) -> bakedFrames.put(rarity, unbaked.bake(context, transformation)));

        Map<CardRarity, ModelRenderProperties> props = new EnumMap<>(CardRarity.class);
        base.forEach((rarity, id) -> {
            ResolvedModel resolved = context.blockModelBaker().getModel(id);
            props.put(rarity, ModelRenderProperties.fromResolvedModel(context.blockModelBaker(), resolved, resolved.getTopTextureSlots()));
        });

        return new CardItemModel(bakedFrames, props);
    }

    @Override
    public MapCodec<? extends ItemModel.Unbaked> type() {
        return MAP_CODEC;
    }
}