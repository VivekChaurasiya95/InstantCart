package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class bd extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Layout.Theme.ThemeInfo.ThemeType> protoAdapter = Layout.Theme.ThemeInfo.ThemeType.ADAPTER;
        if (i2 == 0) {
            return Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Layout.Theme.ThemeInfo.ThemeType.Unrecognized(i2) : Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE;
        }
        return Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE;
    }
}
