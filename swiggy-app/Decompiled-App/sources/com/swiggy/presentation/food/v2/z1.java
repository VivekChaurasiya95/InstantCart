package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class z1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Deal.Button.ButtonType> protoAdapter = Deal.Button.ButtonType.ADAPTER;
        return Deal.Button.ButtonType.Companion.a(i2);
    }
}
