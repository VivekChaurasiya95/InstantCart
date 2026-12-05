package in.swiggy.android.tejas.feature.offers.model;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/model/CouponSectionType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "COUPON_SECTION_TYPE_INVALID", "COUPON_SECTION_TYPE_BEST_COUPONS", "COUPON_SECTION_TYPE_GREAT_DEALS", "COUPON_SECTION_TYPE_MORE_OFFERS", "COUPON_SECTION_TYPE_PAYMENT_OFFERS", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CouponSectionType {
    COUPON_SECTION_TYPE_INVALID(0),
    COUPON_SECTION_TYPE_BEST_COUPONS(1),
    COUPON_SECTION_TYPE_GREAT_DEALS(2),
    COUPON_SECTION_TYPE_MORE_OFFERS(3),
    COUPON_SECTION_TYPE_PAYMENT_OFFERS(4);

    private static final /* synthetic */ a $ENTRIES = b.a(values());
    private final int value;

    CouponSectionType(int i2) {
        this.value = i2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
