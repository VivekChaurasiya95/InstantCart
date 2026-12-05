package in.swiggy.android.tejas.oldapi.models.superplans;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DealTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001c\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\r¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/superplans/c;", "", "<init>", "()V", "", SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, "Ljava/lang/Integer;", "getPlanId", "()Ljava/lang/Integer;", "", "planName", "Ljava/lang/String;", "getPlanName", "()Ljava/lang/String;", "", DealTransformer.BASE_PRICE, "Ljava/lang/Double;", "getBasePrice", "()Ljava/lang/Double;", "finalPrice", "getFinalPrice", "discountDesc", "getDiscountDesc", "Lin/swiggy/android/tejas/oldapi/models/superplans/a;", "planSelectionCTA", "Lin/swiggy/android/tejas/oldapi/models/superplans/a;", "getPlanSelectionCTA", "()Lin/swiggy/android/tejas/oldapi/models/superplans/a;", "", "discountApplied", "Ljava/lang/Boolean;", "getDiscountApplied", "()Ljava/lang/Boolean;", "recommended", "getRecommended", "recommendedText", "getRecommendedText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c {

    @SerializedName(DealTransformer.BASE_PRICE)
    private final Double basePrice;

    @SerializedName("discountApplied")
    private final Boolean discountApplied;

    @SerializedName("discountDescription")
    private final String discountDesc;

    @SerializedName("finalPrice")
    private final Double finalPrice;

    @SerializedName(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID)
    private final Integer planId;

    @SerializedName("planName")
    private final String planName;

    @SerializedName("cta")
    private final a planSelectionCTA;

    @SerializedName("recommended")
    private final Boolean recommended;

    @SerializedName("recommendedText")
    private final String recommendedText;

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
