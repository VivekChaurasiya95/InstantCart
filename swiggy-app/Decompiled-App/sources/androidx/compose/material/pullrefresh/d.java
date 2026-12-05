package androidx.compose.material.pullrefresh;

import androidx.appcompat.app.v;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.contextmenu.j;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.foundation.o1;
import androidx.compose.foundation.z;
import androidx.compose.material.c0;
import androidx.compose.material.d0;
import androidx.compose.material.e1;
import androidx.compose.material.o0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import com.google.mlkit.common.MlKitException;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f5837a = androidx.compose.foundation.shape.g.f4514a;
    public static final float b = 7.5f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f5838c = 2.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f5839d = 10.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f5840e = 5.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f5841f = 6.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w1 f5842g = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, a0.f2464d, 2);

    public static final void a(g gVar, long j2, q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-486016981);
        int i3 = i2 | (i0Var2.i(gVar) ? 4 : 2) | (i0Var2.f(j2) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            Object obj = objU;
            if (objU == w0Var) {
                androidx.compose.ui.graphics.l lVarA = p.a();
                lVarA.m(1);
                i0Var2.t0(lVarA);
                obj = lVarA;
            }
            androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) obj;
            boolean zG = i0Var2.g(gVar);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = t.h(new c(gVar, 0));
                i0Var2.t0(objU2);
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(((Number) ((y2) objU2).getValue()).floatValue(), f5842g, null, null, i0Var2, 48, 28);
            i0 i0Var3 = i0Var2;
            Object objU3 = i0Var3.U();
            if (objU3 == w0Var) {
                objU3 = new o(21);
                i0Var3.t0(objU3);
            }
            qVar2 = qVar;
            q qVarB = r.b(qVar2, false, (Function1) objU3);
            boolean zI = i0Var3.i(gVar) | i0Var3.g(y2VarB) | ((i3 & 112) == 32) | i0Var3.i(lVar);
            Object objU4 = i0Var3.U();
            if (zI || objU4 == w0Var) {
                z zVar = new z(gVar, y2VarB, j2, lVar, 1);
                i0Var3.t0(zVar);
                objU4 = zVar;
            }
            f2.c(qVarB, (Function1) objU4, i0Var3, 0);
            i0Var = i0Var3;
        } else {
            qVar2 = qVar;
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.b(gVar, j2, qVar2, i2, 2);
        }
    }

    public static final void b(final boolean z, final g gVar, final q qVar, long j2, final long j3, m mVar, final int i2) {
        final long j4;
        long jG;
        int i3;
        androidx.compose.ui.graphics.a0 a0Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(308716636);
        int i4 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.i(gVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128) | 1024 | (i0Var.f(j3) ? 16384 : 8192) | 196608;
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                jG = ((c0) i0Var.k(d0.f5512a)).g();
                i3 = i4 & (-7169);
            } else {
                i0Var.c0();
                i3 = i4 & (-7169);
                jG = j2;
            }
            i0Var.t();
            int i5 = i3 & 14;
            boolean zG = (i5 == 4) | i0Var.g(gVar);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = t.h(new j(z, gVar, 1));
                i0Var.t0(objU);
            }
            y2 y2Var = (y2) objU;
            o0 o0Var = (o0) i0Var.k(e1.f5543a);
            float f2 = f5841f;
            if (o0Var == null) {
                i0Var.j0(1453038224);
                i0Var.s(false);
                a0Var = null;
            } else {
                i0Var.j0(323966865);
                long jA = o0.a(f2, 48, jG, i0Var);
                i0Var.s(false);
                a0Var = new androidx.compose.ui.graphics.a0(jA);
            }
            long j5 = a0Var != null ? a0Var.f7017a : jG;
            q qVarH = androidx.compose.ui.graphics.i0.h(androidx.compose.ui.draw.h.c(n2.o(qVar, 40.0f), new o(22)), new o1(gVar, 18));
            if (!((Boolean) y2Var.getValue()).booleanValue()) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float f3 = f2;
            androidx.compose.foundation.shape.f fVar = f5837a;
            q qVarD = androidx.compose.foundation.p.d(n.e(qVarH, f3, fVar, true, 0L, 0L, 24), j5, fVar);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iJ = t.j(i0Var);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.animation.o.i(Boolean.valueOf(z), null, androidx.compose.animation.core.c.i(100, 0, null, 6), null, androidx.compose.runtime.internal.g.d(1853731063, new defpackage.t(j3, gVar, 1), i0Var), i0Var, i5 | 24960);
            i0Var.s(true);
            j4 = jG;
        } else {
            i0Var.c0();
            j4 = j2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, gVar, qVar, j4, j3, i2) { // from class: androidx.compose.material.pullrefresh.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f5832a;
                public final /* synthetic */ g b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f5833c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f5834d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f5835e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(65);
                    d.b(this.f5832a, this.b, this.f5833c, this.f5834d, this.f5835e, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.ui.graphics.drawscope.d dVar, androidx.compose.ui.graphics.l lVar, androidx.compose.ui.geometry.c cVar, long j2, float f2, a aVar) {
        lVar.l();
        lVar.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f3 = f5839d;
        float fV0 = dVar.v0(f3);
        float f4 = aVar.b;
        lVar.h(fV0 * f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        lVar.h((dVar.v0(f3) * f4) / 2.0f, dVar.v0(f5840e) * f4);
        float fMin = Math.min(cVar.f6994c - cVar.f6993a, cVar.f6995d - cVar.b) / 2.0f;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (cVar.b() >> 32)) + fMin) - ((dVar.v0(f3) * f4) / 2.0f);
        float fV1 = (dVar.v0(f5838c) / 2.0f) + Float.intBitsToFloat((int) (cVar.b() & 4294967295L));
        lVar.n((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L));
        lVar.e();
        float f5 = aVar.f5831a;
        long jE0 = dVar.E0();
        androidx.work.impl.model.z zVarX0 = dVar.x0();
        long jY = zVarX0.y();
        zVarX0.k().save();
        try {
            ((v) zVarX0.b).v(jE0, f5);
            androidx.compose.ui.graphics.drawscope.d.j0(dVar, lVar, j2, f2, null, 56);
        } finally {
            w.C(zVarX0, jY);
        }
    }
}
