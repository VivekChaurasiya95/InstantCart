package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Coupon.CouponType> protoAdapter = Coupon.CouponType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Coupon.CouponType.Unrecognized(i2) : Coupon.CouponType.COUPON_TYPE_JUST_FOR_YOU.INSTANCE;
        }
        return Coupon.CouponType.COUPON_TYPE_INVALID.INSTANCE;
    }
}
