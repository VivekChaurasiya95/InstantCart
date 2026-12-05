package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<RatingMode> protoAdapter = RatingMode.ADAPTER;
        if (i2 == 0) {
            return RatingMode.RATING_MODE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new RatingMode.Unrecognized(i2) : RatingMode.RATING_MODE_REGULAR.INSTANCE;
        }
        return RatingMode.RATING_MODE_CONTACTLESS_DELIVERY.INSTANCE;
    }
}
