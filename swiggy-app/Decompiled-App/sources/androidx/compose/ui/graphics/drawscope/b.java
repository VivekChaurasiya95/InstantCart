package androidx.compose.ui.graphics.drawscope;

import android.graphics.Paint;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.p;
import androidx.work.impl.model.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7083a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f7084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f7085d;

    public b() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        a aVar = new a();
        aVar.f7080a = c.f7086a;
        aVar.b = layoutDirection;
        aVar.f7081c = f.f7087a;
        aVar.f7082d = 0L;
        this.f7083a = aVar;
        this.b = new z(this);
    }

    public static j a(b bVar, long j2, e eVar, float f2, b0 b0Var, int i2) {
        j jVarD = bVar.d(eVar);
        Paint paint = jVarD.f7118a;
        if (f2 != 1.0f) {
            j2 = a0.c(a0.e(j2) * f2, j2, 14);
        }
        if (!a0.d(i0.b(paint.getColor()), j2)) {
            jVarD.e(j2);
        }
        if (jVarD.f7119c != null) {
            jVarD.i(null);
        }
        if (!Intrinsics.e(jVarD.f7120d, b0Var)) {
            jVarD.f(b0Var);
        }
        if (jVarD.b != i2) {
            jVarD.d(i2);
        }
        if (paint.isFilterBitmap()) {
            return jVarD;
        }
        jVarD.g(1);
        return jVarD;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void A0(long j2, long j3, long j4, long j5, e eVar, int i2) {
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        this.f7083a.f7081c.s(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j4 >> 32)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 & 4294967295L)) + Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)), a(this, j2, eVar, 1.0f, null, i2));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void L(x0 x0Var, float f2, long j2, float f3, e eVar, int i2) {
        this.f7083a.f7081c.q(f2, j2, b(x0Var, eVar, f3, null, i2, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void N(e1 e1Var, float f2, float f3, long j2, h hVar) {
        this.f7083a.f7081c.k(Float.intBitsToFloat(0), Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(0), f2, f3, b(e1Var, hVar, 1.0f, null, 3, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void V(w wVar, long j2, long j3, long j4, float f2, e eVar) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.f7083a.f7081c.s(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), b(wVar, eVar, f2, null, 3, 1));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void W(l lVar, w wVar, float f2, e eVar, int i2) {
        this.f7083a.f7081c.r(lVar, b(wVar, eVar, f2, null, i2, 1));
    }

    public final j b(w wVar, e eVar, float f2, b0 b0Var, int i2, int i3) {
        j jVarD = d(eVar);
        Paint paint = jVarD.f7118a;
        if (wVar != null) {
            wVar.a(f2, h(), jVarD);
        } else {
            if (jVarD.f7119c != null) {
                jVarD.i(null);
            }
            long jB = i0.b(paint.getColor());
            long j2 = a0.b;
            if (!a0.d(jB, j2)) {
                jVarD.e(j2);
            }
            if (paint.getAlpha() / 255.0f != f2) {
                jVarD.c(f2);
            }
        }
        if (!Intrinsics.e(jVarD.f7120d, b0Var)) {
            jVarD.f(b0Var);
        }
        if (jVarD.b != i2) {
            jVarD.d(i2);
        }
        if (paint.isFilterBitmap() == i3) {
            return jVarD;
        }
        jVarD.g(i3);
        return jVarD;
    }

    public final void c(i iVar, q qVar) {
        this.f7083a.f7081c.d(iVar, b(null, g.f7088a, 1.0f, qVar, 3, 1));
    }

    public final j d(e eVar) {
        if (Intrinsics.e(eVar, g.f7088a)) {
            j jVar = this.f7084c;
            if (jVar != null) {
                return jVar;
            }
            j jVarB = com.facebook.appevents.c.b();
            jVarB.m(0);
            this.f7084c = jVarB;
            return jVarB;
        }
        if (!(eVar instanceof h)) {
            p.j();
            return null;
        }
        j jVarB2 = this.f7085d;
        if (jVarB2 == null) {
            jVarB2 = com.facebook.appevents.c.b();
            jVarB2.m(1);
            this.f7085d = jVarB2;
        }
        Paint paint = jVarB2.f7118a;
        float strokeWidth = paint.getStrokeWidth();
        h hVar = (h) eVar;
        m mVar = hVar.f7092e;
        float f2 = hVar.f7089a;
        if (strokeWidth != f2) {
            jVarB2.l(f2);
        }
        int iA = jVarB2.a();
        int i2 = hVar.f7090c;
        if (iA != i2) {
            jVarB2.j(i2);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f3 = hVar.b;
        if (strokeMiter != f3) {
            paint.setStrokeMiter(f3);
        }
        int iB = jVarB2.b();
        int i3 = hVar.f7091d;
        if (iB != i3) {
            jVarB2.k(i3);
        }
        if (!Intrinsics.e(jVarB2.f7121e, mVar)) {
            jVarB2.h(mVar);
        }
        return jVarB2;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void d0(long j2, long j3, long j4, float f2, e eVar, b0 b0Var, int i2) {
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        this.f7083a.f7081c.o(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j4 >> 32)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 & 4294967295L)) + Float.intBitsToFloat(i4), a(this, j2, eVar, f2, b0Var, i2));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final LayoutDirection getLayoutDirection() {
        return this.f7083a.b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void h0(long j2, float f2, long j3, e eVar) {
        this.f7083a.f7081c.q(f2, j3, a(this, j2, eVar, 1.0f, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void l(i iVar, long j2, long j3, long j4, float f2, b0 b0Var, int i2) {
        this.f7083a.f7081c.p(iVar, j2, j3, j4, b(null, g.f7088a, f2, b0Var, 3, i2));
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7083a.f7080a.l0();
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void s(l lVar, long j2, float f2, e eVar) {
        this.f7083a.f7081c.r(lVar, a(this, j2, eVar, f2, null, 3));
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7083a.f7080a.s0();
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void t0(long j2, float f2, float f3, long j3, long j4, float f4, e eVar) {
        int i2 = (int) (j3 >> 32);
        int i3 = (int) (j3 & 4294967295L);
        this.f7083a.f7081c.k(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j4 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 & 4294967295L)) + Float.intBitsToFloat(i3), f2, f3, a(this, j2, eVar, f4, null, 3));
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void w(long j2, long j3, long j4, float f2, int i2, m mVar) {
        y yVar = this.f7083a.f7081c;
        j jVarB = this.f7085d;
        if (jVarB == null) {
            jVarB = com.facebook.appevents.c.b();
            jVarB.m(1);
            this.f7085d = jVarB;
        }
        Paint paint = jVarB.f7118a;
        if (!a0.d(i0.b(paint.getColor()), j2)) {
            jVarB.e(j2);
        }
        if (jVarB.f7119c != null) {
            jVarB.i(null);
        }
        if (!Intrinsics.e(jVarB.f7120d, null)) {
            jVarB.f(null);
        }
        if (jVarB.b != 3) {
            jVarB.d(3);
        }
        if (paint.getStrokeWidth() != f2) {
            jVarB.l(f2);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (jVarB.a() != i2) {
            jVarB.j(i2);
        }
        if (jVarB.b() != 0) {
            jVarB.k(0);
        }
        if (!Intrinsics.e(jVarB.f7121e, mVar)) {
            jVarB.h(mVar);
        }
        if (!paint.isFilterBitmap()) {
            jVarB.g(1);
        }
        yVar.m(j3, j4, jVarB);
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final z x0() {
        return this.b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.d
    public final void y0(w wVar, long j2, long j3, float f2, e eVar, int i2) {
        int i3 = (int) (j2 >> 32);
        int i4 = (int) (j2 & 4294967295L);
        this.f7083a.f7081c.o(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i4), b(wVar, eVar, f2, null, i2, 1));
    }
}
