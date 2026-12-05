package in.swiggy.dls.componentkit.orderitemscallout;

import in.swiggy.android.dls.compose.superbutton.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81437a;
    public final y b;

    public e(in.swiggy.android.dls.span.e eVar, y yVar) {
        this.f81437a = eVar;
        this.b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81437a, eVar.f81437a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        in.swiggy.android.dls.span.e eVar = this.f81437a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        y yVar = this.b;
        return iHashCode + (yVar != null ? yVar.hashCode() : 0);
    }

    public final String toString() {
        return "OrderItemsFooterData(message=" + this.f81437a + ", buttonDataModel=" + this.b + ")";
    }
}
