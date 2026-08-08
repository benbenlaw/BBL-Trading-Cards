package com.benbenlaw.bbltcg.event.client;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.client.renderer.CardItemModelUnbaked;
import com.benbenlaw.bbltcg.item.component.CardContent;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.screen.TCGMenuTypes;
import com.benbenlaw.bbltcg.screen.custom.PackOpenerScreen;
import com.benbenlaw.bbltcg.util.CardRarity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.VisibleForDebug;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterItemModelsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = BBLTCG.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onTooltipEvent(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();

        if (stack.has(TCGDataComponent.ITEM_STACK.get())) {
            CardContent contents = stack.get(TCGDataComponent.ITEM_STACK.get());

            if (contents != null && getRarityColor(contents.rarity()) != null) {
                event.getToolTip().add(contents.stack().getHoverName());
                event.getToolTip().add(Component.translatable("rarity." + contents.rarity().getSerializedName()).withStyle(getRarityColor(contents.rarity())));
            }
        }
    }

    public static ChatFormatting getRarityColor(CardRarity rarity) {
        switch (rarity) {
            case COMMON -> {
                return ChatFormatting.WHITE;
            }
            case UNCOMMON -> {
                return ChatFormatting.GRAY;
            }
            case RARE -> {
                return ChatFormatting.DARK_GRAY;
            }
            case EPIC -> {
                return ChatFormatting.DARK_PURPLE;
            }
            case LEGENDARY -> {
                return ChatFormatting.DARK_RED;
            }
        }
        return null;
    }

    @SubscribeEvent
    public static void registerItemModels(RegisterItemModelsEvent event) {
        event.register(BBLTCG.identifier("card"), CardItemModelUnbaked.MAP_CODEC);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(TCGMenuTypes.PACK_OPENER_MENU.get(), PackOpenerScreen::new);
    }
}