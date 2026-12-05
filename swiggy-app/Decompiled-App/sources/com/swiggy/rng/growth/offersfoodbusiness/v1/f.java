package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DiscountType> protoAdapter = DiscountType.ADAPTER;
        return DiscountType.Companion.a(i2);
    }
}
