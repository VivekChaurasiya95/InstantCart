package androidx.compose.ui.text;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b1 f8378d = new b1(0, 0, null, null, null, 0, 0, null, null, 0, 0, null, null, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f8379a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f8380c;

    /* JADX WARN: Illegal instructions before constructor call */
    public b1(long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.i iVar, long j4, long j5, androidx.compose.ui.graphics.y0 y0Var, androidx.compose.ui.graphics.drawscope.h hVar, int i2, long j6, h0 h0Var, androidx.compose.ui.text.style.i iVar2, int i3, int i4) {
        long j7 = (i4 & 1) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j2;
        long j8 = (i4 & 2) != 0 ? androidx.compose.ui.unit.o.f8739c : j3;
        androidx.compose.ui.text.font.t tVar2 = (i4 & 4) != 0 ? null : tVar;
        androidx.compose.ui.text.font.p pVar2 = (i4 & 8) != 0 ? null : pVar;
        androidx.compose.ui.text.font.i iVar3 = (i4 & 32) != 0 ? null : iVar;
        long j9 = (i4 & 128) != 0 ? androidx.compose.ui.unit.o.f8739c : j4;
        long j10 = (i4 & Barcode.FORMAT_PDF417) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j5;
        androidx.compose.ui.graphics.y0 y0Var2 = (i4 & 8192) != 0 ? null : y0Var;
        androidx.compose.ui.graphics.drawscope.h hVar2 = (i4 & 16384) != 0 ? null : hVar;
        int i5 = (32768 & i4) != 0 ? 0 : i2;
        long j11 = (131072 & i4) != 0 ? androidx.compose.ui.unit.o.f8739c : j6;
        h0 h0Var2 = (524288 & i4) != 0 ? null : h0Var;
        androidx.compose.ui.text.style.i iVar4 = (1048576 & i4) != 0 ? null : iVar2;
        int i6 = (i4 & 2097152) != 0 ? 0 : i3;
        h0 h0Var3 = h0Var2;
        this(new s0(j7, j8, tVar2, pVar2, (androidx.compose.ui.text.font.q) null, iVar3, (String) null, j9, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.o) null, (androidx.compose.ui.text.intl.b) null, j10, (androidx.compose.ui.text.style.k) null, y0Var2, h0Var2 != null ? h0Var2.f8472a : null, hVar2), new c0(i5, 0, j11, null, h0Var3 != null ? h0Var3.b : null, iVar4, i6, 0, null), h0Var3);
    }

    public static b1 a(b1 b1Var, androidx.compose.ui.graphics.w wVar, long j2, androidx.compose.ui.text.font.t tVar, long j3, long j4, h0 h0Var, int i2) {
        float fA = b1Var.f8379a.f8633a.a();
        long j5 = (i2 & 4) != 0 ? b1Var.f8379a.b : j2;
        androidx.compose.ui.text.font.t tVar2 = (i2 & 8) != 0 ? b1Var.f8379a.f8634c : tVar;
        s0 s0Var = b1Var.f8379a;
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
        androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
        String str = s0Var.f8638g;
        long j6 = (i2 & 256) != 0 ? s0Var.f8639h : j3;
        androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
        androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
        long j7 = s0Var.f8643l;
        androidx.compose.ui.text.style.k kVar = s0Var.f8644m;
        androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
        androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
        c0 c0Var = b1Var.b;
        int i3 = c0Var.f8384a;
        int i4 = c0Var.b;
        long j8 = (i2 & 262144) != 0 ? c0Var.f8385c : j4;
        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
        long j9 = j8;
        h0 h0Var2 = (i2 & 1048576) != 0 ? b1Var.f8380c : h0Var;
        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
        int i5 = c0Var.f8389g;
        int i6 = c0Var.f8390h;
        androidx.compose.ui.text.style.r rVar = c0Var.f8391i;
        b1Var.getClass();
        g0 g0Var = h0Var2 != null ? h0Var2.f8472a : null;
        androidx.compose.ui.text.style.n bVar2 = androidx.compose.ui.text.style.m.f8664a;
        if (wVar != null) {
            if (wVar instanceof androidx.compose.ui.graphics.b1) {
                long jZ = in.swiggy.android.widget.grid.meals.view.di.a.z(((androidx.compose.ui.graphics.b1) wVar).f7023a, fA);
                bVar2 = jZ != 16 ? new androidx.compose.ui.text.style.c(jZ) : bVar2;
            } else {
                if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                bVar2 = new androidx.compose.ui.text.style.b((androidx.compose.ui.graphics.x0) wVar, fA);
            }
        }
        return new b1(new s0(bVar2, j5, tVar2, pVar, qVar, iVar, str, j6, aVar, oVar, bVar, j7, kVar, y0Var, g0Var, eVar), new c0(i3, i4, j9, pVar2, h0Var2 != null ? h0Var2.b : null, iVar2, i5, i6, rVar), h0Var2);
    }

    public static b1 b(b1 b1Var, long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.i iVar, long j4, int i2, long j5, h0 h0Var, androidx.compose.ui.text.style.i iVar2, int i3) {
        androidx.compose.ui.text.style.n cVar;
        long jB = (i3 & 1) != 0 ? b1Var.f8379a.f8633a.b() : j2;
        long j6 = (i3 & 2) != 0 ? b1Var.f8379a.b : j3;
        androidx.compose.ui.text.font.t tVar2 = (i3 & 4) != 0 ? b1Var.f8379a.f8634c : tVar;
        s0 s0Var = b1Var.f8379a;
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
        androidx.compose.ui.text.font.i iVar3 = (i3 & 32) != 0 ? s0Var.f8637f : iVar;
        String str = s0Var.f8638g;
        long j7 = (i3 & 128) != 0 ? s0Var.f8639h : j4;
        androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
        androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
        long j8 = s0Var.f8643l;
        androidx.compose.ui.text.style.k kVar = s0Var.f8644m;
        androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
        androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
        int i4 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? b1Var.b.f8384a : i2;
        c0 c0Var = b1Var.b;
        int i5 = c0Var.b;
        long j9 = (i3 & 131072) != 0 ? c0Var.f8385c : j5;
        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
        h0 h0Var2 = (i3 & 524288) != 0 ? b1Var.f8380c : h0Var;
        androidx.compose.ui.text.style.i iVar4 = (i3 & 1048576) != 0 ? c0Var.f8388f : iVar2;
        int i6 = c0Var.f8389g;
        int i7 = c0Var.f8390h;
        androidx.compose.ui.text.style.r rVar = c0Var.f8391i;
        if (androidx.compose.ui.graphics.a0.d(jB, s0Var.f8633a.b())) {
            cVar = s0Var.f8633a;
        } else {
            cVar = jB != 16 ? new androidx.compose.ui.text.style.c(jB) : androidx.compose.ui.text.style.m.f8664a;
        }
        return new b1(new s0(cVar, j6, tVar2, pVar, qVar, iVar3, str, j7, aVar, oVar, bVar, j8, kVar, y0Var, h0Var2 != null ? h0Var2.f8472a : null, eVar), new c0(i4, i5, j9, pVar2, h0Var2 != null ? h0Var2.b : null, iVar4, i6, i7, rVar), h0Var2);
    }

    public static b1 f(b1 b1Var, long j2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.i iVar, long j4, androidx.compose.ui.text.style.k kVar, int i2, long j5, int i3) {
        long j6 = (i3 & 1) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j2;
        long j7 = (i3 & 2) != 0 ? androidx.compose.ui.unit.o.f8739c : j3;
        androidx.compose.ui.text.font.t tVar2 = (i3 & 4) != 0 ? null : tVar;
        androidx.compose.ui.text.font.i iVar2 = (i3 & 32) != 0 ? null : iVar;
        long j8 = (i3 & 128) != 0 ? androidx.compose.ui.unit.o.f8739c : j4;
        long j9 = androidx.compose.ui.graphics.a0.f7015k;
        androidx.compose.ui.text.style.k kVar2 = (i3 & 4096) != 0 ? null : kVar;
        int i4 = (32768 & i3) != 0 ? 0 : i2;
        long j10 = (i3 & 131072) != 0 ? androidx.compose.ui.unit.o.f8739c : j5;
        s0 s0VarA = t0.a(b1Var.f8379a, j6, null, Float.NaN, j7, tVar2, null, null, iVar2, null, j8, null, null, null, j9, kVar2, null, null, null);
        c0 c0VarA = d0.a(b1Var.b, i4, 0, j10, null, null, null, 0, 0, null);
        return (b1Var.f8379a == s0VarA && b1Var.b == c0VarA) ? b1Var : new b1(s0VarA, c0VarA);
    }

    public final long c() {
        return this.f8379a.f8633a.b();
    }

    public final boolean d(b1 b1Var) {
        if (this != b1Var) {
            return Intrinsics.e(this.b, b1Var.b) && this.f8379a.b(b1Var.f8379a);
        }
        return true;
    }

    public final b1 e(b1 b1Var) {
        return (b1Var == null || b1Var.equals(f8378d)) ? this : new b1(this.f8379a.d(b1Var.f8379a), this.b.a(b1Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.e(this.f8379a, b1Var.f8379a) && Intrinsics.e(this.b, b1Var.b) && Intrinsics.e(this.f8380c, b1Var.f8380c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f8379a.hashCode() * 31)) * 31;
        h0 h0Var = this.f8380c;
        return iHashCode + (h0Var != null ? h0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) androidx.compose.ui.graphics.a0.j(c()));
        sb.append(", brush=");
        s0 s0Var = this.f8379a;
        sb.append(s0Var.f8633a.c());
        sb.append(", alpha=");
        sb.append(s0Var.f8633a.a());
        sb.append(", fontSize=");
        sb.append((Object) androidx.compose.ui.unit.o.e(s0Var.b));
        sb.append(", fontWeight=");
        sb.append(s0Var.f8634c);
        sb.append(", fontStyle=");
        sb.append(s0Var.f8635d);
        sb.append(", fontSynthesis=");
        sb.append(s0Var.f8636e);
        sb.append(", fontFamily=");
        sb.append(s0Var.f8637f);
        sb.append(", fontFeatureSettings=");
        sb.append(s0Var.f8638g);
        sb.append(", letterSpacing=");
        sb.append((Object) androidx.compose.ui.unit.o.e(s0Var.f8639h));
        sb.append(", baselineShift=");
        sb.append(s0Var.f8640i);
        sb.append(", textGeometricTransform=");
        sb.append(s0Var.f8641j);
        sb.append(", localeList=");
        sb.append(s0Var.f8642k);
        sb.append(", background=");
        androidx.appcompat.widget.a1.u(s0Var.f8643l, ", textDecoration=", sb);
        sb.append(s0Var.f8644m);
        sb.append(", shadow=");
        sb.append(s0Var.n);
        sb.append(", drawStyle=");
        sb.append(s0Var.p);
        sb.append(", textAlign=");
        c0 c0Var = this.b;
        sb.append((Object) androidx.compose.ui.text.style.j.a(c0Var.f8384a));
        sb.append(", textDirection=");
        sb.append((Object) androidx.compose.ui.text.style.l.a(c0Var.b));
        sb.append(", lineHeight=");
        sb.append((Object) androidx.compose.ui.unit.o.e(c0Var.f8385c));
        sb.append(", textIndent=");
        sb.append(c0Var.f8386d);
        sb.append(", platformStyle=");
        sb.append(this.f8380c);
        sb.append(", lineHeightStyle=");
        sb.append(c0Var.f8388f);
        sb.append(", lineBreak=");
        sb.append((Object) androidx.compose.ui.text.style.e.a(c0Var.f8389g));
        sb.append(", hyphens=");
        sb.append((Object) androidx.compose.ui.text.style.d.a(c0Var.f8390h));
        sb.append(", textMotion=");
        sb.append(c0Var.f8391i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b1(s0 s0Var, c0 c0Var) {
        g0 g0Var = s0Var.o;
        f0 f0Var = c0Var.f8387e;
        this(s0Var, c0Var, (g0Var == null && f0Var == null) ? null : new h0(g0Var, f0Var));
    }

    public b1(s0 s0Var, c0 c0Var, h0 h0Var) {
        this.f8379a = s0Var;
        this.b = c0Var;
        this.f8380c = h0Var;
    }
}
