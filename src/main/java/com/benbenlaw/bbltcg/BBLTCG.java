package com.benbenlaw.bbltcg;

import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.recipe.TCGRecipes;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;


@Mod(BBLTCG.MOD_ID)
public class BBLTCG {
    public static final String MOD_ID = "bbltcg";

    public BBLTCG(IEventBus modEventBus, final ModContainer modContainer) {

        TCGItems.ITEMS.register(modEventBus);
        TCGDataComponent.COMPONENTS.register(modEventBus);
        TCGRecipes.SERIALIZER.register(modEventBus);
        TCGRecipes.TYPES.register(modEventBus);

    }

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
