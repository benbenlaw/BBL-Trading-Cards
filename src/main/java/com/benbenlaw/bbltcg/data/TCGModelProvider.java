package com.benbenlaw.bbltcg.data;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.client.renderer.CardItemModelUnbaked;
import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.util.CardRarity;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.model.item.DynamicFluidContainerModel;
import net.neoforged.neoforge.common.NeoForgeMod;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;


public class TCGModelProvider extends ModelProvider {

    public TCGModelProvider(PackOutput output) {
        super(output, BBLTCG.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        itemModels.generateFlatItem(TCGItems.BASIC_CARD_PACK.get(), ModelTemplates.FLAT_ITEM);

        generateTradingCardModel(itemModels, TCGItems.TRADING_CARD.get());
    }

    private void generateTradingCardModel(ItemModelGenerators itemModels, Item tradingCard) {
        Map<CardRarity, Identifier> base = new EnumMap<>(CardRarity.class);
        Map<CardRarity, ItemModel.Unbaked> frames = new EnumMap<>(CardRarity.class);

        for (CardRarity rarity : CardRarity.values()) {
            Identifier modelId = itemModels.createFlatItemModel(
                    tradingCard, "_" + rarity.getSerializedName(), ModelTemplates.FLAT_ITEM);

            base.put(rarity, modelId);
            frames.put(rarity, ItemModelUtils.plainModel(modelId));
        }

        itemModels.itemModelOutput.accept(tradingCard, new CardItemModelUnbaked(base, frames));
    }
}
