package in.swiggy.android.dls.compose.utils;

import androidx.activity.m0;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.s;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.x1;
import androidx.compose.animation.core.z;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.compose.screen.host.q4;
import in.swiggy.android.dls.compose.addbutton.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f44954a = new s(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3 A[PHI: r0 r1 r2 r6
  0x00b3: PHI (r0v6 float) = (r0v3 float), (r0v8 float) binds: [B:72:0x00cb, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r1v20 float) = (r1v6 float), (r1v21 float) binds: [B:72:0x00cb, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r2v19 int) = (r2v13 int), (r2v20 int) binds: [B:72:0x00cb, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r6v15 long) = (r6v2 long), (r6v1 long) binds: [B:72:0x00cb, B:60:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0157  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void a(float f2, float f3, final int i2, final int i3, long j2, long j3, m mVar, final q qVar) {
        final float f4;
        int i4;
        float f5;
        int i5;
        int i6;
        long j4;
        int i7;
        int i8;
        int i9;
        long j5;
        int i10;
        float f6;
        float f7;
        long j6;
        androidx.compose.ui.graphics.drawscope.h hVar;
        int iHashCode;
        Function0 function0;
        Function2 function2;
        boolean z;
        boolean z2;
        Object objU;
        final long j7;
        final float f8;
        final long j8;
        y1 y1VarW;
        int i11;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-66821139);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
            f4 = f2;
        } else if ((i2 & 6) == 0) {
            f4 = f2;
            i4 = (i0Var.d(f4) ? 4 : 2) | i2;
        } else {
            f4 = f2;
            i4 = i2;
        }
        if ((i3 & 2) == 0) {
            f5 = f3;
            int i13 = i0Var.d(f5) ? 32 : 16;
            i5 = i4 | i13;
            i6 = i3 & 4;
            if (i6 != 0) {
                i8 = i5 | 384;
                j4 = j2;
            } else {
                j4 = j2;
                if (i0Var.f(j4)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i8 = i5 | i7;
            }
            i9 = i3 & 8;
            if (i9 != 0) {
                if ((i2 & 3072) == 0) {
                    j5 = j3;
                    if (i0Var.f(j5)) {
                        i10 = Barcode.FORMAT_PDF417;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                if ((i2 & 24576) == 0) {
                    if (i0Var.g(qVar)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i8 |= i11;
                }
                if ((i8 & 9363) == 9362 || !i0Var.I()) {
                    i0Var.e0();
                    if ((i2 & 1) != 0 || i0Var.F()) {
                        if (i12 != 0) {
                            f6 = 24.0f;
                        } else {
                            f6 = f4;
                        }
                        if ((i3 & 2) != 0) {
                            i8 &= -113;
                            f7 = 4.0f;
                        } else {
                            f7 = f5;
                        }
                        if (i6 != 0) {
                            j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                        }
                        if (i9 != 0) {
                            j6 = in.swiggy.android.dls.compose.theme.a.b;
                        }
                        long j9 = j4;
                        i0Var.t();
                        hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                        z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                        iHashCode = Long.hashCode(i0Var.T);
                        k kVarM = i0Var.m();
                        q qVarD = j.d(i0Var, qVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        float f9 = f7;
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            w.A(iHashCode, i0Var, iHashCode, function2);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        n nVar = n.b;
                        q qVarO = n2.o(nVar, f6);
                        i0Var.j0(-1633490746);
                        boolean zI = i0Var.i(hVar);
                        if ((i8 & 7168) == 2048) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = zI | z;
                        objU = i0Var.U();
                        if (z2 || objU == l.f6605a) {
                            objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        f2.c(qVarO, (Function1) objU, i0Var, 0);
                        b(f9, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j9, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar, f6), androidx.compose.foundation.shape.g.f4514a));
                        i0Var.s(true);
                        f4 = f6;
                        j7 = j6;
                        f8 = f9;
                        j8 = j9;
                    } else {
                        i0Var.c0();
                        if ((i3 & 2) != 0) {
                            i8 &= -113;
                        }
                        f6 = f4;
                        f7 = f5;
                    }
                    j6 = j5;
                    long j10 = j4;
                    i0Var.t();
                    hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                    iHashCode = Long.hashCode(i0Var.T);
                    k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    float f10 = f7;
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        w.A(iHashCode, i0Var, iHashCode, function2);
                    } else {
                        w.A(iHashCode, i0Var, iHashCode, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    n nVar2 = n.b;
                    q qVarO2 = n2.o(nVar2, f6);
                    i0Var.j0(-1633490746);
                    boolean zI2 = i0Var.i(hVar);
                    if ((i8 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zI2 | z;
                    objU = i0Var.U();
                    if (z2) {
                        objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                        i0Var.t0(objU);
                    } else {
                        objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    f2.c(qVarO2, (Function1) objU, i0Var, 0);
                    b(f10, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j10, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar2, f6), androidx.compose.foundation.shape.g.f4514a));
                    i0Var.s(true);
                    f4 = f6;
                    j7 = j6;
                    f8 = f10;
                    j8 = j10;
                } else {
                    i0Var.c0();
                    f8 = f5;
                    j8 = j4;
                    j7 = j5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.utils.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            c.a(f4, f8, iT, i3, j8, j7, (m) obj, qVar);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 3072;
            j5 = j3;
            if ((i2 & 24576) == 0) {
                if (i0Var.g(qVar)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i8 |= i11;
            }
            if ((i8 & 9363) == 9362) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                } else {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                }
                long j11 = j4;
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD3 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode = Long.hashCode(i0Var.T);
                k kVarM3 = i0Var.m();
                q qVarD3 = j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                float f11 = f7;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                } else {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                n nVar3 = n.b;
                q qVarO3 = n2.o(nVar3, f6);
                i0Var.j0(-1633490746);
                boolean zI3 = i0Var.i(hVar);
                if ((i8 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI3 | z;
                objU = i0Var.U();
                if (z2) {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                f2.c(qVarO3, (Function1) objU, i0Var, 0);
                b(f11, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j11, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar3, f6), androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                f4 = f6;
                j7 = j6;
                f8 = f11;
                j8 = j11;
            } else {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                } else {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                }
                long j12 = j4;
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD4 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode = Long.hashCode(i0Var.T);
                k kVarM4 = i0Var.m();
                q qVarD4 = j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                float f12 = f7;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                } else {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                n nVar4 = n.b;
                q qVarO4 = n2.o(nVar4, f6);
                i0Var.j0(-1633490746);
                boolean zI4 = i0Var.i(hVar);
                if ((i8 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI4 | z;
                objU = i0Var.U();
                if (z2) {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                f2.c(qVarO4, (Function1) objU, i0Var, 0);
                b(f12, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j12, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar4, f6), androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                f4 = f6;
                j7 = j6;
                f8 = f12;
                j8 = j12;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.utils.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        c.a(f4, f8, iT, i3, j8, j7, (m) obj, qVar);
                        return Unit.f87273a;
                    }
                };
            }
        }
        f5 = f3;
        i5 = i4 | i13;
        i6 = i3 & 4;
        if (i6 != 0) {
            i8 = i5 | 384;
            j4 = j2;
        } else {
            j4 = j2;
            if (i0Var.f(j4)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i8 = i5 | i7;
        }
        i9 = i3 & 8;
        if (i9 != 0) {
            if ((i2 & 3072) == 0) {
                j5 = j3;
                if (i0Var.f(j5)) {
                    i10 = Barcode.FORMAT_PDF417;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            if ((i2 & 24576) == 0) {
                if (i0Var.g(qVar)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i8 |= i11;
            }
            if ((i8 & 9363) == 9362) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                } else {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                }
                long j13 = j4;
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD5 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode = Long.hashCode(i0Var.T);
                k kVarM5 = i0Var.m();
                q qVarD5 = j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                float f13 = f7;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD5, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                } else {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                n nVar5 = n.b;
                q qVarO5 = n2.o(nVar5, f6);
                i0Var.j0(-1633490746);
                boolean zI5 = i0Var.i(hVar);
                if ((i8 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI5 | z;
                objU = i0Var.U();
                if (z2) {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                f2.c(qVarO5, (Function1) objU, i0Var, 0);
                b(f13, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j13, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar5, f6), androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                f4 = f6;
                j7 = j6;
                f8 = f13;
                j8 = j13;
            } else {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                } else {
                    if (i12 != 0) {
                        f6 = 24.0f;
                    } else {
                        f6 = f4;
                    }
                    if ((i3 & 2) != 0) {
                        i8 &= -113;
                        f7 = 4.0f;
                    } else {
                        f7 = f5;
                    }
                    if (i6 != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    }
                    if (i9 != 0) {
                        j6 = in.swiggy.android.dls.compose.theme.a.b;
                    } else {
                        j6 = j5;
                    }
                }
                long j14 = j4;
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD6 = r.d(androidx.compose.ui.b.f6879a, false);
                iHashCode = Long.hashCode(i0Var.T);
                k kVarM6 = i0Var.m();
                q qVarD6 = j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                float f14 = f7;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD6, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM6, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S) {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                } else {
                    w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD6, androidx.compose.ui.node.f.f7794d);
                n nVar6 = n.b;
                q qVarO6 = n2.o(nVar6, f6);
                i0Var.j0(-1633490746);
                boolean zI6 = i0Var.i(hVar);
                if ((i8 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI6 | z;
                objU = i0Var.U();
                if (z2) {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                f2.c(qVarO6, (Function1) objU, i0Var, 0);
                b(f14, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j14, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar6, f6), androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                f4 = f6;
                j7 = j6;
                f8 = f14;
                j8 = j14;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.utils.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        c.a(f4, f8, iT, i3, j8, j7, (m) obj, qVar);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 3072;
        j5 = j3;
        if ((i2 & 24576) == 0) {
            if (i0Var.g(qVar)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i8 |= i11;
        }
        if ((i8 & 9363) == 9362) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    f6 = 24.0f;
                } else {
                    f6 = f4;
                }
                if ((i3 & 2) != 0) {
                    i8 &= -113;
                    f7 = 4.0f;
                } else {
                    f7 = f5;
                }
                if (i6 != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                }
                if (i9 != 0) {
                    j6 = in.swiggy.android.dls.compose.theme.a.b;
                } else {
                    j6 = j5;
                }
            } else {
                if (i12 != 0) {
                    f6 = 24.0f;
                } else {
                    f6 = f4;
                }
                if ((i3 & 2) != 0) {
                    i8 &= -113;
                    f7 = 4.0f;
                } else {
                    f7 = f5;
                }
                if (i6 != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                }
                if (i9 != 0) {
                    j6 = in.swiggy.android.dls.compose.theme.a.b;
                } else {
                    j6 = j5;
                }
            }
            long j15 = j4;
            i0Var.t();
            hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
            z0 z0VarD7 = r.d(androidx.compose.ui.b.f6879a, false);
            iHashCode = Long.hashCode(i0Var.T);
            k kVarM7 = i0Var.m();
            q qVarD7 = j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            float f15 = f7;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD7, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM7, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                w.A(iHashCode, i0Var, iHashCode, function2);
            } else {
                w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.f7794d);
            n nVar7 = n.b;
            q qVarO7 = n2.o(nVar7, f6);
            i0Var.j0(-1633490746);
            boolean zI7 = i0Var.i(hVar);
            if ((i8 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            z2 = zI7 | z;
            objU = i0Var.U();
            if (z2) {
                objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                i0Var.t0(objU);
            } else {
                objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            f2.c(qVarO7, (Function1) objU, i0Var, 0);
            b(f15, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j15, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar7, f6), androidx.compose.foundation.shape.g.f4514a));
            i0Var.s(true);
            f4 = f6;
            j7 = j6;
            f8 = f15;
            j8 = j15;
        } else {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    f6 = 24.0f;
                } else {
                    f6 = f4;
                }
                if ((i3 & 2) != 0) {
                    i8 &= -113;
                    f7 = 4.0f;
                } else {
                    f7 = f5;
                }
                if (i6 != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                }
                if (i9 != 0) {
                    j6 = in.swiggy.android.dls.compose.theme.a.b;
                } else {
                    j6 = j5;
                }
            } else {
                if (i12 != 0) {
                    f6 = 24.0f;
                } else {
                    f6 = f4;
                }
                if ((i3 & 2) != 0) {
                    i8 &= -113;
                    f7 = 4.0f;
                } else {
                    f7 = f5;
                }
                if (i6 != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                }
                if (i9 != 0) {
                    j6 = in.swiggy.android.dls.compose.theme.a.b;
                } else {
                    j6 = j5;
                }
            }
            long j16 = j4;
            i0Var.t();
            hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(f7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
            z0 z0VarD8 = r.d(androidx.compose.ui.b.f6879a, false);
            iHashCode = Long.hashCode(i0Var.T);
            k kVarM8 = i0Var.m();
            q qVarD8 = j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            float f16 = f7;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD8, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM8, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                w.A(iHashCode, i0Var, iHashCode, function2);
            } else {
                w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
            n nVar8 = n.b;
            q qVarO8 = n2.o(nVar8, f6);
            i0Var.j0(-1633490746);
            boolean zI8 = i0Var.i(hVar);
            if ((i8 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            z2 = zI8 | z;
            objU = i0Var.U();
            if (z2) {
                objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                i0Var.t0(objU);
            } else {
                objU = new in.swiggy.android.composer.common.c(hVar, j6, 1);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            f2.c(qVarO8, (Function1) objU, i0Var, 0);
            b(f16, ((i8 >> 3) & 112) | ((i8 << 3) & 896), j16, i0Var, androidx.compose.ui.draw.n.a(n2.o(nVar8, f6), androidx.compose.foundation.shape.g.f4514a));
            i0Var.s(true);
            f4 = f6;
            j7 = j6;
            f8 = f16;
            j8 = j16;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.utils.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    c.a(f4, f8, iT, i3, j8, j7, (m) obj, qVar);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    public static final void b(final float f2, int i2, final long j2, m mVar, q qVar) {
        int i3;
        ?? r13;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2030973592);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.f(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.d(f2) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && i0Var2.I()) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            final androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26);
            androidx.compose.animation.core.i0 i0VarH = u1.h(null, i0Var2, 1);
            x1 x1Var = androidx.compose.animation.core.c.f2489j;
            z zVar = a0.f2464d;
            final h0 h0VarC = u1.c(i0VarH, 0, 5, x1Var, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6660, 0, zVar, 2), null), null, i0Var2, 33208, 16);
            final h0 h0VarB = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 286.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, zVar, 2), null), null, i0Var2, 4536, 8);
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            Object obj = l.f6605a;
            if (objU == obj) {
                objU = new u(10);
                i0Var2.t0(objU);
            }
            i0Var2.s(false);
            final h0 h0VarB2 = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU), null), null, i0Var2, 4536, 8);
            i0Var2.j0(1849434622);
            Object objU2 = i0Var2.U();
            if (objU2 == obj) {
                objU2 = new u(11);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            final h0 h0VarB3 = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU2), null), null, i0Var2, 4536, 8);
            i0 i0Var3 = i0Var2;
            q qVarO = n2.o(androidx.compose.ui.semantics.r.b(qVar, true, new m0(10)), 40.0f);
            i0Var3.j0(-1224400529);
            boolean zG = i0Var3.g(h0VarC) | i0Var3.g(h0VarB2) | i0Var3.g(h0VarB3) | i0Var3.g(h0VarB) | ((((i3 & 896) ^ 384) > 256 && i0Var3.d(f2)) || (i3 & 384) == 256) | ((((i3 & 112) ^ 48) > 32 && i0Var3.f(j2)) || (i3 & 48) == 32) | i0Var3.i(hVar);
            Object objU3 = i0Var3.U();
            if (zG || objU3 == obj) {
                r13 = 0;
                Object obj2 = new Function1() { // from class: in.swiggy.android.dls.compose.utils.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj3;
                        dVar.getClass();
                        float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                        y2 y2Var = h0VarB3;
                        float fAbs = Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue());
                        float fFloatValue2 = (((f2 / 20.0f) * 57.29578f) / 2.0f) + ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f);
                        float fMax = Math.max(fAbs, 0.1f);
                        androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                        float f3 = hVar2.f7089a / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) - (2.0f * f3);
                        androidx.compose.ui.graphics.drawscope.d.q0(dVar, j2, fFloatValue2, fMax, (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar2, 832);
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(obj2);
                objU3 = obj2;
            } else {
                r13 = 0;
            }
            i0Var3.s(r13);
            f2.c(qVarO, (Function1) objU3, i0Var3, r13);
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q4(qVar, j2, f2, i2);
        }
    }
}
