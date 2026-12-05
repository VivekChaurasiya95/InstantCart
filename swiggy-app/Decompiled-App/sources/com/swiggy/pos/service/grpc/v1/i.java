package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BufferType> protoAdapter = BufferType.ADAPTER;
        if (i2 == 0) {
            return BufferType.BUFFER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new BufferType.Unrecognized(i2) : BufferType.BUFFER_TYPE_EXPLICIT.INSTANCE;
        }
        return BufferType.BUFFER_TYPE_TIME_WINDOW.INSTANCE;
    }
}
