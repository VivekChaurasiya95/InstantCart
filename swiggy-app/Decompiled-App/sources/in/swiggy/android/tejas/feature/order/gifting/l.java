package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/l;", "", "Lin/swiggy/android/tejas/feature/order/gifting/k;", "priceTotal", "Lin/swiggy/android/tejas/feature/order/gifting/k;", "b", "()Lin/swiggy/android/tejas/feature/order/gifting/k;", "", "Lin/swiggy/android/tejas/feature/order/gifting/d;", "feePrices", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/order/gifting/g;", "optinCharges", "getOptinCharges", "Lin/swiggy/android/tejas/feature/order/gifting/f;", "offerResponse", "Lin/swiggy/android/tejas/feature/order/gifting/f;", "getOfferResponse", "()Lin/swiggy/android/tejas/feature/order/gifting/f;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("price_total")
    private final k priceTotal = null;

    @SerializedName("fee_prices")
    private final List<d> feePrices = null;

    @SerializedName("optin_charges")
    private final List<g> optinCharges = null;

    @SerializedName("offer_response")
    private final f offerResponse = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getFeePrices() {
        return this.feePrices;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final k getPriceTotal() {
        return this.priceTotal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.priceTotal, lVar.priceTotal) && Intrinsics.e(this.feePrices, lVar.feePrices) && Intrinsics.e(this.optinCharges, lVar.optinCharges) && Intrinsics.e(this.offerResponse, lVar.offerResponse);
    }

    public final int hashCode() {
        k kVar = this.priceTotal;
        int iHashCode = (kVar == null ? 0 : kVar.hashCode()) * 31;
        List<d> list = this.feePrices;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<g> list2 = this.optinCharges;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        f fVar = this.offerResponse;
        return iHashCode3 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "PricingInfo(priceTotal=" + this.priceTotal + ", feePrices=" + this.feePrices + ", optinCharges=" + this.optinCharges + ", offerResponse=" + this.offerResponse + ")";
    }
}
