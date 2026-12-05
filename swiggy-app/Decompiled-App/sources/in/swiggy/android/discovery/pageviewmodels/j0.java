package in.swiggy.android.discovery.pageviewmodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42240a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mvvm.base.a f42241c;

    public j0(int i2, Integer num, in.swiggy.android.mvvm.base.a aVar) {
        this.f42240a = i2;
        this.b = num;
        this.f42241c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f42240a == j0Var.f42240a && Intrinsics.e(this.b, j0Var.b) && this.f42241c.equals(j0Var.f42241c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f42240a) * 31;
        Integer num = this.b;
        return this.f42241c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "StickyLayoutDetails(position=" + this.f42240a + ", tag=" + this.b + ", viewmodel=" + this.f42241c + ")";
    }
}
