package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56118a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f56119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f56120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56121e;

    public x0(String str, float f2, Integer num, long j2, boolean z) {
        this.f56118a = str;
        this.b = f2;
        this.f56119c = num;
        this.f56120d = j2;
        this.f56121e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f56118a.equals(x0Var.f56118a) && Float.compare(this.b, x0Var.b) == 0 && Intrinsics.e(this.f56119c, x0Var.f56119c) && this.f56120d == x0Var.f56120d && this.f56121e == x0Var.f56121e;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.b, this.f56118a.hashCode() * 31, 31);
        Integer num = this.f56119c;
        return Boolean.hashCode(this.f56121e) + androidx.camera.camera2.internal.l.c((iC + (num == null ? 0 : num.hashCode())) * 961, 31, this.f56120d);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("ShowToast(message=", this.f56118a, ", bottomSpacing=", this.b, ", lhsIcon=");
        sbJ.append(this.f56119c);
        sbJ.append(", rhsIcon=null, duration=");
        sbJ.append(this.f56120d);
        return com.airbnb.lottie.compose.a.q(sbJ, ", wrapText=", this.f56121e, ")");
    }
}
