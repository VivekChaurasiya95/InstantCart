package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<CouponSection.CouponSectionType> protoAdapter = CouponSection.CouponSectionType.ADAPTER;
        switch (i2) {
            case 0:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE;
            case 1:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_BEST_COUPONS.INSTANCE;
            case 2:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_GREAT_DEALS.INSTANCE;
            case 3:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_MORE_OFFERS.INSTANCE;
            case 4:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_PAYMENT_OFFERS.INSTANCE;
            case 5:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_APPLIED_OFFERS.INSTANCE;
            case 6:
                return CouponSection.CouponSectionType.COUPON_SECTION_TYPE_RECOMMENDED_OFFERS.INSTANCE;
            default:
                return new CouponSection.CouponSectionType.Unrecognized(i2);
        }
    }
}
