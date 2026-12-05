package in.swiggy.android.tejas.payment.model.payment.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001b8\u0006X\u0087D¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/PaymentGroup;", "Ljava/io/Serializable;", "<init>", "()V", "", "groupName", "Ljava/lang/String;", "getGroupName", "()Ljava/lang/String;", "displayName", "getDisplayName", "", "foldSize", "I", "getFoldSize", "()I", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMerchantData;", "merchantData", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMerchantData;", "getMerchantData", "()Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMerchantData;", "", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMethod;", "paymentMethods", "Ljava/util/List;", "getPaymentMethods", "()Ljava/util/List;", "", "couponApplicable", "Z", "getCouponApplicable", "()Z", "enabled", "getEnabled", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PaymentGroup implements Serializable {

    @SerializedName("coupon_applicable")
    private final boolean couponApplicable;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("fold_size")
    private final int foldSize;

    @SerializedName("group_name")
    private final String groupName;

    @SerializedName("meta")
    private final PaymentMerchantData merchantData;

    @SerializedName("payment_methods")
    @NotNull
    private final List<PaymentMethod> paymentMethods = new ArrayList();
}
