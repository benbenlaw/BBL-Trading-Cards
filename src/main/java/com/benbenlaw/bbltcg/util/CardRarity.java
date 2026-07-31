package com.benbenlaw.bbltcg.util;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum CardRarity implements StringRepresentable {
    COMMON,
    UNCOMMON,
    RARE,
    EPIC,
    LEGENDARY;

    public static CardRarity fromString(String name) {
        return switch (name.toLowerCase()) {
            case "common" -> COMMON;
            case "uncommon" -> UNCOMMON;
            case "rare" -> RARE;
            case "epic" -> EPIC;
            case "legendary" -> LEGENDARY;
            default -> throw new IllegalArgumentException("Unknown rarity: " + name);
        };
    }

    public static final Codec<CardRarity> CODEC =
            Codec.STRING.xmap(CardRarity::fromString, CardRarity::getSerializedName);

    public static final StreamCodec<RegistryFriendlyByteBuf, CardRarity> STREAM_CODEC =
            StreamCodec.of(
                    (buffer, rarity) -> buffer.writeEnum(rarity),
                    buffer -> buffer.readEnum(CardRarity.class)
            );

    @Override
    public String getSerializedName() {
        return name().toLowerCase();
    }
}