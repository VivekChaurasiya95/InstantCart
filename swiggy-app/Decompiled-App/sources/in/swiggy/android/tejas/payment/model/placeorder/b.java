package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/b;", "", "", "mCouponErrorMessage", "Ljava/lang/String;", "getMCouponErrorMessage", "()Ljava/lang/String;", "mCouponPaymentMethodMessage", "getMCouponPaymentMethodMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @SerializedName(alternate = {"couponErrorMessage"}, value = "coupon_error_message")
    @NotNull
    private final String mCouponErrorMessage;

    @SerializedName(alternate = {"couponPaymentMethodMessage"}, value = "coupon_payment_method_message")
    @NotNull
    private final String mCouponPaymentMethodMessage;
}
