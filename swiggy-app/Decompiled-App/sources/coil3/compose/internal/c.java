package coil3.compose.internal;

import androidx.appcompat.app.v;
import androidx.compose.foundation.p1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.node.o;
import androidx.compose.ui.node.w;
import androidx.compose.ui.node.x1;
import androidx.compose.ui.p;
import androidx.compose.ui.semantics.y;
import androidx.work.impl.model.z;
import coil3.compose.m;
import kotlin.collections.p0;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends p implements o, w, x1 {
    public androidx.compose.ui.c o;
    public androidx.compose.ui.layout.p p;
    public b0 r;
    public String t;
    public m u;
    public final coil3.compose.i v;
    public float q = 1.0f;
    public boolean s = true;

    public c(coil3.compose.i iVar, androidx.compose.ui.c cVar, androidx.compose.ui.layout.p pVar, b0 b0Var, String str, m mVar) {
        this.o = cVar;
        this.p = pVar;
        this.r = b0Var;
        this.t = str;
        this.u = mVar;
        this.v = iVar;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        String str = this.t;
        if (str != null) {
            y.h(b0Var, str);
            y.l(b0Var, 5);
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        d0 d0VarO0 = O0();
        coil3.compose.i iVar = this.v;
        iVar.f13485l = d0VarO0;
        iVar.b();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.v.g();
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        this.v.o(null);
    }

    public final long a1(long j2) {
        if (androidx.compose.ui.geometry.e.e(j2)) {
            return 0L;
        }
        long jI = this.v.i();
        if (jI != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            long jA = this.p.a(jFloatToRawIntBits, j2);
            if (Math.abs(Float.intBitsToFloat((int) (jA >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jA))) <= Float.MAX_VALUE) {
                return com.google.android.gms.dynamite.f.I0(jFloatToRawIntBits, jA);
            }
        }
        return j2;
    }

    @Override // androidx.compose.ui.node.w
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        long jB = androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7);
        m mVar = this.u;
        if (mVar != null) {
            mVar.q(jB);
        }
        if (this.v.i() == 9205357640488583168L) {
            return y0Var.H(i2);
        }
        long jB1 = b1(jB);
        return Math.max(androidx.compose.ui.unit.b.k(jB1), y0Var.H(i2));
    }

    public final long b1(long j2) {
        float fK;
        int iJ;
        float fC;
        boolean zG = androidx.compose.ui.unit.b.g(j2);
        boolean zF = androidx.compose.ui.unit.b.f(j2);
        if (!zG || !zF) {
            boolean z = androidx.compose.ui.unit.b.e(j2) && androidx.compose.ui.unit.b.d(j2);
            coil3.compose.i iVar = this.v;
            long jI = iVar.i();
            if (jI != 9205357640488583168L) {
                if (!z || (!zG && !zF)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i2 = i.b;
                        fK = r.c(fIntBitsToFloat, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2));
                    } else {
                        fK = androidx.compose.ui.unit.b.k(j2);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i3 = i.b;
                        fC = r.c(fIntBitsToFloat2, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2));
                    } else {
                        iJ = androidx.compose.ui.unit.b.j(j2);
                    }
                    long jA1 = a1((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fK)) << 32));
                    return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(kotlin.math.c.b(Float.intBitsToFloat((int) (jA1 >> 32))), j2), 0, androidx.compose.ui.unit.c.f(kotlin.math.c.b(Float.intBitsToFloat((int) (jA1 & 4294967295L))), j2), 0, 10);
                }
                fK = androidx.compose.ui.unit.b.i(j2);
                iJ = androidx.compose.ui.unit.b.h(j2);
                fC = iJ;
                long jA2 = a1((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fK)) << 32));
                return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.c.g(kotlin.math.c.b(Float.intBitsToFloat((int) (jA2 >> 32))), j2), 0, androidx.compose.ui.unit.c.f(kotlin.math.c.b(Float.intBitsToFloat((int) (jA2 & 4294967295L))), j2), 0, 10);
            }
            if (z && ((coil3.compose.h) iVar.u.f87960a.getValue()).a() != null) {
                return androidx.compose.ui.unit.b.b(j2, androidx.compose.ui.unit.b.i(j2), 0, androidx.compose.ui.unit.b.h(j2), 0, 10);
            }
        }
        return j2;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        long jA1 = a1(bVar.h());
        long jA = this.o.a(i.c(jA1), i.c(bVar.h()), h0Var.getLayoutDirection());
        int i2 = (int) (jA >> 32);
        int i3 = (int) (jA & 4294967295L);
        z zVar = bVar.b;
        long jY = zVar.y();
        zVar.k().save();
        try {
            v vVar = (v) zVar.b;
            if (this.s) {
                z zVar2 = (z) vVar.b;
                int i4 = 31 & 4;
                float fIntBitsToFloat = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fIntBitsToFloat2 = i4 != 0 ? Float.intBitsToFloat((int) (zVar2.y() >> 32)) : 0.0f;
                if ((31 & 8) != 0) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (zVar2.y() & 4294967295L));
                }
                vVar.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2, fIntBitsToFloat, 1);
            }
            vVar.B(i2, i3);
            this.v.e(h0Var, jA1, this.q, this.r);
            zVar.k().a();
            zVar.T(jY);
            h0Var.a();
        } catch (Throwable th) {
            defpackage.w.C(zVar, jY);
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.w
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        long jB = androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13);
        m mVar = this.u;
        if (mVar != null) {
            mVar.q(jB);
        }
        if (this.v.i() == 9205357640488583168L) {
            return y0Var.y(i2);
        }
        long jB1 = b1(jB);
        return Math.max(androidx.compose.ui.unit.b.j(jB1), y0Var.y(i2));
    }

    @Override // androidx.compose.ui.node.w
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        long jB = androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13);
        m mVar = this.u;
        if (mVar != null) {
            mVar.q(jB);
        }
        if (this.v.i() == 9205357640488583168L) {
            return y0Var.b(i2);
        }
        long jB1 = b1(jB);
        return Math.max(androidx.compose.ui.unit.b.j(jB1), y0Var.b(i2));
    }

    @Override // androidx.compose.ui.node.w
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        long jB = androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7);
        m mVar = this.u;
        if (mVar != null) {
            mVar.q(jB);
        }
        if (this.v.i() == 9205357640488583168L) {
            return y0Var.O(i2);
        }
        long jB1 = b1(jB);
        return Math.max(androidx.compose.ui.unit.b.k(jB1), y0Var.O(i2));
    }

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        m mVar = this.u;
        if (mVar != null) {
            mVar.q(j2);
        }
        t1 t1VarR = y0Var.R(b1(j2));
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new p1(t1VarR, 7));
    }
}
