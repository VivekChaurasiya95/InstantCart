package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CounterType> protoAdapter = CounterType.ADAPTER;
        if (i2 == 0) {
            return CounterType.COUNTER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new CounterType.Unrecognized(i2) : CounterType.COUNTER_TYPE_PRE_CANCELLATION_CONFIRMATION.INSTANCE;
        }
        return CounterType.COUNTER_TYPE_PRE_CANCELLATION.INSTANCE;
    }
}
