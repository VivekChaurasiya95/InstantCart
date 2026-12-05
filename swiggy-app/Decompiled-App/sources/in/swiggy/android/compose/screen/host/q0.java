package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35425a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35432i;

    public q0(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f35425a = str;
        this.b = str2;
        this.f35426c = z;
        this.f35427d = z2;
        this.f35428e = z3;
        this.f35429f = z4;
        this.f35430g = z5;
        this.f35431h = z6;
        this.f35432i = z7;
    }

    public static q0 a(q0 q0Var, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2) {
        if ((i2 & 1) != 0) {
            str = q0Var.f35425a;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            str2 = q0Var.b;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            z = q0Var.f35426c;
        }
        boolean z8 = z;
        if ((i2 & 8) != 0) {
            z2 = q0Var.f35427d;
        }
        boolean z9 = z2;
        if ((i2 & 16) != 0) {
            z3 = q0Var.f35428e;
        }
        boolean z10 = z3;
        boolean z11 = (i2 & 32) != 0 ? q0Var.f35429f : z4;
        boolean z12 = (i2 & 64) != 0 ? q0Var.f35430g : z5;
        boolean z13 = (i2 & 128) != 0 ? q0Var.f35431h : z6;
        boolean z14 = (i2 & 256) != 0 ? q0Var.f35432i : z7;
        q0Var.getClass();
        return new q0(str3, str4, z8, z9, z10, z11, z12, z13, z14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.f35425a, q0Var.f35425a) && Intrinsics.e(this.b, q0Var.b) && this.f35426c == q0Var.f35426c && this.f35427d == q0Var.f35427d && this.f35428e == q0Var.f35428e && this.f35429f == q0Var.f35429f && this.f35430g == q0Var.f35430g && this.f35431h == q0Var.f35431h && this.f35432i == q0Var.f35432i;
    }

    public final int hashCode() {
        String str = this.f35425a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Boolean.hashCode(this.f35432i) + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f35426c), 31, this.f35427d), 31, this.f35428e), 31, this.f35429f), 31, this.f35430g), 31, this.f35431h);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CollectionToolbarUiState(title=", this.f35425a, ", subtitle=", this.b, ", isSearchVisible=");
        com.airbnb.lottie.compose.a.A(sbW, this.f35426c, ", isMastheadNavigationDark=", this.f35427d, ", mastheadUsesLightStatusBarIcons=");
        com.airbnb.lottie.compose.a.A(sbW, this.f35428e, ", hasHeaderContent=", this.f35429f, ", hasMasthead=");
        com.airbnb.lottie.compose.a.A(sbW, this.f35430g, ", isCollectionMasthead=", this.f35431h, ", backgroundLayoutUsesLightStatusBarIcons=");
        return defpackage.w.q(sbW, this.f35432i, ")");
    }
}
