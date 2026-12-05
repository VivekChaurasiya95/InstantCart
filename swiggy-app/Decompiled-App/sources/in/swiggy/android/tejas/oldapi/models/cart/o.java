package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/o;", "", "<init>", "()V", "", "couponCode", "Ljava/lang/String;", "getCouponCode", "()Ljava/lang/String;", "", "isCouponValid", "Z", "()Z", "Lin/swiggy/android/tejas/oldapi/models/cart/r;", "couponSuccessCard", "Lin/swiggy/android/tejas/oldapi/models/cart/r;", "getCouponSuccessCard", "()Lin/swiggy/android/tejas/oldapi/models/cart/r;", "Lin/swiggy/android/tejas/oldapi/models/cart/q;", "couponErrorCard", "Lin/swiggy/android/tejas/oldapi/models/cart/q;", "getCouponErrorCard", "()Lin/swiggy/android/tejas/oldapi/models/cart/q;", "Lin/swiggy/android/tejas/oldapi/models/cart/b1;", "selectiveDiscountCouponCard", "Lin/swiggy/android/tejas/oldapi/models/cart/b1;", "getSelectiveDiscountCouponCard", "()Lin/swiggy/android/tejas/oldapi/models/cart/b1;", "selectiveDiscountingNudgeCard", "getSelectiveDiscountingNudgeCard", "isCouponAutoApplied", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class o {

    @SerializedName("coupon_code")
    private final String couponCode;

    @SerializedName("coupon_error_card")
    private final q couponErrorCard;

    @SerializedName("coupon_success_card")
    private final r couponSuccessCard;

    @SerializedName("is_coupon_auto_applied")
    private final boolean isCouponAutoApplied;

    @SerializedName("is_coupon_valid")
    private final boolean isCouponValid;

    @SerializedName("coupon_selective_discounting_card")
    private final b1 selectiveDiscountCouponCard;

    @SerializedName("coupon_selective_discounting_nudge_card")
    private final b1 selectiveDiscountingNudgeCard;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
