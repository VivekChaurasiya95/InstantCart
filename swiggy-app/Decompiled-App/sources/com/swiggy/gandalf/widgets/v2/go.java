package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class go extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Tab.LottieItem.LottieRepeatMode> protoAdapter = Tab.LottieItem.LottieRepeatMode.ADAPTER;
        return Tab.LottieItem.LottieRepeatMode.Companion.a(i2);
    }
}
