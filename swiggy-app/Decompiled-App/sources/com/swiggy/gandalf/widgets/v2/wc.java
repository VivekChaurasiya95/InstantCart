package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class wc extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Layout.Ordering> protoAdapter = Layout.Ordering.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Layout.Ordering.Unrecognized(i2) : Layout.Ordering.ORDERING_ROW_WISE.INSTANCE;
        }
        return Layout.Ordering.ORDERING_INVALID.INSTANCE;
    }
}
