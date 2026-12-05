package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class be extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ViewType> protoAdapter = ViewType.ADAPTER;
        if (i2 == 0) {
            return ViewType.VIEW_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ViewType.Unrecognized(i2) : ViewType.VIEW_TYPE_LARGE.INSTANCE;
        }
        return ViewType.VIEW_TYPE_SMALL.INSTANCE;
    }
}
