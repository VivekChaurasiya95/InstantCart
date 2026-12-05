package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f37091a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37092c;

    public n(o oVar, m mVar, boolean z) {
        this.f37091a = oVar;
        this.b = mVar;
        this.f37092c = z;
    }

    public static n a(n nVar, o oVar, m mVar, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            oVar = nVar.f37091a;
        }
        if ((i2 & 2) != 0) {
            mVar = nVar.b;
        }
        if ((i2 & 4) != 0) {
            z = nVar.f37092c;
        }
        nVar.getClass();
        oVar.getClass();
        return new n(oVar, mVar, z);
    }

    public final o b() {
        return this.f37091a;
    }

    public final m c() {
        return this.b;
    }

    public final boolean d() {
        return this.f37092c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f37091a, nVar.f37091a) && Intrinsics.e(this.b, nVar.b) && this.f37092c == nVar.f37092c;
    }

    public final int hashCode() {
        int iHashCode = this.f37091a.hashCode() * 31;
        m mVar = this.b;
        return Boolean.hashCode(this.f37092c) + ((iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchCategoriesState(header=");
        sb.append(this.f37091a);
        sb.append(", popup=");
        sb.append(this.b);
        sb.append(", isPopupVisible=");
        return defpackage.w.q(sb, this.f37092c, ")");
    }
}
