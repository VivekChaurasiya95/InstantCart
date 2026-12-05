package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f5691a = com.google.android.gms.dynamite.f.o0(20);
    public static final float b = 8.0f;

    public static final void a(final boolean z, final Function0 function0, final androidx.compose.runtime.internal.f fVar, final androidx.compose.runtime.internal.f fVar2, final androidx.compose.ui.q qVar, boolean z2, final long j2, final long j3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function0 function1;
        androidx.compose.runtime.internal.f fVar3;
        androidx.compose.runtime.internal.f fVar4;
        long j4;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-524682663);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            fVar3 = fVar;
            i3 |= i0Var.i(fVar3) ? 256 : 128;
        } else {
            fVar3 = fVar;
        }
        if ((i2 & 3072) == 0) {
            fVar4 = fVar2;
            i3 |= i0Var.i(fVar4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            fVar4 = fVar2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        int i4 = i3 | 1769472;
        if ((12582912 & i2) == 0) {
            i4 |= i0Var.f(j2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            j4 = j3;
            i4 |= i0Var.f(j4) ? 67108864 : 33554432;
        } else {
            j4 = j3;
        }
        if (i0Var.Z(i4 & 1, (38347923 & i4) != 38347922)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                z3 = true;
            } else {
                i0Var.c0();
                z3 = z2;
            }
            i0Var.t();
            int i5 = i4 >> 21;
            e(j2, j4, z, androidx.compose.runtime.internal.g.d(-1415722219, new e4(qVar, z, y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, j2, true), z3, function1, fVar4, fVar3), i0Var), i0Var, ((i4 << 6) & 896) | (i5 & 112) | (i5 & 14) | 3072);
        } else {
            i0Var.c0();
            z3 = z2;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final boolean z4 = z3;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j4.a(z, function0, fVar, fVar2, qVar, z4, j2, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, Function2 function2, long j2, long j3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        boolean z3;
        long j4;
        long j5;
        int i4;
        long jC;
        long j6;
        boolean z4;
        androidx.compose.runtime.internal.f fVarD;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-610760526);
        int i5 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i6 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i6 |= i0Var2.i(function2) ? 16384 : 8192;
        }
        int i7 = 1769472 | i6;
        if ((i2 & 12582912) == 0) {
            i7 = 5963776 | i6;
        }
        if ((100663296 & i2) == 0) {
            i7 |= 33554432;
        }
        byte b2 = 0;
        if (i0Var2.Z(i7 & 1, (38347923 & i7) != 38347922)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                androidx.compose.runtime.x xVar = i0.f5646a;
                long j7 = ((androidx.compose.ui.graphics.a0) i0Var2.k(xVar)).f7017a;
                long j8 = ((androidx.compose.ui.graphics.a0) i0Var2.k(xVar)).f7017a;
                i4 = i7 & (-264241153);
                jC = androidx.compose.ui.graphics.a0.c((!((c0) i0Var2.k(d0.f5512a)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j8)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j8)) > 0.5d) ? 0.6f : 0.74f, j7, 14);
                j6 = j7;
                z4 = true;
            } else {
                i0Var2.c0();
                i4 = i7 & (-264241153);
                z4 = z2;
                j6 = j2;
                jC = j3;
            }
            i0Var2.t();
            if (function2 == null) {
                i0Var2.j0(-1684876703);
                i0Var2.s(false);
                fVarD = null;
            } else {
                i0Var2.j0(-1684876702);
                fVarD = androidx.compose.runtime.internal.g.d(1101313667, new c(function2, i5, b2), i0Var2);
                i0Var2.s(false);
            }
            i0Var = i0Var2;
            c(z, function0, qVar, z4, j6, jC, androidx.compose.runtime.internal.g.d(-1088373601, new androidx.compose.foundation.gestures.v(fVarD, 1), i0Var2), i0Var, (i4 & 14) | 12582912 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | ((i4 >> 6) & 57344));
            z3 = z4;
            j4 = j6;
            j5 = jC;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z3 = z2;
            j4 = j2;
            j5 = j3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d4(z, function0, qVar, z3, function2, j4, j5, i2);
        }
    }

    public static final void c(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, long j2, long j3, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function1;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1847932236);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= i0Var2.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.f(j2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.f(j3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var2.i(fVar) ? 8388608 : 4194304;
        }
        if (i0Var2.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-652402312, new h4(qVar, z, y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, j2, true), z2, function1, fVar), i0Var2);
            int i4 = i3 >> 15;
            i0Var = i0Var2;
            e(j2, j3, z, fVarD, i0Var, ((i3 << 6) & 896) | (i4 & 112) | (i4 & 14) | 3072);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d4(z, function0, qVar, z2, j2, j3, fVar, i2);
        }
    }

    public static final void d(Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1466813041);
        int i3 = (i0Var.i(function2) ? 4 : 2) | i2 | (i0Var.i(null) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i5 = i3 & 14;
            boolean z2 = ((i3 & 112) == 32) | (i5 == 4);
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.l1(function2, i4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0Var, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function5);
            }
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            if (function2 != null) {
                i0Var.j0(-1044948645);
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.layout.f0.g(nVar, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iJ2 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                    defpackage.w.A(iJ2, i0Var, iJ2, function5);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                function2.invoke(i0Var, Integer.valueOf(i5));
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            } else {
                z = true;
                i0Var.j0(-1044843896);
                i0Var.s(false);
            }
            i0Var.j0(-1044752632);
            i0Var.s(false);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(i2, function2);
        }
    }

    public static final void e(final long j2, long j3, final boolean z, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        long j4;
        boolean z2;
        androidx.compose.animation.core.w1 w1VarI;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1841653376);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            j4 = j3;
            i3 |= i0Var.f(j4) ? 32 : 16;
        } else {
            j4 = j3;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 >> 6;
            androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), null, i0Var, i4 & 14, 2);
            androidx.compose.runtime.w2 w2Var = (androidx.compose.runtime.w2) q1VarJ.f2632d;
            boolean zBooleanValue = ((Boolean) w2Var.getValue()).booleanValue();
            i0Var.j0(90393475);
            long j5 = zBooleanValue ? j2 : j4;
            i0Var.s(false);
            androidx.compose.ui.graphics.colorspace.b bVarG = androidx.compose.ui.graphics.a0.g(j5);
            boolean zG = i0Var.g(bVarG);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                int i5 = androidx.compose.ui.graphics.a0.f7016l;
                objU = (androidx.compose.animation.core.x1) androidx.compose.animation.u.a().invoke(bVarG);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.x1 x1Var = (androidx.compose.animation.core.x1) objU;
            boolean zBooleanValue2 = ((Boolean) q1VarJ.f2630a.h()).booleanValue();
            i0Var.j0(90393475);
            long j6 = zBooleanValue2 ? j2 : j4;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j6);
            boolean zBooleanValue3 = ((Boolean) w2Var.getValue()).booleanValue();
            i0Var.j0(90393475);
            long j7 = zBooleanValue3 ? j2 : j4;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var2 = new androidx.compose.ui.graphics.a0(j7);
            androidx.compose.animation.core.l1 l1VarF = q1VarJ.f();
            i0Var.j0(297582231);
            if (l1VarF.c(Boolean.FALSE, Boolean.TRUE)) {
                w1VarI = new androidx.compose.animation.core.w1(150, 100, androidx.compose.animation.core.a0.f2464d);
                z2 = false;
            } else {
                z2 = false;
                w1VarI = androidx.compose.animation.core.c.i(100, 0, androidx.compose.animation.core.a0.f2464d, 2);
            }
            i0Var.s(z2);
            androidx.compose.animation.core.n1 n1VarG = androidx.compose.animation.core.u1.g(q1VarJ, a0Var, a0Var2, w1VarI, x1Var, i0Var, 0);
            androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{i0.f5646a.a(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.a0) n1VarG.getValue()).f7017a, 14))), g0.f5606a.a(Float.valueOf(androidx.compose.ui.graphics.a0.e(((androidx.compose.ui.graphics.a0) n1VarG.getValue()).f7017a)))}, fVar, i0Var, (i4 & 112) | 8);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final long j8 = j4;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.g4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j4.e(j2, j8, z, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }
}
