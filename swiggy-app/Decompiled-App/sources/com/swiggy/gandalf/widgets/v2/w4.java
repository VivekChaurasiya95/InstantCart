package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class w4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CouponType> protoAdapter = CouponType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new CouponType.Unrecognized(i2) : CouponType.COUPON_TYPE_DOUBLE_OFFER.INSTANCE;
        }
        return CouponType.COUPON_TYPE_INVALID.INSTANCE;
    }
}
