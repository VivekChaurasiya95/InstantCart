package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81873a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f81874c;

    public g0(String str, Long l2, in.swiggy.android.dls.a aVar) {
        this.f81873a = str;
        this.b = l2;
        this.f81874c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f81873a, g0Var.f81873a) && this.b.equals(g0Var.b) && this.f81874c.equals(g0Var.f81874c);
    }

    public final int hashCode() {
        String str = this.f81873a;
        int iHashCode = str == null ? 0 : str.hashCode();
        return this.f81874c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "TooltipInfo(tooltipText=" + this.f81873a + ", tooltipDuration=" + this.b + ", componentAccessibilityInfo=" + this.f81874c + ")";
    }
}
