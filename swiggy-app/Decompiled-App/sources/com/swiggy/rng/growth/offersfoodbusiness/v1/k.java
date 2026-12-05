package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MovComputationType> protoAdapter = MovComputationType.ADAPTER;
        if (i2 == 0) {
            return MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new MovComputationType.Unrecognized(i2) : MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE.INSTANCE;
        }
        return MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL.INSTANCE;
    }
}
