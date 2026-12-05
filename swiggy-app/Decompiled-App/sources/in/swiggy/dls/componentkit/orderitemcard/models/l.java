package in.swiggy.dls.componentkit.orderitemcard.models;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81398a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f81399c;

    public l(String str, double d2, i iVar) {
        str.getClass();
        this.f81398a = str;
        this.b = d2;
        this.f81399c = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f81398a, lVar.f81398a) && Double.compare(this.b, lVar.b) == 0 && Intrinsics.e(this.f81399c, lVar.f81399c);
    }

    public final int hashCode() {
        int iB = a1.b(this.b, this.f81398a.hashCode() * 31, 31);
        i iVar = this.f81399c;
        return iB + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbL = com.appsflyer.internal.k.l("OrderItemModel(name=", this.f81398a, this.b, ", quantity=");
        sbL.append(", itemComms=");
        sbL.append(this.f81399c);
        sbL.append(")");
        return sbL.toString();
    }
}
