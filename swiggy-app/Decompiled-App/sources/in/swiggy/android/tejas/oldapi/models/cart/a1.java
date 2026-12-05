package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/a1;", "", "", "", "upiIntentList", "Ljava/util/List;", "getUpiIntentList", "()Ljava/util/List;", "", "credPayEligible", "Z", "getCredPayEligible", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a1 {

    @SerializedName("credPayEligible")
    private final boolean credPayEligible;

    @SerializedName("upiIntentList")
    @NotNull
    private final List<String> upiIntentList;

    public a1(List list, boolean z) {
        list.getClass();
        this.upiIntentList = list;
        this.credPayEligible = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.upiIntentList, a1Var.upiIntentList) && this.credPayEligible == a1Var.credPayEligible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.credPayEligible) + (this.upiIntentList.hashCode() * 31);
    }

    public final String toString() {
        return "SavedPaymentInstruments(upiIntentList=" + this.upiIntentList + ", credPayEligible=" + this.credPayEligible + ")";
    }

    public a1() {
        this(EmptyList.f87280a, false);
    }
}
