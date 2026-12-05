package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import in.swiggy.android.widget.rig.compose.factory.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.rig.compose.factory.a f73406a;
    public final p0 b;

    public g(in.swiggy.android.widget.rig.compose.factory.a aVar, p0 p0Var) {
        this.f73406a = aVar;
        this.b = p0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f73406a == gVar.f73406a && Intrinsics.e(this.b, gVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f73406a.hashCode() * 31;
        p0 p0Var = this.b;
        return iHashCode + (p0Var == null ? 0 : p0Var.hashCode());
    }

    public final String toString() {
        return "HorizontalRxDishRevampedToingItemHostActions(showDishDetails=" + this.f73406a + ", onPositiveQuantity=" + this.b + ")";
    }
}
