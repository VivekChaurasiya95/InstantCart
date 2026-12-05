package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DealDateInfo.DisplayType> protoAdapter = DealDateInfo.DisplayType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new DealDateInfo.DisplayType.Unrecognized(i2) : DealDateInfo.DisplayType.DISPLAY_TYPE_MONTH.INSTANCE;
        }
        return DealDateInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
    }
}
