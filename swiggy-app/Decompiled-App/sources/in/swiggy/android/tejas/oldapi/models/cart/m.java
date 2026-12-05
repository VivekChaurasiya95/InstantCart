package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/m;", "", "", "collapsedMessage", "Ljava/lang/String;", "getCollapsedMessage", "()Ljava/lang/String;", "expandedMessage", "getExpandedMessage", "", "totalDiscount", "D", "a", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName("collapsed_message")
    private final String collapsedMessage = null;

    @SerializedName("expanded_message")
    private final String expandedMessage = null;

    @SerializedName("total_discount")
    private final double totalDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getTotalDiscount() {
        return this.totalDiscount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.collapsedMessage, mVar.collapsedMessage) && Intrinsics.e(this.expandedMessage, mVar.expandedMessage) && Double.compare(this.totalDiscount, mVar.totalDiscount) == 0;
    }

    public final int hashCode() {
        String str = this.collapsedMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expandedMessage;
        return Double.hashCode(this.totalDiscount) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.collapsedMessage;
        String str2 = this.expandedMessage;
        return com.airbnb.lottie.compose.a.p(defpackage.w.w("CollapsedCartSavingsData(collapsedMessage=", str, ", expandedMessage=", str2, ", totalDiscount="), this.totalDiscount, ")");
    }
}
