package in.swiggy.android.nux.onboarding;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60884a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f60886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f60887e;

    public /* synthetic */ n(int i2, boolean z, boolean z2) {
        this(z, z2, (i2 & 4) == 0, (i2 & 8) != 0, (i2 & 16) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f60884a == nVar.f60884a && this.b == nVar.b && this.f60885c == nVar.f60885c && this.f60886d == nVar.f60886d && this.f60887e == nVar.f60887e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f60887e) + defpackage.w.c(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f60884a) * 31, 31, this.b), 31, this.f60885c), 31, this.f60886d);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("LaunchLocationSearchV2(isSignupFlow=", ", showSettingsPopup=", ", showPermissionRationale=", this.f60884a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f60885c, ", showBackButton=", this.f60886d, ", requestLocationOnInit=");
        return defpackage.w.q(sbQ, this.f60887e, ")");
    }

    public n(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f60884a = z;
        this.b = z2;
        this.f60885c = z3;
        this.f60886d = z4;
        this.f60887e = z5;
    }
}
