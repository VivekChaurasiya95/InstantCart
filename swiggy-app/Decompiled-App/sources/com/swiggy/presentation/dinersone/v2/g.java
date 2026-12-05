package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MenuLayout> protoAdapter = MenuLayout.ADAPTER;
        if (i2 == 0) {
            return MenuLayout.MENU_LAYOUT_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new MenuLayout.Unrecognized(i2) : MenuLayout.MENU_LAYOUT_2X2.INSTANCE;
        }
        return MenuLayout.MENU_LAYOUT_1X1.INSTANCE;
    }
}
