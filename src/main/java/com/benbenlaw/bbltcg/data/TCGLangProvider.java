package com.benbenlaw.bbltcg.data;

import com.benbenlaw.bbltcg.BBLTCG;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class TCGLangProvider extends LanguageProvider {

    public TCGLangProvider(PackOutput output) {
        super(output, BBLTCG.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {

        //Creative Tab
        add("itemGroup.bbltcg", "BBL Trading Cards");

        //Items
        add("item.bbltcg.trading_card", "Trading Card");

        //Blocks
        add("block.bbltcg.pack_opener", "Pack Opener");

        //Rarity
        add("rarity.common", "Common");
        add("rarity.uncommon", "Uncommon");
        add("rarity.rare", "Rare");
        add("rarity.epic", "Epic");
        add("rarity.legendary", "Legendary");

    }
}
