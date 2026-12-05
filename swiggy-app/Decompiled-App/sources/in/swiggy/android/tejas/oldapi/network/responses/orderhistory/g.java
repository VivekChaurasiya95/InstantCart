package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/g;", "", "", "name", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "quantity", "D", "c", "()D", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/b;", "itemComms", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/b;", "a", "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("item_comms")
    private final b itemComms;

    @NotNull
    private final String name;
    private final double quantity;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getItemComms() {
        return this.itemComms;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.name, gVar.name) && Double.compare(this.quantity, gVar.quantity) == 0 && Intrinsics.e(this.itemComms, gVar.itemComms);
    }

    public final int hashCode() {
        int iB = a1.b(this.quantity, this.name.hashCode() * 31, 31);
        b bVar = this.itemComms;
        return iB + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        String str = this.name;
        double d2 = this.quantity;
        b bVar = this.itemComms;
        StringBuilder sbL = k.l("OrderedItems(name=", str, d2, ", quantity=");
        sbL.append(", itemComms=");
        sbL.append(bVar);
        sbL.append(")");
        return sbL.toString();
    }
}
