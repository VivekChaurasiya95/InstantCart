package in.swiggy.android.compose.search.result.overlays;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f37132a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f37133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f37134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f37135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f37136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f37137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f37138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f37139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f37140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f37141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f37142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f37143m;
    public final float n;
    public final boolean o;

    public s0(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, int i2) {
        this(f2, (i2 & 2) != 0 ? 1.0f : f3, (i2 & 4) != 0 ? 28.0f : f4, 30.8f, (i2 & 16) != 0 ? 1.0f : f5, (i2 & 32) != 0 ? 1.0f : f6, (i2 & 64) != 0 ? 1.0f : f7, 1.0f, (i2 & 256) != 0 ? 0.0f : f8, 1.0f, (i2 & 1024) != 0 ? 0.0f : f9, (i2 & Barcode.FORMAT_PDF417) != 0 ? 14.0f : f10, (i2 & 4096) != 0 ? 1.0f : f11, 1.0f, (i2 & 16384) != 0 ? true : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return androidx.compose.ui.unit.g.c(this.f37132a, s0Var.f37132a) && Float.compare(this.b, s0Var.b) == 0 && androidx.compose.ui.unit.g.c(this.f37133c, s0Var.f37133c) && androidx.compose.ui.unit.g.c(this.f37134d, s0Var.f37134d) && Float.compare(this.f37135e, s0Var.f37135e) == 0 && Float.compare(this.f37136f, s0Var.f37136f) == 0 && Float.compare(this.f37137g, s0Var.f37137g) == 0 && Float.compare(this.f37138h, s0Var.f37138h) == 0 && Float.compare(this.f37139i, s0Var.f37139i) == 0 && Float.compare(this.f37140j, s0Var.f37140j) == 0 && Float.compare(this.f37141k, s0Var.f37141k) == 0 && androidx.compose.ui.unit.g.c(this.f37142l, s0Var.f37142l) && Float.compare(this.f37143m, s0Var.f37143m) == 0 && Float.compare(this.n, s0Var.n) == 0 && this.o == s0Var.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + a1.c(this.n, a1.c(this.f37143m, a1.c(this.f37142l, a1.c(this.f37141k, a1.c(this.f37140j, a1.c(this.f37139i, a1.c(this.f37138h, a1.c(this.f37137g, a1.c(this.f37136f, a1.c(this.f37135e, a1.c(this.f37134d, a1.c(this.f37133c, a1.c(this.b, Float.hashCode(this.f37132a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f37132a);
        String strD2 = androidx.compose.ui.unit.g.d(this.f37133c);
        String strD3 = androidx.compose.ui.unit.g.d(this.f37134d);
        String strD4 = androidx.compose.ui.unit.g.d(this.f37142l);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("TriggerFrame(width=", strD, ", bodyAlpha=", this.b, ", mediaHeight=");
        androidx.compose.ui.unit.a.z(sbJ, strD2, ", mediaWidth=", strD3, ", mediaAlpha=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f37135e, ", mediaScale=", this.f37136f, ", textAlpha=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f37137g, ", textScale=", this.f37138h, ", nameAlpha=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f37139i, ", nameScale=", this.f37140j, ", collapsedFraction=");
        sbJ.append(this.f37141k);
        sbJ.append(", textGap=");
        sbJ.append(strD4);
        sbJ.append(", closeAlpha=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f37143m, ", closeScale=", this.n, ", expanded=");
        return defpackage.w.q(sbJ, this.o, ")");
    }

    public s0(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z) {
        this.f37132a = f2;
        this.b = f3;
        this.f37133c = f4;
        this.f37134d = f5;
        this.f37135e = f6;
        this.f37136f = f7;
        this.f37137g = f8;
        this.f37138h = f9;
        this.f37139i = f10;
        this.f37140j = f11;
        this.f37141k = f12;
        this.f37142l = f13;
        this.f37143m = f14;
        this.n = f15;
        this.o = z;
    }
}
