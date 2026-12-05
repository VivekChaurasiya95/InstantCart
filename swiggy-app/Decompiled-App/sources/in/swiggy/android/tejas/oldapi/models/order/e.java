package in.swiggy.android.tejas.oldapi.models.order;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final double quantity;

    @NotNull
    private final String title;

    public e(String str, double d2) {
        str.getClass();
        this.title = str;
        this.quantity = d2;
    }

    public final double a() {
        return this.quantity;
    }

    public final String b() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.title, eVar.title) && Double.compare(this.quantity, eVar.quantity) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.quantity) + (this.title.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbL = com.appsflyer.internal.k.l("GiftingOrderItem(title=", this.title, this.quantity, ", quantity=");
        sbL.append(")");
        return sbL.toString();
    }
}
