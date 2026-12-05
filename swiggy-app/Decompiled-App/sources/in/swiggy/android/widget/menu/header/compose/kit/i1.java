package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75542a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75547g;

    public i1(String str, boolean z, boolean z2, String str2, boolean z3, String str3, String str4) {
        str2.getClass();
        this.f75542a = str;
        this.b = z;
        this.f75543c = z2;
        this.f75544d = str2;
        this.f75545e = z3;
        this.f75546f = str3;
        this.f75547g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f75542a.equals(i1Var.f75542a) && this.b == i1Var.b && this.f75543c == i1Var.f75543c && Intrinsics.e(this.f75544d, i1Var.f75544d) && this.f75545e == i1Var.f75545e && this.f75546f.equals(i1Var.f75546f) && this.f75547g.equals(i1Var.f75547g);
    }

    public final int hashCode() {
        return this.f75547g.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.c(defpackage.w.c(this.f75542a.hashCode() * 31, 31, this.b), 31, this.f75543c), 31, this.f75544d), 31, this.f75545e), 31, this.f75546f);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuHeaderPocketHeroUiData(animationUrl=", this.f75542a, ", showAnimation=", this.b, ", showCallout=");
        androidx.compose.ui.unit.a.B(sbR, this.f75543c, ", calloutText=", this.f75544d, ", useInverseColors=");
        androidx.compose.ui.unit.a.B(sbR, this.f75545e, ", animationEntityId=", this.f75546f, ", animationEntityType=");
        return androidx.camera.camera2.internal.l.v(sbR, this.f75547g, ")");
    }
}
