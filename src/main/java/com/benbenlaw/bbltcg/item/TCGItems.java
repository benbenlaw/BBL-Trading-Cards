package com.benbenlaw.bbltcg.item;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.item.custom.CardPackItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TCGItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BBLTCG.MOD_ID);

    public static final DeferredItem<Item> TRADING_CARD = ITEMS.registerSimpleItem("trading_card");

    public static final DeferredItem<CardPackItem> BASIC_CARD_PACK =
            ITEMS.registerItem("basic_card_pack",
                    (properties) -> new CardPackItem(properties));






}
