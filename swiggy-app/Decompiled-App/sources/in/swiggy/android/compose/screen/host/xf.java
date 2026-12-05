package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35914a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35917e;

    public xf(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        this.f35914a = z;
        this.b = z2;
        this.f35915c = z3;
        this.f35916d = z4;
        this.f35917e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf)) {
            return false;
        }
        xf xfVar = (xf) obj;
        return this.f35914a == xfVar.f35914a && this.b == xfVar.b && this.f35915c == xfVar.f35915c && this.f35916d == xfVar.f35916d && Intrinsics.e(this.f35917e, xfVar.f35917e);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f35914a) * 31, 31, this.b), 31, this.f35915c), 31, this.f35916d);
        String str = this.f35917e;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("MenuStickyToolbarState(isVisible=", ", isSearchExpanded=", ", isTimerVisible=", this.f35914a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f35915c, ", areFiltersVisible=", this.f35916d, ", categoryTitle=");
        return androidx.camera.camera2.internal.l.v(sbQ, this.f35917e, ")");
    }

    public /* synthetic */ xf() {
        this(false, false, false, false, null);
    }
}
