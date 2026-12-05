package com.swiggy.gandalf.home.protobuf;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Dimension$Type> protoAdapter = Dimension$Type.ADAPTER;
        if (i2 == 0) {
            return Dimension$Type.TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Dimension$Type.Unrecognized(i2) : Dimension$Type.TYPE_ABSOLUTE.INSTANCE;
        }
        return Dimension$Type.TYPE_RELATIVE.INSTANCE;
    }
}
