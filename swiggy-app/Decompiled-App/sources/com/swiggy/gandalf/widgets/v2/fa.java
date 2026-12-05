package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class fa extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<HeaderType> protoAdapter = HeaderType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new HeaderType.Unrecognized(i2) : HeaderType.HEADER_TYPE_INSTAMART.INSTANCE;
        }
        return HeaderType.HEADER_TYPE_INVALID.INSTANCE;
    }
}
