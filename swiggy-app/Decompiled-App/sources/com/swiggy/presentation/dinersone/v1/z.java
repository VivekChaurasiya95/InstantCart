package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<DealTimingInfo.DisplayType> protoAdapter = DealTimingInfo.DisplayType.ADAPTER;
        if (i2 == 0) {
            return DealTimingInfo.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new DealTimingInfo.DisplayType.Unrecognized(i2) : DealTimingInfo.DisplayType.DISPLAY_TYPE_SCROLL.INSTANCE;
        }
        return DealTimingInfo.DisplayType.DISPLAY_TYPE_DROPDOWN.INSTANCE;
    }
}
