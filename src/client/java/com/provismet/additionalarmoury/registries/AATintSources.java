package com.provismet.additionalarmoury.registries;

import com.mojang.serialization.MapCodec;
import com.provismet.additionalarmoury.AdditionalArmouryMain;
import com.provismet.additionalarmoury.item.render.DaggerTintSource;
import com.provismet.additionalarmoury.item.render.SpellTintSource;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

public interface AATintSources {
    static void register () {
        register("spell", SpellTintSource.CODEC);
        register("dagger", DaggerTintSource.CODEC);
    }

    private static void register (String path, MapCodec<? extends ItemTintSource> codec) {
        Registry.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE, AdditionalArmouryMain.identifier(path), codec);
    }
}
