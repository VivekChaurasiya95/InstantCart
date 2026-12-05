package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/m;", "", "", "marketplaceId", "Ljava/lang/String;", "getMarketplaceId", "()Ljava/lang/String;", "businesslineId", "getBusinesslineId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName("marketplace_id")
    private final String marketplaceId = null;

    @SerializedName("businessline_id")
    private final String businesslineId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.marketplaceId, mVar.marketplaceId) && Intrinsics.e(this.businesslineId, mVar.businesslineId);
    }

    public final int hashCode() {
        String str = this.marketplaceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.businesslineId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("TenancyInfo(marketplaceId=", this.marketplaceId, ", businesslineId=", this.businesslineId, ")");
    }
}
