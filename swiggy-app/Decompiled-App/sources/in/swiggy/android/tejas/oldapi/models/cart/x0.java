package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/x0;", "", "<init>", "()V", "", SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "", "name", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "total", "Ljava/lang/Double;", "getTotal", "()Ljava/lang/Double;", "subTotal", "getSubTotal", "finalPrice", "getFinalPrice", "", "discountApplied", "Ljava/lang/Boolean;", "getDiscountApplied", "()Ljava/lang/Boolean;", "superSavingsMsg", "getSuperSavingsMsg", "superVersion", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class x0 {

    @SerializedName("discount_applied")
    private final Boolean discountApplied = Boolean.FALSE;

    @SerializedName("final_price")
    private final Double finalPrice;

    @SerializedName("name")
    private final String name;

    @SerializedName("plan_id")
    private final Long planId;

    @SerializedName("sub_total")
    private final Double subTotal;

    @SerializedName("super_saving_message")
    private final String superSavingsMsg;

    @SerializedName("super_version")
    private final String superVersion;

    @SerializedName("total")
    private final Double total;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSuperVersion() {
        return this.superVersion;
    }
}
