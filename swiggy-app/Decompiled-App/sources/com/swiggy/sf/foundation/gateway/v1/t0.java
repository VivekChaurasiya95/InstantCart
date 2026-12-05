package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<ReviewInfo.Signal> protoAdapter = ReviewInfo.Signal.ADAPTER;
        if (i2 == 0) {
            return ReviewInfo.Signal.SIGNAL_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new ReviewInfo.Signal.Unrecognized(i2) : ReviewInfo.Signal.SIGNAL_DISLIKE.INSTANCE;
        }
        return ReviewInfo.Signal.SIGNAL_LIKE.INSTANCE;
    }
}
