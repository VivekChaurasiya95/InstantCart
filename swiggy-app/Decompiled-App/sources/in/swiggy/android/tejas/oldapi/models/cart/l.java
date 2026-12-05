package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/l;", "", "", "totalDeliveryCount", "I", "getTotalDeliveryCount", "()I", "Lin/swiggy/android/tejas/oldapi/models/cart/j;", "collapsedCartDiscountData", "Lin/swiggy/android/tejas/oldapi/models/cart/j;", "a", "()Lin/swiggy/android/tejas/oldapi/models/cart/j;", "Lin/swiggy/android/tejas/oldapi/models/cart/k;", "errorData", "Lin/swiggy/android/tejas/oldapi/models/cart/k;", "getErrorData", "()Lin/swiggy/android/tejas/oldapi/models/cart/k;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("total_delivery_count")
    private final int totalDeliveryCount = 0;

    @SerializedName("collapsed_cart_discount_data")
    private final j collapsedCartDiscountData = null;

    @SerializedName("error_data")
    private final k errorData = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getCollapsedCartDiscountData() {
        return this.collapsedCartDiscountData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.totalDeliveryCount == lVar.totalDeliveryCount && Intrinsics.e(this.collapsedCartDiscountData, lVar.collapsedCartDiscountData) && Intrinsics.e(this.errorData, lVar.errorData);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.totalDeliveryCount) * 31;
        j jVar = this.collapsedCartDiscountData;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        k kVar = this.errorData;
        return iHashCode2 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "CollapsedCartPresentationalData(totalDeliveryCount=" + this.totalDeliveryCount + ", collapsedCartDiscountData=" + this.collapsedCartDiscountData + ", errorData=" + this.errorData + ")";
    }
}
