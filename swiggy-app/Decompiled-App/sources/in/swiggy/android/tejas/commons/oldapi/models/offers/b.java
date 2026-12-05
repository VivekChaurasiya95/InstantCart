package in.swiggy.android.tejas.commons.oldapi.models.offers;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/b;", "", "<init>", "()V", "", "COUPON_APPLICABLE", "Ljava/lang/String;", "getCOUPON_APPLICABLE", "()Ljava/lang/String;", "COUPON_NOT_APPLICABLE_CART_MIN", "getCOUPON_NOT_APPLICABLE_CART_MIN", "couponStatus", "getCouponStatus", "couponMessage", "getCouponMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @NotNull
    private final String COUPON_APPLICABLE = "APPLICABLE";

    @NotNull
    private final String COUPON_NOT_APPLICABLE_CART_MIN = "NOT_APPLICABLE_CART_MIN";

    @SerializedName("message")
    private final String couponMessage;

    @SerializedName("status")
    private final String couponStatus;
}
