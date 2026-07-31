package com.benbenlaw.bbltcg.item.custom;

import com.benbenlaw.bbltcg.item.TCGItems;
import com.benbenlaw.bbltcg.item.component.CardContent;
import com.benbenlaw.bbltcg.item.component.TCGDataComponent;
import com.benbenlaw.bbltcg.recipe.PackOpeningRecipe;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

import java.util.List;

public class CardPackItem extends Item {

    public CardPackItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack packStack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            SingleRecipeInput input = new SingleRecipeInput(packStack);

            level.getServer().getRecipeManager().getRecipeFor(PackOpeningRecipe.TYPE, input, level).ifPresent(recipeHolder -> {
                List<CardContent> rolled = recipeHolder.value().roll(level.getRandom());

                for (CardContent content : rolled) {
                    ItemStack card = new ItemStack(TCGItems.TRADING_CARD.get());
                    card.set(TCGDataComponent.ITEM_STACK.get(), content);
                    player.getInventory().add(card);
                }

                packStack.shrink(1);
            });

        }
        return InteractionResult.SUCCESS;
    }
}
