package com.benbenlaw.bbltcg.client.renderer;

import com.benbenlaw.bbltcg.item.component.CardContent;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.util.CardRarity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ModelRenderProperties;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

import javax.annotation.Nullable;
import java.util.Map;

public class CardItemModel implements ItemModel {
    private final Map<CardRarity, ItemModel> frames;
    private final Map<CardRarity, ModelRenderProperties> properties;
    private final CardContentSpecialRenderer specialRenderer = new CardContentSpecialRenderer();
    private final ItemStackRenderState innerState = new ItemStackRenderState();

    public CardItemModel(Map<CardRarity, ItemModel> frames, Map<CardRarity, ModelRenderProperties> properties) {
        this.frames = frames;
        this.properties = properties;
    }

    @Override
    public void update(ItemStackRenderState output, ItemStack item, ItemModelResolver resolver,
                       ItemDisplayContext displayContext, @Nullable ClientLevel level, @Nullable ItemOwner owner, int seed) {
        output.appendModelIdentityElement(this);

        CardContent content = item.get(TCGDataComponent.ITEM_STACK.get());
        CardRarity rarity = content != null ? content.rarity() : CardRarity.COMMON;

        ItemModel frameModel = frames.getOrDefault(rarity, frames.get(CardRarity.COMMON));
        if (frameModel != null) {
            frameModel.update(output, item, resolver, displayContext, level, owner, seed);
        }

        if (content != null && !content.stack().isEmpty()) {
            output.appendModelIdentityElement(content);

            ItemStackRenderState innerState = new ItemStackRenderState();
            resolver.appendItemLayers(innerState, content.stack(), ItemDisplayContext.NONE, level, owner, seed);

            ItemStackRenderState.LayerRenderState layer = output.newLayer();

            ModelRenderProperties props = properties.getOrDefault(rarity, properties.get(CardRarity.COMMON));
            if (props != null) {
                props.applyToLayer(layer, displayContext);
            }

            layer.setupSpecialModel(specialRenderer, innerState);

            Matrix4f localScale = new Matrix4f()
                    .translate(0f, 0f, 0.05f)
                    .translate(0.5f, 0.5f, 0.5f)
                    .translate(0.175f, 0.3f, 0f)
                    .scale(0.35f, 0.35f, 0.02f)
                    .translate(-0.5f, -0.5f, -0.5f);
            layer.setLocalTransform(localScale);
        }
    }
}