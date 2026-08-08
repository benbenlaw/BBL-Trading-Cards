package com.benbenlaw.bbltcg.block;

import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class TCGCapabilities {

    ////Capability Registration (Item Handler)
    //public static void registerCapabilities(RegisterCapabilitiesEvent event) {
//
    //    //Strainer
    //    event.registerBlockEntity(Capabilities.Item.BLOCK, TCGBlockEntities.STRAINER_BLOCK_ENTITY.get(),
    //            (blockEntity, side) -> blockEntity.getItemHandler());
//
    //    event.registerBlockEntity(Capabilities.Fluid.BLOCK, TCGBlockEntities.STRAINER_BLOCK_ENTITY.get(),
    //            (blockEntity, side) -> blockEntity.getFluidHandler());
//
    //    //Drop
    //    BuiltInRegistries.ITEM.forEach(item -> {
    //        if (item instanceof FluidDropItem) {
    //            event.registerItem(Capabilities.Fluid.ITEM, (stack, access) -> {
    //                if (stack.getItem() instanceof FluidDropItem) {
    //                    return new FluidDropResourceHandler(access);
    //                }
    //                return null;
    //            }, item);
    //        }
    //    });
    //}
}
