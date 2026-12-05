package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5925a;
    public final androidx.compose.ui.text.b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.text.b1 f5936m;

    /* JADX WARN: Illegal instructions before constructor call */
    public r5(androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.text.b1 b1Var2, androidx.compose.ui.text.b1 b1Var3, androidx.compose.ui.text.b1 b1Var4, androidx.compose.ui.text.b1 b1Var5, androidx.compose.ui.text.b1 b1Var6, androidx.compose.ui.text.b1 b1Var7, androidx.compose.ui.text.b1 b1Var8, androidx.compose.ui.text.b1 b1Var9, androidx.compose.ui.text.b1 b1Var10, androidx.compose.ui.text.b1 b1Var11, int i2) {
        androidx.compose.ui.text.b1 b1VarB;
        androidx.compose.ui.text.b1 b1VarB2;
        androidx.compose.ui.text.b1 b1VarB3;
        androidx.compose.ui.text.b1 b1VarB4;
        androidx.compose.ui.text.b1 b1VarB5;
        androidx.compose.ui.text.b1 b1VarB6;
        androidx.compose.ui.text.b1 b1VarB7;
        androidx.compose.ui.text.b1 b1VarB8;
        androidx.compose.ui.text.b1 b1VarB9;
        androidx.compose.ui.text.b1 b1VarB10;
        androidx.compose.ui.text.b1 b1VarB11;
        if ((i2 & 2) != 0) {
            androidx.compose.ui.text.b1 b1Var12 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.f8452f;
            b1VarB = androidx.compose.ui.text.b1.b(b1Var12, 0L, com.google.android.gms.dynamite.f.o0(96), tVar, null, com.google.android.gms.dynamite.f.n0(-1.5d), 0, com.google.android.gms.dynamite.f.o0(112), null, null, 16646009);
        } else {
            b1VarB = b1Var;
        }
        if ((i2 & 4) != 0) {
            androidx.compose.ui.text.b1 b1Var13 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.f8452f;
            b1VarB2 = androidx.compose.ui.text.b1.b(b1Var13, 0L, com.google.android.gms.dynamite.f.o0(60), tVar2, null, com.google.android.gms.dynamite.f.n0(-0.5d), 0, com.google.android.gms.dynamite.f.o0(72), null, null, 16646009);
        } else {
            b1VarB2 = b1Var2;
        }
        if ((i2 & 8) != 0) {
            androidx.compose.ui.text.b1 b1Var14 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar3 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB3 = androidx.compose.ui.text.b1.b(b1Var14, 0L, com.google.android.gms.dynamite.f.o0(48), tVar3, null, com.google.android.gms.dynamite.f.o0(0), 0, com.google.android.gms.dynamite.f.o0(56), null, null, 16646009);
        } else {
            b1VarB3 = b1Var3;
        }
        if ((i2 & 16) != 0) {
            androidx.compose.ui.text.b1 b1Var15 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar4 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB4 = androidx.compose.ui.text.b1.b(b1Var15, 0L, com.google.android.gms.dynamite.f.o0(34), tVar4, null, com.google.android.gms.dynamite.f.n0(0.25d), 0, com.google.android.gms.dynamite.f.o0(36), null, null, 16646009);
        } else {
            b1VarB4 = b1Var4;
        }
        if ((i2 & 32) != 0) {
            androidx.compose.ui.text.b1 b1Var16 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar5 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB5 = androidx.compose.ui.text.b1.b(b1Var16, 0L, com.google.android.gms.dynamite.f.o0(24), tVar5, null, com.google.android.gms.dynamite.f.o0(0), 0, com.google.android.gms.dynamite.f.o0(24), null, null, 16646009);
        } else {
            b1VarB5 = b1Var5;
        }
        if ((i2 & 64) != 0) {
            androidx.compose.ui.text.b1 b1Var17 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar6 = androidx.compose.ui.text.font.t.f8454h;
            b1VarB6 = androidx.compose.ui.text.b1.b(b1Var17, 0L, com.google.android.gms.dynamite.f.o0(20), tVar6, null, com.google.android.gms.dynamite.f.n0(0.15d), 0, com.google.android.gms.dynamite.f.o0(24), null, null, 16646009);
        } else {
            b1VarB6 = b1Var6;
        }
        if ((i2 & 128) != 0) {
            androidx.compose.ui.text.b1 b1Var18 = s5.f5978a;
            androidx.compose.ui.text.font.t tVar7 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB7 = androidx.compose.ui.text.b1.b(b1Var18, 0L, com.google.android.gms.dynamite.f.o0(16), tVar7, null, com.google.android.gms.dynamite.f.n0(0.15d), 0, com.google.android.gms.dynamite.f.o0(24), null, null, 16646009);
        } else {
            b1VarB7 = b1Var7;
        }
        androidx.compose.ui.text.b1 b1Var19 = s5.f5978a;
        androidx.compose.ui.text.font.t tVar8 = androidx.compose.ui.text.font.t.f8454h;
        androidx.compose.ui.text.b1 b1VarB12 = androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(14), tVar8, null, com.google.android.gms.dynamite.f.n0(0.1d), 0, com.google.android.gms.dynamite.f.o0(24), null, null, 16646009);
        if ((i2 & 512) != 0) {
            androidx.compose.ui.text.font.t tVar9 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB8 = androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(16), tVar9, null, com.google.android.gms.dynamite.f.n0(0.5d), 0, com.google.android.gms.dynamite.f.o0(24), null, null, 16646009);
        } else {
            b1VarB8 = b1Var8;
        }
        if ((i2 & 1024) != 0) {
            androidx.compose.ui.text.font.t tVar10 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB9 = androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(14), tVar10, null, com.google.android.gms.dynamite.f.n0(0.25d), 0, com.google.android.gms.dynamite.f.o0(20), null, null, 16646009);
        } else {
            b1VarB9 = b1Var9;
        }
        if ((i2 & Barcode.FORMAT_PDF417) != 0) {
            b1VarB10 = androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(14), tVar8, null, com.google.android.gms.dynamite.f.n0(1.25d), 0, com.google.android.gms.dynamite.f.o0(16), null, null, 16646009);
        } else {
            b1VarB10 = b1Var10;
        }
        if ((i2 & 4096) != 0) {
            androidx.compose.ui.text.font.t tVar11 = androidx.compose.ui.text.font.t.f8453g;
            b1VarB11 = androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(12), tVar11, null, com.google.android.gms.dynamite.f.n0(0.4d), 0, com.google.android.gms.dynamite.f.o0(16), null, null, 16646009);
        } else {
            b1VarB11 = b1Var11;
        }
        androidx.compose.ui.text.font.t tVar12 = androidx.compose.ui.text.font.t.f8453g;
        this(s5.a(b1VarB), s5.a(b1VarB2), s5.a(b1VarB3), s5.a(b1VarB4), s5.a(b1VarB5), s5.a(b1VarB6), s5.a(b1VarB7), s5.a(b1VarB12), s5.a(b1VarB8), s5.a(b1VarB9), s5.a(b1VarB10), s5.a(b1VarB11), s5.a(androidx.compose.ui.text.b1.b(b1Var19, 0L, com.google.android.gms.dynamite.f.o0(10), tVar12, null, com.google.android.gms.dynamite.f.n0(1.5d), 0, com.google.android.gms.dynamite.f.o0(16), null, null, 16646009)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) obj;
        return Intrinsics.e(this.f5925a, r5Var.f5925a) && Intrinsics.e(this.b, r5Var.b) && Intrinsics.e(this.f5926c, r5Var.f5926c) && Intrinsics.e(this.f5927d, r5Var.f5927d) && Intrinsics.e(this.f5928e, r5Var.f5928e) && Intrinsics.e(this.f5929f, r5Var.f5929f) && Intrinsics.e(this.f5930g, r5Var.f5930g) && Intrinsics.e(this.f5931h, r5Var.f5931h) && Intrinsics.e(this.f5932i, r5Var.f5932i) && Intrinsics.e(this.f5933j, r5Var.f5933j) && Intrinsics.e(this.f5934k, r5Var.f5934k) && Intrinsics.e(this.f5935l, r5Var.f5935l) && Intrinsics.e(this.f5936m, r5Var.f5936m);
    }

    public final int hashCode() {
        return this.f5936m.hashCode() + androidx.appcompat.widget.a1.f(this.f5935l, androidx.appcompat.widget.a1.f(this.f5934k, androidx.appcompat.widget.a1.f(this.f5933j, androidx.appcompat.widget.a1.f(this.f5932i, androidx.appcompat.widget.a1.f(this.f5931h, androidx.appcompat.widget.a1.f(this.f5930g, androidx.appcompat.widget.a1.f(this.f5929f, androidx.appcompat.widget.a1.f(this.f5928e, androidx.appcompat.widget.a1.f(this.f5927d, androidx.appcompat.widget.a1.f(this.f5926c, androidx.appcompat.widget.a1.f(this.b, this.f5925a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Typography(h1=" + this.f5925a + ", h2=" + this.b + ", h3=" + this.f5926c + ", h4=" + this.f5927d + ", h5=" + this.f5928e + ", h6=" + this.f5929f + ", subtitle1=" + this.f5930g + ", subtitle2=" + this.f5931h + ", body1=" + this.f5932i + ", body2=" + this.f5933j + ", button=" + this.f5934k + ", caption=" + this.f5935l + ", overline=" + this.f5936m + ')';
    }

    public r5(androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.text.b1 b1Var2, androidx.compose.ui.text.b1 b1Var3, androidx.compose.ui.text.b1 b1Var4, androidx.compose.ui.text.b1 b1Var5, androidx.compose.ui.text.b1 b1Var6, androidx.compose.ui.text.b1 b1Var7, androidx.compose.ui.text.b1 b1Var8, androidx.compose.ui.text.b1 b1Var9, androidx.compose.ui.text.b1 b1Var10, androidx.compose.ui.text.b1 b1Var11, androidx.compose.ui.text.b1 b1Var12, androidx.compose.ui.text.b1 b1Var13) {
        this.f5925a = b1Var;
        this.b = b1Var2;
        this.f5926c = b1Var3;
        this.f5927d = b1Var4;
        this.f5928e = b1Var5;
        this.f5929f = b1Var6;
        this.f5930g = b1Var7;
        this.f5931h = b1Var8;
        this.f5932i = b1Var9;
        this.f5933j = b1Var10;
        this.f5934k = b1Var11;
        this.f5935l = b1Var12;
        this.f5936m = b1Var13;
    }
}
