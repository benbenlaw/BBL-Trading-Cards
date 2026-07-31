package com.benbenlaw.bbltcg.recipe;

import com.benbenlaw.bbltcg.util.CardRarity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;

public record WeightedItemStack(ItemStackTemplate stack, int weight, CardRarity cardRarity) {

    public ItemStackTemplate getStack() {
        return stack;
    }

    public int getWeight() {
        return weight;
    }

    public CardRarity getCardRarity() {
        return cardRarity;
    }

    public static final Codec<WeightedItemStack> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ItemStackTemplate.CODEC.fieldOf("stack").forGetter(WeightedItemStack::getStack),
                    Codec.INT.fieldOf("weight").forGetter(WeightedItemStack::getWeight),
                    CardRarity.CODEC.fieldOf("rarity").forGetter(WeightedItemStack::getCardRarity)
            ).apply(instance, WeightedItemStack::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, WeightedItemStack> STREAM_CODEC = StreamCodec.composite(
            ItemStackTemplate.STREAM_CODEC, WeightedItemStack::getStack,
            ByteBufCodecs.INT, WeightedItemStack::getWeight,
            CardRarity.STREAM_CODEC, WeightedItemStack::getCardRarity,
            WeightedItemStack::new
    );
}