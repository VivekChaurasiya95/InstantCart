package in.swiggy.android.tejas.im.activatePass;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/g;", "", "", "spinId", "Ljava/lang/String;", "getSpinId", "()Ljava/lang/String;", "", "price", "D", "a", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("pass_price")
    private final double price;

    @SerializedName("spin_id")
    @NotNull
    private final String spinId;

    public g(String str, double d2) {
        this.spinId = str;
        this.price = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.spinId, gVar.spinId) && Double.compare(this.price, gVar.price) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.price) + (this.spinId.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbL = k.l("PassItem(spinId=", this.spinId, this.price, ", price=");
        sbL.append(")");
        return sbL.toString();
    }
}
