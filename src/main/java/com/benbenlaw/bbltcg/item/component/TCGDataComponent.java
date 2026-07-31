package com.benbenlaw.bbltcg.item.component;

import com.benbenlaw.bbltcg.BBLTCG;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TCGDataComponent {

    public static final DeferredRegister<DataComponentType<?>> COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE,  BBLTCG.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CardContent>> ITEM_STACK = COMPONENTS.register("item_stack", () ->
            DataComponentType.<CardContent>builder()
                    .persistent(CardContent.CODEC)
                    .networkSynchronized(CardContent.STREAM_CODEC)
                    .cacheEncoding()
                    .build());

}
