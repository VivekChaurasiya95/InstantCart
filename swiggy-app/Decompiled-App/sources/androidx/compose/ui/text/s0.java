package androidx.compose.ui.text;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.style.n f8633a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.font.t f8634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.p f8635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.text.font.q f8636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.font.i f8637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.style.a f8640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.ui.text.style.o f8641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.text.intl.b f8642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f8643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.text.style.k f8644m;
    public final androidx.compose.ui.graphics.y0 n;
    public final g0 o;
    public final androidx.compose.ui.graphics.drawscope.e p;

    public s0(long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.i iVar, String str, long j4, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.o oVar, androidx.compose.ui.text.intl.b bVar, long j5, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.y0 y0Var, int i2) {
        this((i2 & 1) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j2, (i2 & 2) != 0 ? androidx.compose.ui.unit.o.f8739c : j3, (i2 & 4) != 0 ? null : tVar, (i2 & 8) != 0 ? null : pVar, (i2 & 16) != 0 ? null : qVar, (i2 & 32) != 0 ? null : iVar, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? androidx.compose.ui.unit.o.f8739c : j4, (i2 & 256) != 0 ? null : aVar, (i2 & 512) != 0 ? null : oVar, (i2 & 1024) != 0 ? null : bVar, (i2 & Barcode.FORMAT_PDF417) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j5, (i2 & 4096) != 0 ? null : kVar, (i2 & 8192) != 0 ? null : y0Var, (g0) null, (androidx.compose.ui.graphics.drawscope.e) null);
    }

    public static s0 a(s0 s0Var, long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.i iVar, long j4, androidx.compose.ui.text.style.k kVar, int i2) {
        androidx.compose.ui.text.style.n cVar;
        long jB = (i2 & 1) != 0 ? s0Var.f8633a.b() : j2;
        long j5 = (i2 & 2) != 0 ? s0Var.b : j3;
        androidx.compose.ui.text.font.t tVar2 = (i2 & 4) != 0 ? s0Var.f8634c : tVar;
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
        androidx.compose.ui.text.font.i iVar2 = (i2 & 32) != 0 ? s0Var.f8637f : iVar;
        String str = s0Var.f8638g;
        long j6 = (i2 & 128) != 0 ? s0Var.f8639h : j4;
        androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
        androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
        long j7 = s0Var.f8643l;
        androidx.compose.ui.text.style.k kVar2 = (i2 & 4096) != 0 ? s0Var.f8644m : kVar;
        androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
        g0 g0Var = s0Var.o;
        androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
        androidx.compose.ui.text.style.n nVar = s0Var.f8633a;
        if (androidx.compose.ui.graphics.a0.d(jB, nVar.b())) {
            cVar = nVar;
        } else {
            cVar = jB != 16 ? new androidx.compose.ui.text.style.c(jB) : androidx.compose.ui.text.style.m.f8664a;
        }
        return new s0(cVar, j5, tVar2, pVar, qVar, iVar2, str, j6, aVar, oVar, bVar, j7, kVar2, y0Var, g0Var, eVar);
    }

    public final boolean b(s0 s0Var) {
        if (this == s0Var) {
            return true;
        }
        return androidx.compose.ui.unit.o.a(this.b, s0Var.b) && Intrinsics.e(this.f8634c, s0Var.f8634c) && Intrinsics.e(this.f8635d, s0Var.f8635d) && Intrinsics.e(this.f8636e, s0Var.f8636e) && Intrinsics.e(this.f8637f, s0Var.f8637f) && Intrinsics.e(this.f8638g, s0Var.f8638g) && androidx.compose.ui.unit.o.a(this.f8639h, s0Var.f8639h) && Intrinsics.e(this.f8640i, s0Var.f8640i) && Intrinsics.e(this.f8641j, s0Var.f8641j) && Intrinsics.e(this.f8642k, s0Var.f8642k) && androidx.compose.ui.graphics.a0.d(this.f8643l, s0Var.f8643l) && Intrinsics.e(this.o, s0Var.o);
    }

    public final boolean c(s0 s0Var) {
        return Intrinsics.e(this.f8633a, s0Var.f8633a) && Intrinsics.e(this.f8644m, s0Var.f8644m) && Intrinsics.e(this.n, s0Var.n) && Intrinsics.e(this.p, s0Var.p);
    }

    public final s0 d(s0 s0Var) {
        if (s0Var == null) {
            return this;
        }
        androidx.compose.ui.text.style.n nVar = s0Var.f8633a;
        return t0.a(this, nVar.b(), nVar.c(), nVar.a(), s0Var.b, s0Var.f8634c, s0Var.f8635d, s0Var.f8636e, s0Var.f8637f, s0Var.f8638g, s0Var.f8639h, s0Var.f8640i, s0Var.f8641j, s0Var.f8642k, s0Var.f8643l, s0Var.f8644m, s0Var.n, s0Var.o, s0Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return b(s0Var) && c(s0Var);
    }

    public final int hashCode() {
        androidx.compose.ui.text.style.n nVar = this.f8633a;
        long jB = nVar.b();
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        int iHashCode = Long.hashCode(jB) * 31;
        androidx.compose.ui.graphics.w wVarC = nVar.c();
        int iHashCode2 = (Float.hashCode(nVar.a()) + ((iHashCode + (wVarC != null ? wVarC.hashCode() : 0)) * 31)) * 31;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        int iC = androidx.camera.camera2.internal.l.c(iHashCode2, 31, this.b);
        androidx.compose.ui.text.font.t tVar = this.f8634c;
        int i3 = (iC + (tVar != null ? tVar.f8460a : 0)) * 31;
        androidx.compose.ui.text.font.p pVar = this.f8635d;
        int iHashCode3 = (i3 + (pVar != null ? Integer.hashCode(pVar.f8446a) : 0)) * 31;
        androidx.compose.ui.text.font.q qVar = this.f8636e;
        int iHashCode4 = (iHashCode3 + (qVar != null ? Integer.hashCode(qVar.f8447a) : 0)) * 31;
        androidx.compose.ui.text.font.i iVar = this.f8637f;
        int iHashCode5 = (iHashCode4 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        String str = this.f8638g;
        int iC2 = androidx.camera.camera2.internal.l.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f8639h);
        androidx.compose.ui.text.style.a aVar = this.f8640i;
        int iHashCode6 = (iC2 + (aVar != null ? Float.hashCode(aVar.f8645a) : 0)) * 31;
        androidx.compose.ui.text.style.o oVar = this.f8641j;
        int iHashCode7 = (iHashCode6 + (oVar != null ? oVar.hashCode() : 0)) * 31;
        androidx.compose.ui.text.intl.b bVar = this.f8642k;
        int iC3 = androidx.camera.camera2.internal.l.c((iHashCode7 + (bVar != null ? bVar.f8545a.hashCode() : 0)) * 31, 31, this.f8643l);
        androidx.compose.ui.text.style.k kVar = this.f8644m;
        int i4 = (iC3 + (kVar != null ? kVar.f8662a : 0)) * 31;
        androidx.compose.ui.graphics.y0 y0Var = this.n;
        int iHashCode8 = (i4 + (y0Var != null ? y0Var.hashCode() : 0)) * 31;
        g0 g0Var = this.o;
        int iHashCode9 = (iHashCode8 + (g0Var != null ? g0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.graphics.drawscope.e eVar = this.p;
        return iHashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        androidx.compose.ui.text.style.n nVar = this.f8633a;
        sb.append((Object) androidx.compose.ui.graphics.a0.j(nVar.b()));
        sb.append(", brush=");
        sb.append(nVar.c());
        sb.append(", alpha=");
        sb.append(nVar.a());
        sb.append(", fontSize=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.b));
        sb.append(", fontWeight=");
        sb.append(this.f8634c);
        sb.append(", fontStyle=");
        sb.append(this.f8635d);
        sb.append(", fontSynthesis=");
        sb.append(this.f8636e);
        sb.append(", fontFamily=");
        sb.append(this.f8637f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f8638g);
        sb.append(", letterSpacing=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.f8639h));
        sb.append(", baselineShift=");
        sb.append(this.f8640i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f8641j);
        sb.append(", localeList=");
        sb.append(this.f8642k);
        sb.append(", background=");
        androidx.appcompat.widget.a1.u(this.f8643l, ", textDecoration=", sb);
        sb.append(this.f8644m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public s0(androidx.compose.ui.text.style.n nVar, long j2, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.i iVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.o oVar, androidx.compose.ui.text.intl.b bVar, long j4, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.y0 y0Var, g0 g0Var, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.f8633a = nVar;
        this.b = j2;
        this.f8634c = tVar;
        this.f8635d = pVar;
        this.f8636e = qVar;
        this.f8637f = iVar;
        this.f8638g = str;
        this.f8639h = j3;
        this.f8640i = aVar;
        this.f8641j = oVar;
        this.f8642k = bVar;
        this.f8643l = j4;
        this.f8644m = kVar;
        this.n = y0Var;
        this.o = g0Var;
        this.p = eVar;
    }

    public s0(long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.i iVar, String str, long j4, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.o oVar, androidx.compose.ui.text.intl.b bVar, long j5, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.y0 y0Var, g0 g0Var, androidx.compose.ui.graphics.drawscope.e eVar) {
        this(j2 != 16 ? new androidx.compose.ui.text.style.c(j2) : androidx.compose.ui.text.style.m.f8664a, j3, tVar, pVar, qVar, iVar, str, j4, aVar, oVar, bVar, j5, kVar, y0Var, g0Var, eVar);
    }
}
