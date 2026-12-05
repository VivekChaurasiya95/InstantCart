package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ThemeInfo.Theme> protoAdapter = ThemeInfo.Theme.ADAPTER;
        return ThemeInfo.Theme.Companion.a(i2);
    }
}
