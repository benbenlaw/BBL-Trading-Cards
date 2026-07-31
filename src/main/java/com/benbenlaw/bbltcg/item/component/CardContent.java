package com.benbenlaw.bbltcg.item.component;

import com.benbenlaw.bbltcg.util.CardRarity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public record CardContent(ItemStack stack, CardRarity rarity) {

    public static final Codec<CardContent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ItemStack.CODEC.fieldOf("stack").forGetter(CardContent::stack),
                    CardRarity.CODEC.fieldOf("rarity").forGetter(CardContent::rarity)
            ).apply(instance, CardContent::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, CardContent> STREAM_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC, CardContent::stack,
            CardRarity.STREAM_CODEC, CardContent::rarity,
            CardContent::new
    );

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CardContent other)) return false;
        return ItemStack.matches(this.stack, other.stack) && this.rarity == other.rarity;
    }

    @Override
    public int hashCode() {
        return ItemStack.hashItemAndComponents(stack) * 31 + stack.getCount() * 31 + rarity.hashCode();
    }
}