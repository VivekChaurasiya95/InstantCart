package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<UpdateMode> protoAdapter = UpdateMode.ADAPTER;
        if (i2 == 0) {
            return UpdateMode.UPDATE_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new UpdateMode.Unrecognized(i2) : UpdateMode.UPDATE_MODE_PARTIAL.INSTANCE;
        }
        return UpdateMode.UPDATE_MODE_REPLACE.INSTANCE;
    }
}
