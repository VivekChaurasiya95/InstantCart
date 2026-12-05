package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class l7 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<FilterType> protoAdapter = FilterType.ADAPTER;
        if (i2 == 0) {
            return FilterType.FILTER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new FilterType.Unrecognized(i2) : FilterType.FILTER_TYPE_WIDGETIZATION.INSTANCE;
        }
        return FilterType.FILTER_TYPE_DEFAULT.INSTANCE;
    }
}
