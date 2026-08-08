package com.benbenlaw.bbltcg;

import com.benbenlaw.bbltcg.block.TCGBlockEntities;
import com.benbenlaw.bbltcg.block.TCGBlocks;
import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.network.TCGMessages;
import com.benbenlaw.bbltcg.recipe.TCGRecipes;
import com.benbenlaw.bbltcg.screen.TCGMenuTypes;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;


@Mod(BBLTCG.MOD_ID)
public class BBLTCG {
    public static final String MOD_ID = "bbltcg";

    public BBLTCG(IEventBus modEventBus, final ModContainer modContainer) {

        TCGItems.ITEMS.register(modEventBus);
        TCGDataComponent.COMPONENTS.register(modEventBus);
        TCGRecipes.SERIALIZER.register(modEventBus);
        TCGRecipes.TYPES.register(modEventBus);
        TCGBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        TCGBlocks.BLOCKS.register(modEventBus);
        TCGMenuTypes.MENUS.register(modEventBus);

        modEventBus.addListener(this::networkingSetup);

    }


    public void networkingSetup(RegisterPayloadHandlersEvent event) {
        TCGMessages.registerNetworking(event);
    }

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
