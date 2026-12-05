package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BillInputType> protoAdapter = BillInputType.ADAPTER;
        if (i2 == 0) {
            return BillInputType.BILL_INPUT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new BillInputType.Unrecognized(i2) : BillInputType.BILL_INPUT_TYPE_V2.INSTANCE;
        }
        return BillInputType.BILL_INPUT_TYPE_V1.INSTANCE;
    }
}
