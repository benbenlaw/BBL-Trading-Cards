package com.benbenlaw.bbltcg.block;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.block.custom.PackOpenerBlock;
import com.benbenlaw.bbltcg.item.TCGItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class TCGBlocks {

    public static final DeferredRegister.Blocks BLOCKS =DeferredRegister.createBlocks(BBLTCG.MOD_ID);

    //New Blocks
    public static final DeferredBlock<Block> PACK_OPENER = registerBlock("pack_opener",
            properties -> new PackOpenerBlock(properties
                    .strength(1.0F)
                    .noOcclusion()));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        TCGItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }
}
