package com.swiggy.locationplatform.addresscorrectionservice.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<InaccuracyType> protoAdapter = InaccuracyType.ADAPTER;
        if (i2 == 0) {
            return InaccuracyType.INACCURACY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new InaccuracyType.Unrecognized(i2) : InaccuracyType.INACCURACY_TYPE_INCORRECT.INSTANCE;
        }
        return InaccuracyType.INACCURACY_TYPE_MISSING.INSTANCE;
    }
}
