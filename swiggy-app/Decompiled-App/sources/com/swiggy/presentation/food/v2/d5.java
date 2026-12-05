package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<HeaderType> protoAdapter = HeaderType.ADAPTER;
        if (i2 == 0) {
            return HeaderType.HEADER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new HeaderType.Unrecognized(i2) : HeaderType.HEADER_TYPE_2.INSTANCE;
        }
        return HeaderType.HEADER_TYPE_1.INSTANCE;
    }
}
