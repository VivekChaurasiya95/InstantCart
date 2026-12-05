package in.swiggy.android.tejas.feature.orderdetails;

import in.swiggy.android.tejas.feature.order.model.network.DashDiscountType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[DashDiscountType.values().length];
        try {
            iArr[DashDiscountType.COUPON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DashDiscountType.TRADE_DISCOUNT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DashDiscountType.DELIVERY_DISCOUNT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
