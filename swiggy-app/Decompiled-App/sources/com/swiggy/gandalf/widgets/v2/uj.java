package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class uj extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RefundStatus> protoAdapter = RefundStatus.ADAPTER;
        if (i2 == 0) {
            return RefundStatus.REFUND_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RefundStatus.Unrecognized(i2) : RefundStatus.REFUND_STATUS_COMPLETED.INSTANCE;
        }
        return RefundStatus.REFUND_STATUS_IN_PROGRESS.INSTANCE;
    }
}
