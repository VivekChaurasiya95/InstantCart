package in.swiggy.android.tejas.oldapi.models.cart.detip;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/e;", "", "", "amount", "D", "getAmount", "()D", "", "preSelected", "Z", "getPreSelected", "()Z", "mostTipped", "getMostTipped", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("amount")
    private final double amount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("preSelected")
    private final boolean preSelected = false;

    @SerializedName("mostTipped")
    private final boolean mostTipped = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Double.compare(this.amount, eVar.amount) == 0 && this.preSelected == eVar.preSelected && this.mostTipped == eVar.mostTipped;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.mostTipped) + w.c(Double.hashCode(this.amount) * 31, 31, this.preSelected);
    }

    public final String toString() {
        double d2 = this.amount;
        boolean z = this.preSelected;
        boolean z2 = this.mostTipped;
        StringBuilder sb = new StringBuilder("DETipOptionData(amount=");
        sb.append(d2);
        sb.append(", preSelected=");
        sb.append(z);
        return com.airbnb.lottie.compose.a.q(sb, ", mostTipped=", z2, ")");
    }
}
