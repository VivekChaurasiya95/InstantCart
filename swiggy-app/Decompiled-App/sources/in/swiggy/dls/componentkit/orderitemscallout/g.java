package in.swiggy.dls.componentkit.orderitemscallout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81439a;
    public final in.swiggy.android.dls.span.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81441d;

    public g(in.swiggy.android.dls.span.e eVar, in.swiggy.android.dls.span.e eVar2, in.swiggy.android.dls.span.e eVar3, boolean z) {
        this.f81439a = eVar;
        this.b = eVar2;
        this.f81440c = eVar3;
        this.f81441d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f81439a, gVar.f81439a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f81440c, gVar.f81440c) && this.f81441d == gVar.f81441d;
    }

    public final int hashCode() {
        in.swiggy.android.dls.span.e eVar = this.f81439a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        in.swiggy.android.dls.span.e eVar2 = this.b;
        int iHashCode2 = (iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.span.e eVar3 = this.f81440c;
        return Boolean.hashCode(this.f81441d) + ((iHashCode2 + (eVar3 != null ? eVar3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OrderItemsSummaryData(label=" + this.f81439a + ", value=" + this.b + ", description=" + this.f81440c + ", showDivider=" + this.f81441d + ")";
    }
}
