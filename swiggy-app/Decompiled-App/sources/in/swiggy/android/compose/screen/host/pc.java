package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35382a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35388h;

    public /* synthetic */ pc(String str, int i2, boolean z, boolean z2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, false, false, "", (i2 & 32) != 0 ? null : str, 0, false);
    }

    public static pc a(pc pcVar, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, int i2, boolean z5, int i3) {
        if ((i3 & 1) != 0) {
            z = pcVar.f35382a;
        }
        boolean z6 = z;
        if ((i3 & 2) != 0) {
            z2 = pcVar.b;
        }
        boolean z7 = z2;
        if ((i3 & 4) != 0) {
            z3 = pcVar.f35383c;
        }
        boolean z8 = z3;
        if ((i3 & 8) != 0) {
            z4 = pcVar.f35384d;
        }
        boolean z9 = z4;
        if ((i3 & 16) != 0) {
            str = pcVar.f35385e;
        }
        String str3 = str;
        if ((i3 & 32) != 0) {
            str2 = pcVar.f35386f;
        }
        String str4 = str2;
        int i4 = (i3 & 64) != 0 ? pcVar.f35387g : i2;
        boolean z10 = (i3 & 128) != 0 ? pcVar.f35388h : z5;
        pcVar.getClass();
        str3.getClass();
        return new pc(z6, z7, z8, z9, str3, str4, i4, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc)) {
            return false;
        }
        pc pcVar = (pc) obj;
        return this.f35382a == pcVar.f35382a && this.b == pcVar.b && this.f35383c == pcVar.f35383c && this.f35384d == pcVar.f35384d && Intrinsics.e(this.f35385e, pcVar.f35385e) && Intrinsics.e(this.f35386f, pcVar.f35386f) && this.f35387g == pcVar.f35387g && this.f35388h == pcVar.f35388h;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f35382a) * 31, 31, this.b), 31, this.f35383c), 31, this.f35384d), 31, this.f35385e);
        String str = this.f35386f;
        return Boolean.hashCode(this.f35388h) + androidx.camera.camera2.internal.l.b(this.f35387g, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("MenuGroupOrderUiState(isEligible=", ", showStickyInvite=", ", isActive=", this.f35382a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f35383c, ", isHost=", this.f35384d, ", title=");
        androidx.compose.ui.unit.a.z(sbQ, this.f35385e, ", groupCartId=", this.f35386f, ", itemCount=");
        sbQ.append(this.f35387g);
        sbQ.append(", showFtue=");
        sbQ.append(this.f35388h);
        sbQ.append(")");
        return sbQ.toString();
    }

    public pc(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, int i2, boolean z5) {
        this.f35382a = z;
        this.b = z2;
        this.f35383c = z3;
        this.f35384d = z4;
        this.f35385e = str;
        this.f35386f = str2;
        this.f35387g = i2;
        this.f35388h = z5;
    }
}
