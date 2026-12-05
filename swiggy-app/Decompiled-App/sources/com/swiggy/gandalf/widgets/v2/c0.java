package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Asset.Position> protoAdapter = Asset.Position.ADAPTER;
        if (i2 == 0) {
            return Asset.Position.POSITION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Asset.Position.Unrecognized(i2) : Asset.Position.POSITION_BOTTOM.INSTANCE;
        }
        return Asset.Position.POSITION_TOP.INSTANCE;
    }
}
