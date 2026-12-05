package androidx.compose.material3;

import androidx.appcompat.app.v;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.m0;
import androidx.compose.animation.core.s;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.work.impl.model.z;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f6158a = androidx.compose.material3.tokens.b.b;

    public static final void a(final float f2, float f3, int i2, int i3, final long j2, long j3, m mVar, q qVar) {
        q qVar2;
        float f4;
        int i4;
        long j4;
        long j5;
        final float f5;
        final int i5;
        final long j6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(333154241);
        int i6 = i3 | 222208;
        if (i0Var.Z(i6 & 1, (74899 & i6) != 74898)) {
            i0Var.e0();
            if ((i3 & 1) == 0 || i0Var.F()) {
                j5 = a0.f7014j;
                f5 = 4.0f;
                i5 = 1;
            } else {
                i0Var.c0();
                f5 = f3;
                i5 = i2;
                j5 = j3;
            }
            i0Var.t();
            final androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i5, 0, null, 26);
            androidx.compose.animation.core.i0 i0VarH = u1.h(null, i0Var, 1);
            long j7 = j5;
            final h0 h0VarB = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1080.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6000, 0, androidx.compose.animation.core.a0.f2464d, 2), null), null, i0Var, 4536, 8);
            final h0 h0VarB2 = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e(new o(23)), null), null, i0Var, 4536, 8);
            l0 l0Var = new l0();
            l0Var.f2591a = 6000;
            l0Var.a(3000, Float.valueOf(0.87f)).b = f6158a;
            l0Var.a(6000, Float.valueOf(0.1f));
            final h0 h0VarB3 = u1.b(i0VarH, 0.1f, 0.87f, androidx.compose.animation.core.c.d(6, 0L, new m0(l0Var), null), null, i0Var, 4536, 8);
            qVar2 = qVar;
            q qVarO = n2.o(r.b(qVar2, true, new androidx.activity.m0(10)), 40.0f);
            boolean zG = i0Var.g(h0VarB3) | i0Var.g(h0VarB) | i0Var.g(h0VarB2) | i0Var.f(j7) | i0Var.i(hVar);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                j6 = j7;
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long j8 = j6;
                        androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                        long j9 = j2;
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        float fFloatValue = ((Number) h0VarB3.getValue()).floatValue() * 360.0f;
                        int i7 = i5;
                        float f6 = f5;
                        if (i7 != 0 && Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) <= Float.intBitsToFloat((int) (dVar.h() >> 32))) {
                            f6 += f2;
                        }
                        float fO0 = (f6 / ((float) (((double) dVar.o0(Float.intBitsToFloat((int) (dVar.h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) h0VarB2.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue();
                        long jE0 = dVar.E0();
                        z zVarX0 = dVar.x0();
                        long jY = zVarX0.y();
                        zVarX0.k().save();
                        try {
                            ((v) zVarX0.b).v(jE0, fFloatValue2);
                            i.b(dVar, Math.min(fFloatValue, fO0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fO0) * 2.0f), j8, hVar2);
                            i.b(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue, j9, hVar2);
                            return Unit.f87273a;
                        } finally {
                            w.C(zVarX0, jY);
                        }
                    }
                };
                i0Var.t0(function1);
                objU = function1;
            } else {
                j6 = j7;
            }
            f2.c(qVarO, (Function1) objU, i0Var, 0);
            j4 = j6;
            i4 = i5;
            f4 = f5;
        } else {
            qVar2 = qVar;
            i0Var.c0();
            f4 = f3;
            i4 = i2;
            j4 = j3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(f2, f4, i4, i3, j2, j4, qVar2);
        }
    }

    public static final void b(androidx.compose.ui.graphics.drawscope.d dVar, float f2, float f3, long j2, androidx.compose.ui.graphics.drawscope.h hVar) {
        float f4 = hVar.f7089a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) - (2.0f * f4);
        androidx.compose.ui.graphics.drawscope.d.q0(dVar, j2, f2, f3, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
    }
}
