package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class cd extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Layout.Theme.ThemeInfo.ThemeVariant> protoAdapter = Layout.Theme.ThemeInfo.ThemeVariant.ADAPTER;
        if (i2 == 0) {
            return Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Layout.Theme.ThemeInfo.ThemeVariant.Unrecognized(i2) : Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_GOURMET.INSTANCE;
        }
        return Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_DEFAULT.INSTANCE;
    }
}
