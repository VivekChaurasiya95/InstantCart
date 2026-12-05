package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BottomBar.BottomBarVariant> protoAdapter = BottomBar.BottomBarVariant.ADAPTER;
        return BottomBar.BottomBarVariant.Companion.a(i2);
    }
}
