package coil.compose;

import androidx.appcompat.app.v;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.platform.t1;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends com.bumptech.glide.d implements j0, androidx.compose.ui.draw.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.ui.c f13101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f13102m;
    public final float n;
    public final b0 o;

    public o(androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.c cVar2, androidx.compose.ui.layout.p pVar, float f2, b0 b0Var) {
        t1.a();
        this.f13100k = cVar;
        this.f13101l = cVar2;
        this.f13102m = pVar;
        this.n = f2;
        this.o = b0Var;
    }

    public final long J0(long j2) {
        if (androidx.compose.ui.geometry.e.e(j2)) {
            return 0L;
        }
        long jI = this.f13100k.i();
        if (jI == 9205357640488583168L) {
            return j2;
        }
        float fD = androidx.compose.ui.geometry.e.d(jI);
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            fD = androidx.compose.ui.geometry.e.d(j2);
        }
        float fB = androidx.compose.ui.geometry.e.b(jI);
        if (Float.isInfinite(fB) || Float.isNaN(fB)) {
            fB = androidx.compose.ui.geometry.e.b(j2);
        }
        long jD = com.bumptech.glide.e.d(fD, fB);
        return com.google.android.gms.dynamite.f.I0(jD, this.f13102m.a(jD, j2));
    }

    public final long K0(long j2) {
        float fK;
        int iJ;
        float fC;
        boolean zG = androidx.compose.ui.unit.b.g(j2);
        boolean zF = androidx.compose.ui.unit.b.f(j2);
        if (!zG || !zF) {
            boolean z = androidx.compose.ui.unit.b.e(j2) && androidx.compose.ui.unit.b.d(j2);
            long jI = this.f13100k.i();
            if (jI != 9205357640488583168L) {
                if (!z || (!zG && !zF)) {
                    float fD = androidx.compose.ui.geometry.e.d(jI);
                    float fB = androidx.compose.ui.geometry.e.b(jI);
                    if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                        fK = androidx.compose.ui.unit.b.k(j2);
                    } else {
                        int i2 = s.b;
                        fK = kotlin.ranges.r.c(fD, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2));
                    }
                    if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                        iJ = androidx.compose.ui.unit.b.j(j2);
                    } else {
                        int i3 = s.b;
                        fC = kotlin.ranges.r.c(fB, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2));
                    }
                    long jJ0 = J0(com.bumptech.glide.e.d(fK, fC));
                    return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(jJ0)), j2), 0, androidx.compose.ui.unit.c.f(kotlin.math.c.b(androidx.compose.ui.geometry.e.b(jJ0)), j2), 0, 10);
                }
                fK = androidx.compose.ui.unit.b.i(j2);
                iJ = androidx.compose.ui.unit.b.h(j2);
                fC = iJ;
                long jJ1 = J0(com.bumptech.glide.e.d(fK, fC));
                return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(jJ1)), j2), 0, androidx.compose.ui.unit.c.f(kotlin.math.c.b(androidx.compose.ui.geometry.e.b(jJ1)), j2), 0, 10);
            }
            if (z) {
                return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.b.i(j2), 0, androidx.compose.ui.unit.b.h(j2), 0, 10);
            }
        }
        return j2;
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final boolean all(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // androidx.compose.ui.layout.j0
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        if (this.f13100k.i() == 9205357640488583168L) {
            return y0Var.H(i2);
        }
        int iH = y0Var.H(androidx.compose.ui.unit.b.h(K0(androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7))));
        return Math.max(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(J0(com.bumptech.glide.e.d(iH, i2)))), iH);
    }

    @Override // androidx.compose.ui.draw.g
    public final void c(h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        long jJ0 = J0(bVar.h());
        int i2 = s.b;
        long jB = com.facebook.appevents.cloudbridge.c.b(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(jJ0)), kotlin.math.c.b(androidx.compose.ui.geometry.e.b(jJ0)));
        long jH = bVar.h();
        long jA = this.f13101l.a(jB, com.facebook.appevents.cloudbridge.c.b(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(jH)), kotlin.math.c.b(androidx.compose.ui.geometry.e.b(jH))), h0Var.getLayoutDirection());
        float f2 = (int) (jA >> 32);
        float f3 = (int) (jA & 4294967295L);
        ((v) bVar.b.b).B(f2, f3);
        this.f13100k.e(h0Var, jJ0, this.n, this.o);
        ((v) bVar.b.b).B(-f2, -f3);
        h0Var.a();
    }

    @Override // androidx.compose.ui.layout.j0
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        if (this.f13100k.i() == 9205357640488583168L) {
            return y0Var.y(i2);
        }
        int iY = y0Var.y(androidx.compose.ui.unit.b.i(K0(androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13))));
        return Math.max(kotlin.math.c.b(androidx.compose.ui.geometry.e.b(J0(com.bumptech.glide.e.d(i2, iY)))), iY);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        if (this.f13100k.i() == 9205357640488583168L) {
            return y0Var.b(i2);
        }
        int iB = y0Var.b(androidx.compose.ui.unit.b.i(K0(androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13))));
        return Math.max(kotlin.math.c.b(androidx.compose.ui.geometry.e.b(J0(com.bumptech.glide.e.d(i2, iB)))), iB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f13100k, oVar.f13100k) && Intrinsics.e(this.f13101l, oVar.f13101l) && Intrinsics.e(this.f13102m, oVar.f13102m) && Float.valueOf(this.n).equals(Float.valueOf(oVar.n)) && Intrinsics.e(this.o, oVar.o);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        if (this.f13100k.i() == 9205357640488583168L) {
            return y0Var.O(i2);
        }
        int iO = y0Var.O(androidx.compose.ui.unit.b.h(K0(androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7))));
        return Math.max(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(J0(com.bumptech.glide.e.d(iO, i2)))), iO);
    }

    @Override // androidx.compose.ui.o, androidx.compose.ui.q
    public final Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final int hashCode() {
        int iC = a1.c(this.n, (this.f13102m.hashCode() + ((this.f13101l.hashCode() + (this.f13100k.hashCode() * 31)) * 31)) * 31, 31);
        b0 b0Var = this.o;
        return iC + (b0Var == null ? 0 : b0Var.hashCode());
    }

    @Override // androidx.compose.ui.layout.j0
    public final androidx.compose.ui.layout.a1 i(b1 b1Var, y0 y0Var, long j2) {
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(K0(j2));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new Function1<s1, Unit>() { // from class: coil.compose.ContentPainterModifier$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1.k((s1) obj, t1VarR, 0, 0);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.q
    public final androidx.compose.ui.q then(androidx.compose.ui.q qVar) {
        return super.then(qVar);
    }

    public final String toString() {
        return "ContentPainterModifier(painter=" + this.f13100k + ", alignment=" + this.f13101l + ", contentScale=" + this.f13102m + ", alpha=" + this.n + ", colorFilter=" + this.o + ')';
    }
}
