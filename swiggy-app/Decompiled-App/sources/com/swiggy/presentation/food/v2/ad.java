package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class ad extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ThemeType> protoAdapter = ThemeType.ADAPTER;
        if (i2 == 0) {
            return ThemeType.THEME_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ThemeType.Unrecognized(i2) : ThemeType.THEME_TYPE_DARK.INSTANCE;
        }
        return ThemeType.THEME_TYPE_LIGHT.INSTANCE;
    }
}
