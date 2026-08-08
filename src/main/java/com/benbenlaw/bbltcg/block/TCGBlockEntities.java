package com.benbenlaw.bbltcg.block;

import com.benbenlaw.bbltcg.BBLTCG;
import com.benbenlaw.bbltcg.block.entity.PackOpenerBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TCGBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BBLTCG.MOD_ID);

    public static final Supplier<BlockEntityType<PackOpenerBlockEntity>> PACK_OPENER_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("pack_opener_block_entity", () ->
                    new BlockEntityType<>(PackOpenerBlockEntity::new, TCGBlocks.PACK_OPENER.get()));

}
