package com.benbenlaw.bbltcg.block.entity;

import com.benbenlaw.bbltcg.block.TCGBlockEntities;
import com.benbenlaw.bbltcg.block.custom.PackOpenerBlock;
import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.item.component.CardContent;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.item.custom.CardPackItem;
import com.benbenlaw.bbltcg.recipe.PackOpeningRecipe;
import com.benbenlaw.bbltcg.recipe.TCGRecipes;
import com.benbenlaw.bbltcg.screen.custom.PackOpenerMenu;
import com.benbenlaw.core.block.entity.SyncableBlockEntity;
import com.benbenlaw.core.block.entity.handler.fluid.SyncableFluidHandler;
import com.benbenlaw.core.block.entity.handler.item.SyncableItemHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class PackOpenerBlockEntity extends SyncableBlockEntity implements MenuProvider {

    private final ContainerData data;
    private int maxProgress = 40;
    private int progress = 0;

    public static final int PACK_SLOT = 0;
    public static final int UPGRADE_SLOT = 1;
    public static final int FIRST_OUTPUT_SLOT = 2;
    public static final int LAST_OUTPUT_SLOT = 51;

    private RecipeHolder<PackOpeningRecipe> cachedRecipe;

    private final SyncableItemHandler inventory = new SyncableItemHandler(this, 52,
            (slot, stack) -> {
                boolean isPack = stack.getItem() instanceof CardPackItem;

                if (slot == PACK_SLOT) {
                    return isPack;
                }

                if (slot == UPGRADE_SLOT) {
                    return !isPack;
                }

                return false;
            }, i -> i >= 2) {
        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            updateCachedRecipe();
            super.onContentsChanged(index, previousContents);
        }
    };

    public PackOpenerBlockEntity(BlockPos pos, BlockState state) {
        super(TCGBlockEntities.PACK_OPENER_BLOCK_ENTITY.get(), pos, state);

        this.data = new ContainerData() {
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    default -> 0;
                };
            }

            public void set(int index, int value) {
                switch (index) {
                    case 0 -> progress = value;
                    case 1 -> maxProgress = value;
                }
            }

            public int getCount() {
                return 2;
            }
        };
    }

    public void tick() {
        if (level == null || level.isClientSide()) return;

        if (!level.getBlockState(worldPosition).getValue(PackOpenerBlock.RUNNING)) {
            progress = 0;
            sync();
            return;
        }

        ItemStack input = ItemUtil.getStack(inventory, PACK_SLOT);

        if (input.isEmpty()) {
            progress = 0;
            cachedRecipe = null;
            sync();
            return;
        }

        if (cachedRecipe == null) {
            updateCachedRecipe();
            return;
        }

        if (progress < maxProgress) {
            progress++;
        }

        if (progress >= maxProgress) {
            craftItem();
            progress = 0;
        }
        sync();
    }

    public void craftItem() {
        if (cachedRecipe == null || level == null) return;

        PackOpeningRecipe recipe = cachedRecipe.value();
        List<CardContent> cardContents = recipe.roll(level.getRandom());
        List<ItemStack> cards = new ArrayList<>();


        /*
        //Produce the ItemStack from the resulting trading cards (Upgrade?)
        for (CardContent content : cardContents) {
            ItemStack cardStack = content.stack().copy();
            cards.add(cardStack);
        }
         */

        //Produce the raw Trading Cards
        for (CardContent content : cardContents) {
            ItemStack cardStack = new ItemStack(TCGItems.TRADING_CARD.get());
            cardStack.set(TCGDataComponent.ITEM_STACK.get(), content);
            cards.add(cardStack);
        }

        inventory.runInternal(() -> {
            try (Transaction tx = Transaction.open(null)) {
                for (ItemStack card : cards) {
                    int remaining = card.getCount();

                    for (int slot = FIRST_OUTPUT_SLOT;
                         slot <= LAST_OUTPUT_SLOT && remaining > 0; slot++) {
                        remaining -= inventory.insert(slot, ItemResource.of(card), remaining, tx);
                    }

                    if (remaining > 0) {
                        return;
                    }
                }

                ItemStack packStack = ItemUtil.getStack(inventory, PACK_SLOT);
                ItemResource packResource = ItemResource.of(packStack);
                inventory.extract(PACK_SLOT, packResource, 1, tx);

                tx.commit();

            }
        });
    }

    private void updateCachedRecipe() {
        if (level != null && level.getServer() != null) {
            cachedRecipe = level.getServer().getRecipeManager().getRecipeFor(TCGRecipes.PACK_OPENING_TYPE.get(),
                    new SingleRecipeInput(ItemUtil.getStack(inventory, PACK_SLOT)), level
            ).orElse(null);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        inventory.serialize(output.child("inventory"));
        output.putInt("progress", progress);
        output.putInt("maxProgress", maxProgress);
        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        inventory.deserialize(input.childOrEmpty("inventory"));
        progress = input.getIntOr("progress", 0);
        maxProgress = input.getIntOr("maxProgress", 200);
        super.loadAdditional(input);
    }

    public ItemStacksResourceHandler getItemHandler() {
        return inventory;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int container, Inventory inventory, Player player) {
        return new PackOpenerMenu(container, inventory, this.worldPosition, data);
    }

    @Override
    public @NonNull Component getDisplayName() {
        return Component.translatable("block.bbltcg.pack_opener");
    }

    @Override
    public void preRemoveSideEffects(@NonNull BlockPos pos, @NonNull BlockState state) {
        dropInventoryContents(inventory);
    }
}