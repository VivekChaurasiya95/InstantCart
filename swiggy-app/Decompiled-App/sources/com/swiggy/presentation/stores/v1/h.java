package com.swiggy.presentation.stores.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<StoreServiceabilityInfo.NonServiceableReason> protoAdapter = StoreServiceabilityInfo.NonServiceableReason.ADAPTER;
        return StoreServiceabilityInfo.NonServiceableReason.Companion.a(i2);
    }
}
