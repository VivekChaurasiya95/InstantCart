package in.swiggy.dls.componentkit.orderitemscallout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81438a;
    public final in.swiggy.android.dls.span.e b;

    public f(in.swiggy.android.dls.span.e eVar, in.swiggy.android.dls.span.e eVar2) {
        this.f81438a = eVar;
        this.b = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f81438a == fVar.f81438a && Intrinsics.e(this.b, fVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f81438a.hashCode() * 31;
        in.swiggy.android.dls.span.e eVar = this.b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "OrderItemsHeaderData(title=" + this.f81438a + ", subtitle=" + this.b + ")";
    }
}
