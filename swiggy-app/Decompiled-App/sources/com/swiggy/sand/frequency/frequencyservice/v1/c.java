package com.swiggy.sand.frequency.frequencyservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<StatusCode> protoAdapter = StatusCode.ADAPTER;
        if (i2 == 0) {
            return StatusCode.STATUS_CODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new StatusCode.Unrecognized(i2) : StatusCode.STATUS_CODE_FAILURE.INSTANCE;
        }
        return StatusCode.STATUS_CODE_SUCCESS.INSTANCE;
    }
}
