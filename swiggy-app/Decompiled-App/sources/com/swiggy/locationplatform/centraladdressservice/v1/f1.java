package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<UpdateType> protoAdapter = UpdateType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new UpdateType.Unrecognized(i2) : UpdateType.UPDATE_TYPE_INSTRUCTION.INSTANCE;
        }
        return UpdateType.UPDATE_TYPE_INVALID.INSTANCE;
    }
}
