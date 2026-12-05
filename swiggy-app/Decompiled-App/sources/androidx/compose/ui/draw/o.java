package androidx.compose.ui.draw;

import androidx.appcompat.app.v;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.node.w;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends androidx.compose.ui.p implements w, androidx.compose.ui.node.o {
    public androidx.compose.ui.graphics.painter.c o;
    public boolean p;
    public androidx.compose.ui.c q;
    public androidx.compose.ui.layout.p r;
    public float s;
    public b0 t;

    public static boolean b1(long j2) {
        return !androidx.compose.ui.geometry.e.a(j2, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean c1(long j2) {
        return !androidx.compose.ui.geometry.e.a(j2, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    public final boolean a1() {
        return this.p && this.o.i() != 9205357640488583168L;
    }

    @Override // androidx.compose.ui.node.w
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        if (!a1()) {
            return y0Var.H(i2);
        }
        long jD1 = d1(androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7));
        return Math.max(androidx.compose.ui.unit.b.k(jD1), y0Var.H(i2));
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        long jI = this.o.i();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(c1(jI) ? Float.intBitsToFloat((int) (jI >> 32)) : Float.intBitsToFloat((int) (bVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(b1(jI) ? Float.intBitsToFloat((int) (jI & 4294967295L)) : Float.intBitsToFloat((int) (bVar.h() & 4294967295L)))) & 4294967295L);
        long jI0 = (Float.intBitsToFloat((int) (bVar.h() >> 32)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 0L : com.google.android.gms.dynamite.f.I0(jFloatToRawIntBits, this.r.a(jFloatToRawIntBits, bVar.h()));
        long jA = this.q.a((((long) Math.round(Float.intBitsToFloat((int) (jI0 >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jI0 & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (bVar.h() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (bVar.h() & 4294967295L)))) & 4294967295L), h0Var.getLayoutDirection());
        float f2 = (int) (jA >> 32);
        float f3 = (int) (jA & 4294967295L);
        ((v) bVar.b.b).B(f2, f3);
        try {
            this.o.e(h0Var, jI0, this.s, this.t);
            ((v) bVar.b.b).B(-f2, -f3);
            h0Var.a();
        } catch (Throwable th) {
            ((v) bVar.b.b).B(-f2, -f3);
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.w
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        if (!a1()) {
            return y0Var.y(i2);
        }
        long jD1 = d1(androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13));
        return Math.max(androidx.compose.ui.unit.b.j(jD1), y0Var.y(i2));
    }

    public final long d1(long j2) {
        boolean z = false;
        boolean z2 = androidx.compose.ui.unit.b.e(j2) && androidx.compose.ui.unit.b.d(j2);
        if (androidx.compose.ui.unit.b.g(j2) && androidx.compose.ui.unit.b.f(j2)) {
            z = true;
        }
        if ((!a1() && z2) || z) {
            return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.b.i(j2), 0, androidx.compose.ui.unit.b.h(j2), 0, 10);
        }
        long jI = this.o.i();
        int iRound = c1(jI) ? Math.round(Float.intBitsToFloat((int) (jI >> 32))) : androidx.compose.ui.unit.b.k(j2);
        int iRound2 = b1(jI) ? Math.round(Float.intBitsToFloat((int) (jI & 4294967295L))) : androidx.compose.ui.unit.b.j(j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(androidx.compose.ui.unit.c.f(iRound2, j2))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.unit.c.g(iRound, j2))) << 32);
        if (a1()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!c1(this.o.i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.o.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!b1(this.o.i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.o.i() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 0L : com.google.android.gms.dynamite.f.I0(jFloatToRawIntBits2, this.r.a(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j2), 0, androidx.compose.ui.unit.c.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j2), 0, 10);
    }

    @Override // androidx.compose.ui.node.w
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        if (!a1()) {
            return y0Var.b(i2);
        }
        long jD1 = d1(androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13));
        return Math.max(androidx.compose.ui.unit.b.j(jD1), y0Var.b(i2));
    }

    @Override // androidx.compose.ui.node.w
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        if (!a1()) {
            return y0Var.O(i2);
        }
        long jD1 = d1(androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7));
        return Math.max(androidx.compose.ui.unit.b.k(jD1), y0Var.O(i2));
    }

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        final t1 t1VarR = y0Var.R(d1(j2));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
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

    public final String toString() {
        return "PainterModifier(painter=" + this.o + ", sizeToIntrinsics=" + this.p + ", alignment=" + this.q + ", alpha=" + this.s + ", colorFilter=" + this.t + ')';
    }
}
