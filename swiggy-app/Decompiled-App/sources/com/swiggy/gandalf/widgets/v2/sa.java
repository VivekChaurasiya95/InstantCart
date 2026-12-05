package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class sa extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<IconStyle.Type> protoAdapter = IconStyle.Type.ADAPTER;
        if (i2 == 0) {
            return IconStyle.Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new IconStyle.Type.Unrecognized(i2) : IconStyle.Type.TYPE_V2.INSTANCE;
        }
        return IconStyle.Type.TYPE_V1.INSTANCE;
    }
}
