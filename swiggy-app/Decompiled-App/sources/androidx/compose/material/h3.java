package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f5632a = new androidx.compose.runtime.z2(new l1(2));
    public static final float b = 16.0f;

    public static final void a(final androidx.compose.ui.q qVar, final i3 i3Var, Function2 function2, Function2 function3, final androidx.compose.runtime.internal.f fVar, Function2 function4, int i2, boolean z, androidx.compose.ui.graphics.z0 z0Var, float f2, long j2, long j3, long j4, long j5, long j6, final androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, final int i3) {
        final Function2 function5;
        final Function2 function6;
        final Function2 function7;
        final int i4;
        final boolean z2;
        final androidx.compose.ui.graphics.z0 z0Var2;
        final float f3;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        final long j11;
        int i5;
        long jB;
        long j12;
        long j13;
        boolean z3;
        androidx.compose.ui.graphics.z0 z0Var3;
        float f4;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        long j14;
        long j15;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1135600301);
        int i6 = i3 | (i0Var.g(i3Var) ? 32 : 16) | 920325504;
        if (i0Var.Z(i6 & 1, (306783379 & i6) != 306783378)) {
            i0Var.e0();
            if ((i3 & 1) == 0 || i0Var.F()) {
                androidx.compose.foundation.shape.f fVar3 = ((k3) i0Var.k(l3.f5724a)).f5713c;
                float f5 = z0.f6104a;
                androidx.compose.runtime.z2 z2Var = d0.f5512a;
                long jG = ((c0) i0Var.k(z2Var)).g();
                long jB2 = d0.b(jG, i0Var);
                long jC = androidx.compose.ui.graphics.a0.c(0.32f, ((c0) i0Var.k(d0.f5512a)).c(), 14);
                long jA = ((c0) i0Var.k(z2Var)).a();
                i5 = 2;
                jB = d0.b(jA, i0Var);
                j12 = jC;
                j13 = jG;
                z3 = true;
                z0Var3 = fVar3;
                f4 = f5;
                function8 = l.f5716a;
                function9 = l.b;
                function10 = l.f5717c;
                j14 = jA;
                j15 = jB2;
            } else {
                i0Var.c0();
                function8 = function2;
                function9 = function3;
                function10 = function4;
                i5 = i2;
                z3 = z;
                z0Var3 = z0Var;
                f4 = f2;
                j13 = j2;
                j15 = j3;
                j12 = j4;
                j14 = j5;
                jB = j6;
            }
            i0Var.t();
            b(new androidx.compose.foundation.layout.n0(), qVar, i3Var, function8, function9, fVar, function10, i5, z3, z0Var3, f4, j13, j15, j12, j14, jB, fVar2, i0Var, (i6 << 3) & 2147483632, 100663686);
            function5 = function8;
            i0Var = i0Var;
            j11 = jB;
            j10 = j14;
            j9 = j12;
            j8 = j15;
            j7 = j13;
            z0Var2 = z0Var3;
            f3 = f4;
            i4 = i5;
            z2 = z3;
            function7 = function10;
            function6 = function9;
        } else {
            i0Var.c0();
            function5 = function2;
            function6 = function3;
            function7 = function4;
            i4 = i2;
            z2 = z;
            z0Var2 = z0Var;
            f3 = f2;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
            j11 = j6;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i3Var, function5, function6, fVar, function7, i4, z2, z0Var2, f3, j7, j8, j9, j10, j11, fVar2, i3) { // from class: androidx.compose.material.d3
                public final /* synthetic */ i3 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function2 f5517c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function2 f5518d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5519e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function2 f5520f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f5521g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f5522h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.z0 f5523i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f5524j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ long f5525k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ long f5526l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ long f5527m;
                public final /* synthetic */ long n;
                public final /* synthetic */ long o;
                public final /* synthetic */ androidx.compose.runtime.internal.f p;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(24583);
                    h3.a(this.f5516a, this.b, this.f5517c, this.f5518d, this.f5519e, this.f5520f, this.f5521g, this.f5522h, this.f5523i, this.f5524j, this.f5525k, this.f5526l, this.f5527m, this.n, this.o, this.p, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.foundation.layout.n0 n0Var, androidx.compose.ui.q qVar, final i3 i3Var, final Function2 function2, final Function2 function3, final androidx.compose.runtime.internal.f fVar, final Function2 function4, final int i2, final boolean z, final androidx.compose.ui.graphics.z0 z0Var, final float f2, final long j2, final long j3, final long j4, final long j5, final long j6, final androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        Function2 function5;
        int i6;
        androidx.compose.runtime.i0 i0Var;
        final androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(50073903);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(n0Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.g(i3Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            function5 = function2;
            i5 |= i0Var2.i(function5) ? 2048 : 1024;
        } else {
            function5 = function2;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.i(function3) ? 16384 : 8192;
        }
        int i7 = i3 & 196608;
        int i8 = Streams.DEFAULT_BUFFER_SIZE;
        if (i7 == 0) {
            i5 |= i0Var2.i(fVar) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var2.i(function4) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var2.e(i2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var2.h(false) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var2.i(null) ? 536870912 : 268435456;
        }
        int i9 = i5;
        if ((i4 & 6) == 0) {
            i6 = (i0Var2.h(z) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.g(z0Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var2.d(f2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var2.f(j2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var2.f(j3) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (i0Var2.f(j4)) {
                i8 = 131072;
            }
            i6 |= i8;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= i0Var2.f(j5) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= i0Var2.f(j6) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= i0Var2.i(fVar2) ? 67108864 : 33554432;
        }
        if (i0Var2.Z(i9 & 1, ((i9 & 306783379) == 306783378 && (38347923 & i6) == 38347922) ? false : true)) {
            i0Var2.e0();
            if ((i3 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            boolean z2 = (i9 & 14) == 4;
            Object objU = i0Var2.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new h2(n0Var);
                i0Var2.t0(objU);
            }
            final h2 h2Var = (h2) objU;
            i0Var = i0Var2;
            final Function2 function6 = function5;
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1236753028, new kotlin.jvm.functions.c() { // from class: androidx.compose.material.e3
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.q qVar3 = (androidx.compose.ui.q) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(qVar3) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        h2 h2Var2 = h2Var;
                        boolean zG = i0Var3.g(h2Var2);
                        androidx.compose.foundation.layout.n0 n0Var2 = n0Var;
                        boolean zG2 = zG | i0Var3.g(n0Var2);
                        Object objU2 = i0Var3.U();
                        if (zG2 || objU2 == androidx.compose.runtime.l.f6605a) {
                            objU2 = new w1(3, h2Var2, n0Var2);
                            i0Var3.t0(objU2);
                        }
                        kotlin.jvm.internal.u.b(androidx.compose.foundation.layout.c.f(qVar3, (Function1) objU2), null, j5, j6, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1761194824, new a3(i2, function6, fVar2, function4, h2Var2, function3, fVar, i3Var), i0Var3), i0Var3, 1572864, 50);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var);
            i0Var.j0(1400739380);
            qVar2 = qVar;
            fVarD.invoke(qVar2, i0Var, Integer.valueOf(((i9 >> 3) & 14) | 48));
            i0Var.s(false);
        } else {
            i0Var = i0Var2;
            qVar2 = qVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    h3.b(n0Var, qVar2, i3Var, function2, function3, fVar, function4, i2, z, z0Var, f2, j2, j3, j4, j5, j6, fVar2, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(int i2, Function2 function2, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.internal.f fVar2, Function2 function3, androidx.compose.foundation.layout.x2 x2Var, Function2 function4, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(675142332);
        int i4 = i3 | (i0Var.h(false) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(x2Var) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304);
        if (i0Var.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new g3();
                i0Var.t0(objU);
            }
            g3 g3Var = (g3) objU;
            boolean z = ((i4 & 896) == 256) | ((3670016 & i4) == 1048576) | ((458752 & i4) == 131072) | ((i4 & 112) == 32) | ((i4 & 14) == 4) | ((29360128 & i4) == 8388608) | ((i4 & 7168) == 2048);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                a3 a3Var = new a3(function2, fVar2, function3, i2, x2Var, g3Var, function4, fVar);
                i0Var.t0(a3Var);
                objU2 = a3Var;
            }
            androidx.compose.ui.layout.f0.b(null, (Function2) objU2, i0Var, 0, 1);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(i2, function2, fVar, fVar2, function3, x2Var, function4, i3);
        }
    }

    public static final i3 d(androidx.compose.runtime.m mVar) {
        c1 c1VarA = b1.a(DrawerValue.Closed, mVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new q3();
            i0Var.t0(objU);
        }
        q3 q3Var = (q3) objU;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        Object objU2 = i0Var2.U();
        if (objU2 == w0Var) {
            objU2 = new i3(c1VarA, q3Var);
            i0Var2.t0(objU2);
        }
        return (i3) objU2;
    }
}
