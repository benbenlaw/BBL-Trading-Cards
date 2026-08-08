package com.benbenlaw.bbltcg.screen;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.screen.custom.PackOpenerMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TCGMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =  DeferredRegister.create(BuiltInRegistries.MENU, BBLTCG.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<PackOpenerMenu>> PACK_OPENER_MENU =
            MENUS.register("pack_opener_menu", () -> IMenuTypeExtension.create(PackOpenerMenu::new));


}
