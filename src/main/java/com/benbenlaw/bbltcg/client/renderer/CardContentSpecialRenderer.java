package com.benbenlaw.bbltcg.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public class CardContentSpecialRenderer implements SpecialModelRenderer<ItemStackRenderState> {

    @Override
    public void submit(@Nullable ItemStackRenderState state, PoseStack poseStack, SubmitNodeCollector collector,
                       int light, int overlay, boolean foil, int outlineColor) {
        if (state == null || state.isEmpty()) return;
        state.submit(poseStack, collector, light, overlay, outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) { }

    @Override
    public @Nullable ItemStackRenderState extractArgument(ItemStack stack) {
        return null;
    }
}