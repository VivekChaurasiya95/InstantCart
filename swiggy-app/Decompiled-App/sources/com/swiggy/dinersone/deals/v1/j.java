package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DiscountType> protoAdapter = DiscountType.ADAPTER;
        return DiscountType.Companion.a(i2);
    }
}
