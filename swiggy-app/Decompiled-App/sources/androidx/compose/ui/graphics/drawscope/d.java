package androidx.compose.ui.graphics.drawscope;

import android.graphics.Paint;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface d extends androidx.compose.ui.unit.d {
    static /* synthetic */ void A(d dVar, w wVar, long j2, long j3, float f2, e eVar, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        long j4 = j2;
        dVar.y0(wVar, j4, (i2 & 4) != 0 ? p0(dVar.h(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? g.f7088a : eVar, (i2 & 64) != 0 ? 3 : 6);
    }

    static void E(d dVar, i iVar, long j2, long j3, float f2, b0 b0Var, int i2, int i3) {
        dVar.l(iVar, 0L, j2, (i3 & 16) != 0 ? j2 : j3, (i3 & 32) != 0 ? 1.0f : f2, b0Var, (i3 & 512) != 0 ? 1 : i2);
    }

    static /* synthetic */ void I(d dVar, long j2, float f2, long j3, e eVar, int i2) {
        if ((i2 & 4) != 0) {
            j3 = dVar.E0();
        }
        long j4 = j3;
        if ((i2 & 16) != 0) {
            eVar = g.f7088a;
        }
        dVar.h0(j2, f2, j4, eVar);
    }

    static void K(h0 h0Var, w wVar, long j2, long j3, float f2, float f3, int i2) {
        if ((i2 & 64) != 0) {
            f3 = 1.0f;
        }
        b bVar = h0Var.f7814a;
        y yVar = bVar.f7083a.f7081c;
        j jVarB = bVar.f7085d;
        if (jVarB == null) {
            jVarB = com.facebook.appevents.c.b();
            jVarB.m(1);
            bVar.f7085d = jVarB;
        }
        Paint paint = jVarB.f7118a;
        if (wVar != null) {
            wVar.a(f3, bVar.h(), jVarB);
        } else if (paint.getAlpha() / 255.0f != f3) {
            jVarB.c(f3);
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
        if (jVarB.a() != 0) {
            jVarB.j(0);
        }
        if (jVarB.b() != 0) {
            jVarB.k(0);
        }
        if (!Intrinsics.e(jVarB.f7121e, null)) {
            jVarB.h(null);
        }
        if (!paint.isFilterBitmap()) {
            jVarB.g(1);
        }
        yVar.m(j2, j3, jVarB);
    }

    static /* synthetic */ void T(d dVar, long j2, long j3, long j4, long j5, e eVar, int i2) {
        long j6 = (i2 & 2) != 0 ? 0L : j3;
        dVar.A0(j2, j6, (i2 & 4) != 0 ? p0(dVar.h(), j6) : j4, j5, (i2 & 16) != 0 ? g.f7088a : eVar, (i2 & 128) != 0 ? 3 : 0);
    }

    static void X(h0 h0Var, w wVar, long j2, long j3, long j4, e eVar, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        long j5 = j2;
        h0Var.V(wVar, j5, (i2 & 4) != 0 ? p0(h0Var.f7814a.h(), j5) : j3, j4, 1.0f, (i2 & 32) != 0 ? g.f7088a : eVar);
    }

    static /* synthetic */ void i0(d dVar, l lVar, w wVar, float f2, h hVar, int i2) {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        e eVar = hVar;
        if ((i2 & 8) != 0) {
            eVar = g.f7088a;
        }
        dVar.W(lVar, wVar, f3, eVar, (i2 & 32) != 0 ? 3 : 0);
    }

    static /* synthetic */ void j(d dVar, long j2, long j3, long j4, float f2, h hVar, b0 b0Var, int i2) {
        long j5 = (i2 & 2) != 0 ? 0L : j3;
        dVar.d0(j2, j5, (i2 & 4) != 0 ? p0(dVar.h(), j5) : j4, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? g.f7088a : hVar, (i2 & 32) != 0 ? null : b0Var, (i2 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void j0(d dVar, l lVar, long j2, float f2, h hVar, int i2) {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        e eVar = hVar;
        if ((i2 & 8) != 0) {
            eVar = g.f7088a;
        }
        dVar.s(lVar, j2, f3, eVar);
    }

    static long p0(long j2, long j3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat((int) (j3 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static /* synthetic */ void q0(d dVar, long j2, float f2, float f3, long j3, long j4, float f4, e eVar, int i2) {
        long j5 = (i2 & 16) != 0 ? 0L : j3;
        dVar.t0(j2, f2, f3, j5, (i2 & 32) != 0 ? p0(dVar.h(), j5) : j4, (i2 & 64) != 0 ? 1.0f : f4, eVar);
    }

    static /* synthetic */ void r(d dVar, x0 x0Var, float f2, long j2, float f3, h hVar, int i2) {
        if ((i2 & 4) != 0) {
            j2 = dVar.E0();
        }
        long j3 = j2;
        if ((i2 & 8) != 0) {
            f3 = 1.0f;
        }
        float f4 = f3;
        e eVar = hVar;
        if ((i2 & 16) != 0) {
            eVar = g.f7088a;
        }
        dVar.L(x0Var, f2, j3, f4, eVar, 3);
    }

    static /* synthetic */ void u(d dVar, e1 e1Var, float f2, float f3, long j2, h hVar, int i2) {
        if ((i2 & 32) != 0) {
            j2 = p0(dVar.h(), 0L);
        }
        dVar.N(e1Var, f2, f3, j2, hVar);
    }

    void A0(long j2, long j3, long j4, long j5, e eVar, int i2);

    default long E0() {
        return com.bumptech.glide.e.l(x0().y());
    }

    void L(x0 x0Var, float f2, long j2, float f3, e eVar, int i2);

    void N(e1 e1Var, float f2, float f3, long j2, h hVar);

    void V(w wVar, long j2, long j3, long j4, float f2, e eVar);

    void W(l lVar, w wVar, float f2, e eVar, int i2);

    void d0(long j2, long j3, long j4, float f2, e eVar, b0 b0Var, int i2);

    LayoutDirection getLayoutDirection();

    default long h() {
        return x0().y();
    }

    void h0(long j2, float f2, long j3, e eVar);

    void l(i iVar, long j2, long j3, long j4, float f2, b0 b0Var, int i2);

    void s(l lVar, long j2, float f2, e eVar);

    void t0(long j2, float f2, float f3, long j3, long j4, float f4, e eVar);

    void w(long j2, long j3, long j4, float f2, int i2, m mVar);

    z x0();

    void y0(w wVar, long j2, long j3, float f2, e eVar, int i2);
}
