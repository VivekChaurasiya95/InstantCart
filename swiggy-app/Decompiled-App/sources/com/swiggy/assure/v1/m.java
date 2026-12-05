package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ItemCollectionCard.VariantTheme.ThemeMode> protoAdapter = ItemCollectionCard.VariantTheme.ThemeMode.ADAPTER;
        if (i2 == 0) {
            return ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ItemCollectionCard.VariantTheme.ThemeMode.Unrecognized(i2) : ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_DARK.INSTANCE;
        }
        return ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_LIGHT.INSTANCE;
    }
}
