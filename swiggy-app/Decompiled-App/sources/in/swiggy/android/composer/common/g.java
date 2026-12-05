package in.swiggy.android.composer.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.s0;
import androidx.compose.material.e1;
import androidx.compose.material.o0;
import androidx.compose.material.t2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f37673a = new androidx.compose.runtime.internal.f(new yf(8), false, 1735255890);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new yf(9), false, 182928049);

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0131  */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void a(androidx.compose.ui.q qVar, final float f2, final float f3, long j2, long j3, int i2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        long j4;
        int i5;
        long j5;
        int i6;
        int i7;
        int i8;
        boolean z;
        final androidx.compose.ui.q qVar2;
        i0 i0Var;
        final long j6;
        final int i9;
        final long j7;
        y1 y1VarW;
        int i10;
        androidx.compose.ui.n nVar;
        int i11;
        int i12;
        androidx.compose.ui.graphics.drawscope.h hVar;
        Function0 function0;
        boolean zI;
        Object objU;
        int i13;
        int i14;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-814088298);
        int i15 = i3 | 6;
        if ((i4 & 8) == 0) {
            j4 = j2;
            int i16 = i0Var2.f(j4) ? Barcode.FORMAT_PDF417 : 1024;
            i5 = i15 | i16;
            if ((i3 & 24576) == 0) {
                j5 = j3;
                if ((i4 & 16) == 0 || !i0Var2.f(j5)) {
                    i14 = 8192;
                } else {
                    i14 = 16384;
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            if ((i4 & 32) == 0) {
                i6 = i2;
                if (i0Var2.e(i6)) {
                    i7 = 131072;
                }
                i8 = i5 | i7;
                if ((74899 & i8) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var2.Z(i8 & 1, z)) {
                    i0Var2.e0();
                    i10 = i3 & 1;
                    nVar = androidx.compose.ui.n.b;
                    if (i10 != 0 || i0Var2.F()) {
                        if ((i4 & 8) != 0) {
                            j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                            i8 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            j5 = in.swiggy.android.dls.compose.theme.a.b;
                            i8 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            i8 &= -458753;
                            i6 = 2;
                        }
                        i11 = i6;
                        i12 = i8;
                        qVar2 = nVar;
                    } else {
                        i0Var2.c0();
                        if ((i4 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i8 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            i8 &= -458753;
                        }
                        i11 = i6;
                        i12 = i8;
                        qVar2 = qVar;
                    }
                    i0Var2.t();
                    hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    long j8 = j4;
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.q qVarO = n2.o(nVar, f2);
                    zI = i0Var2.i(hVar) | ((((i12 & 57344) ^ 24576) <= 16384 && i0Var2.f(j5)) || (i12 & 24576) == 16384);
                    objU = i0Var2.U();
                    if (!zI || objU == androidx.compose.runtime.l.f6605a) {
                        i13 = 0;
                        objU = new c(hVar, j5, 0);
                        i0Var2.t0(objU);
                    } else {
                        i13 = 0;
                    }
                    f2.c(qVarO, (Function1) objU, i0Var2, i13);
                    i0Var = i0Var2;
                    t2.a(n2.o(qVar2, f2), j8, f3, 0L, i11, i0Var, ((i12 >> 6) & 112) | 384 | ((i12 >> 3) & 57344), 8);
                    i0Var.s(true);
                    j6 = j5;
                    j7 = j8;
                    i9 = i11;
                } else {
                    i0Var2.c0();
                    qVar2 = qVar;
                    i0Var = i0Var2;
                    j6 = j5;
                    i9 = i6;
                    j7 = j4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            g.a(qVar2, f2, f3, j7, j6, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 = i2;
            i7 = Streams.DEFAULT_BUFFER_SIZE;
            i8 = i5 | i7;
            if ((74899 & i8) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i8 & 1, z)) {
                i0Var2.e0();
                i10 = i3 & 1;
                nVar = androidx.compose.ui.n.b;
                if (i10 != 0) {
                    if ((i4 & 8) != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                        i8 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        j5 = in.swiggy.android.dls.compose.theme.a.b;
                        i8 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i8 &= -458753;
                        i6 = 2;
                    }
                    i11 = i6;
                    i12 = i8;
                    qVar2 = nVar;
                } else {
                    if ((i4 & 8) != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                        i8 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        j5 = in.swiggy.android.dls.compose.theme.a.b;
                        i8 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i8 &= -458753;
                        i6 = 2;
                    }
                    i11 = i6;
                    i12 = i8;
                    qVar2 = nVar;
                }
                i0Var2.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                long j9 = j4;
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.q qVarO2 = n2.o(nVar, f2);
                zI = i0Var2.i(hVar) | ((((i12 & 57344) ^ 24576) <= 16384 && i0Var2.f(j5)) || (i12 & 24576) == 16384);
                objU = i0Var2.U();
                if (zI) {
                    i13 = 0;
                    objU = new c(hVar, j5, 0);
                    i0Var2.t0(objU);
                } else {
                    i13 = 0;
                    objU = new c(hVar, j5, 0);
                    i0Var2.t0(objU);
                }
                f2.c(qVarO2, (Function1) objU, i0Var2, i13);
                i0Var = i0Var2;
                t2.a(n2.o(qVar2, f2), j9, f3, 0L, i11, i0Var, ((i12 >> 6) & 112) | 384 | ((i12 >> 3) & 57344), 8);
                i0Var.s(true);
                j6 = j5;
                j7 = j9;
                i9 = i11;
            } else {
                i0Var2.c0();
                qVar2 = qVar;
                i0Var = i0Var2;
                j6 = j5;
                i9 = i6;
                j7 = j4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g.a(qVar2, f2, f3, j7, j6, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        j4 = j2;
        i5 = i15 | i16;
        if ((i3 & 24576) == 0) {
            j5 = j3;
            if ((i4 & 16) == 0) {
                i14 = 8192;
            } else {
                i14 = 8192;
            }
            i5 |= i14;
        } else {
            j5 = j3;
        }
        if ((i4 & 32) == 0) {
            i6 = i2;
            if (i0Var2.e(i6)) {
                i7 = 131072;
            }
            i8 = i5 | i7;
            if ((74899 & i8) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i8 & 1, z)) {
                i0Var2.e0();
                i10 = i3 & 1;
                nVar = androidx.compose.ui.n.b;
                if (i10 != 0) {
                    if ((i4 & 8) != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                        i8 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        j5 = in.swiggy.android.dls.compose.theme.a.b;
                        i8 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i8 &= -458753;
                        i6 = 2;
                    }
                    i11 = i6;
                    i12 = i8;
                    qVar2 = nVar;
                } else {
                    if ((i4 & 8) != 0) {
                        j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                        i8 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        j5 = in.swiggy.android.dls.compose.theme.a.b;
                        i8 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i8 &= -458753;
                        i6 = 2;
                    }
                    i11 = i6;
                    i12 = i8;
                    qVar2 = nVar;
                }
                i0Var2.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                long j10 = j4;
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.q qVarO3 = n2.o(nVar, f2);
                zI = i0Var2.i(hVar) | ((((i12 & 57344) ^ 24576) <= 16384 && i0Var2.f(j5)) || (i12 & 24576) == 16384);
                objU = i0Var2.U();
                if (zI) {
                    i13 = 0;
                    objU = new c(hVar, j5, 0);
                    i0Var2.t0(objU);
                } else {
                    i13 = 0;
                    objU = new c(hVar, j5, 0);
                    i0Var2.t0(objU);
                }
                f2.c(qVarO3, (Function1) objU, i0Var2, i13);
                i0Var = i0Var2;
                t2.a(n2.o(qVar2, f2), j10, f3, 0L, i11, i0Var, ((i12 >> 6) & 112) | 384 | ((i12 >> 3) & 57344), 8);
                i0Var.s(true);
                j6 = j5;
                j7 = j10;
                i9 = i11;
            } else {
                i0Var2.c0();
                qVar2 = qVar;
                i0Var = i0Var2;
                j6 = j5;
                i9 = i6;
                j7 = j4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g.a(qVar2, f2, f3, j7, j6, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 = i2;
        i7 = Streams.DEFAULT_BUFFER_SIZE;
        i8 = i5 | i7;
        if ((74899 & i8) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i8 & 1, z)) {
            i0Var2.e0();
            i10 = i3 & 1;
            nVar = androidx.compose.ui.n.b;
            if (i10 != 0) {
                if ((i4 & 8) != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    i8 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    j5 = in.swiggy.android.dls.compose.theme.a.b;
                    i8 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i8 &= -458753;
                    i6 = 2;
                }
                i11 = i6;
                i12 = i8;
                qVar2 = nVar;
            } else {
                if ((i4 & 8) != 0) {
                    j4 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    i8 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    j5 = in.swiggy.android.dls.compose.theme.a.b;
                    i8 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i8 &= -458753;
                    i6 = 2;
                }
                i11 = i6;
                i12 = i8;
                qVar2 = nVar;
            }
            i0Var2.t();
            hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 26);
            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            long j11 = j4;
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarO4 = n2.o(nVar, f2);
            zI = i0Var2.i(hVar) | ((((i12 & 57344) ^ 24576) <= 16384 && i0Var2.f(j5)) || (i12 & 24576) == 16384);
            objU = i0Var2.U();
            if (zI) {
                i13 = 0;
                objU = new c(hVar, j5, 0);
                i0Var2.t0(objU);
            } else {
                i13 = 0;
                objU = new c(hVar, j5, 0);
                i0Var2.t0(objU);
            }
            f2.c(qVarO4, (Function1) objU, i0Var2, i13);
            i0Var = i0Var2;
            t2.a(n2.o(qVar2, f2), j11, f3, 0L, i11, i0Var, ((i12 >> 6) & 112) | 384 | ((i12 >> 3) & 57344), 8);
            i0Var.s(true);
            j6 = j5;
            j7 = j11;
            i9 = i11;
        } else {
            i0Var2.c0();
            qVar2 = qVar;
            i0Var = i0Var2;
            j6 = j5;
            i9 = i6;
            j7 = j4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g.a(qVar2, f2, f3, j7, j6, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(List list, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-803753973);
        int i3 = (i0Var.i(list) ? 32 : 16) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h(null, i0Var, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1332, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), null, i0Var, 4536, 8);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 32.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.draw.h.d(n2.o(nVar, 32.0f), ((Number) h0VarB.getValue()).floatValue());
            boolean zI = i0Var.i(list);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new u(list, i4);
                i0Var.t0(objU);
            }
            f2.c(qVarD2, (Function1) objU, i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 1, list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0140  */
    /* JADX WARN: Code duplicated, block: B:105:0x0143  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:114:0x016c  */
    /* JADX WARN: Code duplicated, block: B:115:0x016f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0175  */
    /* JADX WARN: Code duplicated, block: B:120:0x017a  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:131:0x021f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0228  */
    /* JADX WARN: Code duplicated, block: B:136:0x0252  */
    /* JADX WARN: Code duplicated, block: B:138:0x025d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0286  */
    /* JADX WARN: Code duplicated, block: B:143:0x028f  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:151:0x02da  */
    /* JADX WARN: Code duplicated, block: B:154:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0319  */
    /* JADX WARN: Code duplicated, block: B:159:0x033c  */
    /* JADX WARN: Code duplicated, block: B:160:0x033e  */
    /* JADX WARN: Code duplicated, block: B:163:0x034f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0354  */
    /* JADX WARN: Code duplicated, block: B:167:0x0357  */
    /* JADX WARN: Code duplicated, block: B:171:0x037e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0380  */
    /* JADX WARN: Code duplicated, block: B:175:0x0388 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x038e  */
    /* JADX WARN: Code duplicated, block: B:181:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:182:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:185:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0415  */
    /* JADX WARN: Code duplicated, block: B:189:0x0435 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0437  */
    /* JADX WARN: Code duplicated, block: B:192:0x0463  */
    /* JADX WARN: Code duplicated, block: B:195:0x0477  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x011d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0127  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    public static final void c(boolean z, Function0 function0, long j2, long j3, final long j4, long j5, androidx.compose.ui.unit.g gVar, androidx.compose.ui.unit.g gVar2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        long j6;
        long j7;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        i0 i0Var;
        boolean z3;
        Function0 function1;
        final long j8;
        final long j9;
        final long j10;
        final androidx.compose.ui.unit.g gVar3;
        final androidx.compose.ui.unit.g gVar4;
        y1 y1VarW;
        long jC;
        long jC2;
        androidx.compose.ui.unit.g gVar5;
        androidx.compose.ui.unit.g gVar6;
        int i13;
        androidx.compose.ui.unit.g gVar7;
        Object objU;
        w0 w0Var;
        View view;
        float f2;
        float f3;
        final float f4;
        int iV0;
        int iV1;
        int i14;
        y2 y2VarC;
        final float f5;
        long j11;
        z2 z2Var;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long jC3;
        long jC4;
        final h1 h1VarW;
        long j17;
        h1 h1VarW2;
        long jA;
        boolean z4;
        boolean zG;
        Object objU2;
        w0 w0Var2;
        boolean z5;
        boolean z6;
        Object objU3;
        Function0 function2;
        boolean zG2;
        Object objU4;
        boolean zG3;
        Object objU5;
        int i15;
        int i16;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-470412162);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.i(function0) ? 32 : 16;
        }
        int i17 = i3 & 4;
        if (i17 == 0) {
            if ((i2 & 384) == 0) {
                j6 = j2;
                i4 |= i0Var2.f(j6) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                j7 = j3;
                if ((i3 & 8) == 0 || !i0Var2.f(j7)) {
                    i16 = 1024;
                } else {
                    i16 = Barcode.FORMAT_PDF417;
                }
                i4 |= i16;
            } else {
                j7 = j3;
            }
            if ((i2 & 24576) == 0) {
                if (i0Var2.f(j4)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i4 |= i15;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (i0Var2.f(j5)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((i2 & 1572864) == 0) {
                    int i18 = i4;
                    if (i0Var2.g(gVar)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i9 = i18 | i8;
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i9 |= 12582912;
                } else if ((i2 & 12582912) != 0) {
                    if (i0Var2.g(gVar2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i9 |= i11;
                }
                i12 = i9;
                if ((i12 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var2.Z(i12 & 1, z2)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0 || i0Var2.F()) {
                        if (i17 != 0) {
                            jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                        } else {
                            jC = j6;
                        }
                        if ((i3 & 8) != 0) {
                            i12 &= -7169;
                            j7 = jC;
                        }
                        if (i5 != 0) {
                            jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                        } else {
                            jC2 = j5;
                        }
                        if (i7 != 0) {
                            gVar5 = null;
                        } else {
                            gVar5 = gVar;
                        }
                        gVar6 = i10 == 0 ? gVar2 : null;
                        i13 = i12;
                        gVar7 = gVar5;
                    } else {
                        i0Var2.c0();
                        if ((i3 & 8) != 0) {
                            i12 &= -7169;
                        }
                        gVar6 = gVar2;
                        i13 = i12;
                        jC = j6;
                        jC2 = j5;
                        gVar7 = gVar;
                    }
                    i0Var2.t();
                    objU = i0Var2.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                    view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                    if (gVar7 != null) {
                        f2 = gVar7.f8729a;
                    } else {
                        f2 = 40.0f;
                    }
                    androidx.compose.ui.unit.g gVar8 = gVar7;
                    if (gVar6 != null) {
                        f3 = gVar6.f8729a;
                    } else {
                        f3 = 24.0f;
                    }
                    androidx.compose.ui.unit.g gVar9 = gVar6;
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    f4 = f3;
                    iV0 = (int) dVar.v0(3.0f);
                    iV1 = (int) dVar.v0((f2 - 18.0f) - 3.0f);
                    if (z) {
                        i14 = iV1;
                    } else {
                        i14 = iV0;
                    }
                    y2VarC = androidx.compose.animation.core.e.c(i14, null, null, i0Var2, 0, 14);
                    i0Var = i0Var2;
                    o0 o0Var = (o0) i0Var.k(e1.f5543a);
                    float f6 = ((androidx.compose.ui.unit.g) i0Var.k(e1.b)).f8729a + 1.0f;
                    androidx.compose.runtime.x xVar = androidx.compose.material.i0.f5646a;
                    f5 = f2;
                    j11 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar)).f7017a;
                    z2Var = androidx.compose.material.d0.f5512a;
                    if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                        androidx.compose.ui.graphics.i0.l(j11);
                    } else {
                        androidx.compose.ui.graphics.i0.l(j11);
                    }
                    androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                    j12 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar)).f7017a;
                    if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                        androidx.compose.ui.graphics.i0.l(j12);
                    } else {
                        androidx.compose.ui.graphics.i0.l(j12);
                    }
                    long jF = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j4, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                    j13 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar)).f7017a;
                    if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                        androidx.compose.ui.graphics.i0.l(j13);
                    } else {
                        androidx.compose.ui.graphics.i0.l(j13);
                    }
                    j14 = jC;
                    androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j7, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                    j15 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar)).f7017a;
                    if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                        androidx.compose.ui.graphics.i0.l(j15);
                    } else {
                        androidx.compose.ui.graphics.i0.l(j15);
                    }
                    j16 = j7;
                    long jF2 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC2, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                    jC3 = androidx.compose.ui.graphics.a0.c(1.0f, j4, 14);
                    jC4 = androidx.compose.ui.graphics.a0.c(1.0f, jC2, 14);
                    androidx.compose.ui.graphics.a0.c(1.0f, jF, 14);
                    androidx.compose.ui.graphics.a0.c(1.0f, jF2, 14);
                    i0Var.j0(-1176343362);
                    if (!z) {
                        jC3 = jC4;
                    }
                    h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(jC3), i0Var);
                    i0Var.s(false);
                    i0Var.j0(-66424183);
                    if (z) {
                        j17 = j14;
                    } else {
                        j17 = j16;
                    }
                    h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j17), i0Var);
                    i0Var.s(false);
                    if (androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a, ((androidx.compose.material.c0) i0Var.k(z2Var)).g()) || o0Var == null) {
                        i0Var.j0(431303778);
                        i0Var.s(false);
                        jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                    } else {
                        i0Var.j0(431222775);
                        jA = o0.a(f6, 0, ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a, i0Var);
                        i0Var.s(false);
                    }
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_select);
                    String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_unselect);
                    if ((i13 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zG = z4 | i0Var.g(strA) | i0Var.g(strA2);
                    objU2 = i0Var.U();
                    if (zG) {
                        w0Var2 = w0Var;
                    } else {
                        w0Var2 = w0Var;
                        if (objU2 == w0Var2) {
                            z3 = z;
                        }
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2);
                        androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(2);
                        boolean zI = i0Var.i(view);
                        if ((i13 & 112) == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z5 | zI;
                        objU3 = i0Var.U();
                        if (!z6 || objU3 == w0Var2) {
                            function1 = function0;
                            objU3 = new l0(16, view, function1);
                            i0Var.t0(objU3);
                        } else {
                            function1 = function0;
                        }
                        androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA, z3, lVar, kVar, (Function1) objU3), 2.0f);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                        androidx.compose.ui.node.g.N0.getClass();
                        function2 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function2);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.ui.g gVar10 = androidx.compose.ui.b.f6882e;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.q qVarL = n2.l(wVar.a(nVar, gVar10), f5, f4);
                        zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                        objU4 = i0Var.U();
                        if (zG2 || objU4 == w0Var2) {
                            objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                    dVar2.getClass();
                                    long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                    float fV0 = dVar2.v0(f5);
                                    float fV1 = dVar2.v0(f4);
                                    float f7 = fV1 / 2.0f;
                                    dVar2.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(fV0 - f7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU4);
                        }
                        f2.c(qVarL, (Function1) objU4, i0Var, 0);
                        androidx.compose.ui.q qVarA2 = wVar.a(nVar, androidx.compose.ui.b.f6881d);
                        zG3 = i0Var.g(y2VarC);
                        objU5 = i0Var.U();
                        if (zG3 || objU5 == w0Var2) {
                            objU5 = new defpackage.r(y2VarC, 7);
                            i0Var.t0(objU5);
                        }
                        n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA2, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                        i0Var.s(true);
                        j10 = jC2;
                        j8 = j16;
                        j9 = j14;
                        gVar3 = gVar8;
                        gVar4 = gVar9;
                    }
                    z3 = z;
                    objU2 = new x(0, strA, strA2, z3);
                    i0Var.t0(objU2);
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarA3 = androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU2);
                    androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(2);
                    boolean zI2 = i0Var.i(view);
                    if ((i13 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zI2;
                    objU3 = i0Var.U();
                    if (z6) {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    } else {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA3, z3, lVar, kVar2, (Function1) objU3), 2.0f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.g gVar11 = androidx.compose.ui.b.f6882e;
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                    androidx.compose.ui.q qVarL2 = n2.l(wVar2.a(nVar2, gVar11), f5, f4);
                    zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                    objU4 = i0Var.U();
                    if (zG2) {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar2.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar2.v0(f5);
                                float fV1 = dVar2.v0(f4);
                                float f7 = fV1 / 2.0f;
                                dVar2.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(fV0 - f7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar2.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar2.v0(f5);
                                float fV1 = dVar2.v0(f4);
                                float f7 = fV1 / 2.0f;
                                dVar2.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(fV0 - f7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    }
                    f2.c(qVarL2, (Function1) objU4, i0Var, 0);
                    androidx.compose.ui.q qVarA4 = wVar2.a(nVar2, androidx.compose.ui.b.f6881d);
                    zG3 = i0Var.g(y2VarC);
                    objU5 = i0Var.U();
                    if (zG3) {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    }
                    n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA4, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                    i0Var.s(true);
                    j10 = jC2;
                    j8 = j16;
                    j9 = j14;
                    gVar3 = gVar8;
                    gVar4 = gVar9;
                } else {
                    i0Var = i0Var2;
                    z3 = z;
                    function1 = function0;
                    i0Var.c0();
                    j8 = j7;
                    j9 = j6;
                    j10 = j5;
                    gVar3 = gVar;
                    gVar4 = gVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final Function0 function3 = function1;
                    final boolean z7 = z3;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            g.c(z7, function3, j9, j8, j4, j10, gVar3, gVar4, (androidx.compose.runtime.m) obj, iT, i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            i9 = i4;
            i10 = i3 & 128;
            if (i10 != 0) {
                i9 |= 12582912;
            } else if ((i2 & 12582912) != 0) {
                if (i0Var2.g(gVar2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i9 |= i11;
            }
            i12 = i9;
            if ((i12 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var2.Z(i12 & 1, z2)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                    } else {
                        jC = j6;
                    }
                    if ((i3 & 8) != 0) {
                        i12 &= -7169;
                        j7 = jC;
                    }
                    if (i5 != 0) {
                        jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                    } else {
                        jC2 = j5;
                    }
                    if (i7 != 0) {
                        gVar5 = null;
                    } else {
                        gVar5 = gVar;
                    }
                    if (i10 == 0) {
                    }
                    i13 = i12;
                    gVar7 = gVar5;
                } else {
                    if (i17 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                    } else {
                        jC = j6;
                    }
                    if ((i3 & 8) != 0) {
                        i12 &= -7169;
                        j7 = jC;
                    }
                    if (i5 != 0) {
                        jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                    } else {
                        jC2 = j5;
                    }
                    if (i7 != 0) {
                        gVar5 = null;
                    } else {
                        gVar5 = gVar;
                    }
                    if (i10 == 0) {
                    }
                    i13 = i12;
                    gVar7 = gVar5;
                }
                i0Var2.t();
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                if (gVar7 != null) {
                    f2 = gVar7.f8729a;
                } else {
                    f2 = 40.0f;
                }
                androidx.compose.ui.unit.g gVar12 = gVar7;
                if (gVar6 != null) {
                    f3 = gVar6.f8729a;
                } else {
                    f3 = 24.0f;
                }
                androidx.compose.ui.unit.g gVar13 = gVar6;
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                f4 = f3;
                iV0 = (int) dVar2.v0(3.0f);
                iV1 = (int) dVar2.v0((f2 - 18.0f) - 3.0f);
                if (z) {
                    i14 = iV1;
                } else {
                    i14 = iV0;
                }
                y2VarC = androidx.compose.animation.core.e.c(i14, null, null, i0Var2, 0, 14);
                i0Var = i0Var2;
                o0 o0Var2 = (o0) i0Var.k(e1.f5543a);
                float f7 = ((androidx.compose.ui.unit.g) i0Var.k(e1.b)).f8729a + 1.0f;
                androidx.compose.runtime.x xVar2 = androidx.compose.material.i0.f5646a;
                f5 = f2;
                j11 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar2)).f7017a;
                z2Var = androidx.compose.material.d0.f5512a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j11);
                } else {
                    androidx.compose.ui.graphics.i0.l(j11);
                }
                androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j12 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar2)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j12);
                } else {
                    androidx.compose.ui.graphics.i0.l(j12);
                }
                long jF3 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j4, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j13 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar2)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j13);
                } else {
                    androidx.compose.ui.graphics.i0.l(j13);
                }
                j14 = jC;
                androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j7, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j15 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar2)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j15);
                } else {
                    androidx.compose.ui.graphics.i0.l(j15);
                }
                j16 = j7;
                long jF4 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC2, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                jC3 = androidx.compose.ui.graphics.a0.c(1.0f, j4, 14);
                jC4 = androidx.compose.ui.graphics.a0.c(1.0f, jC2, 14);
                androidx.compose.ui.graphics.a0.c(1.0f, jF3, 14);
                androidx.compose.ui.graphics.a0.c(1.0f, jF4, 14);
                i0Var.j0(-1176343362);
                if (!z) {
                    jC3 = jC4;
                }
                h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(jC3), i0Var);
                i0Var.s(false);
                i0Var.j0(-66424183);
                if (z) {
                    j17 = j14;
                } else {
                    j17 = j16;
                }
                h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j17), i0Var);
                i0Var.s(false);
                if (androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a, ((androidx.compose.material.c0) i0Var.k(z2Var)).g())) {
                    i0Var.j0(431303778);
                    i0Var.s(false);
                    jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                } else {
                    i0Var.j0(431303778);
                    i0Var.s(false);
                    jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                }
                String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_select);
                String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_unselect);
                if ((i13 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zG = z4 | i0Var.g(strA3) | i0Var.g(strA4);
                objU2 = i0Var.U();
                if (zG) {
                    w0Var2 = w0Var;
                    if (objU2 == w0Var2) {
                        z3 = z;
                    }
                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarA5 = androidx.compose.ui.semantics.r.a(nVar3, (Function1) objU2);
                    androidx.compose.ui.semantics.k kVar3 = new androidx.compose.ui.semantics.k(2);
                    boolean zI3 = i0Var.i(view);
                    if ((i13 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zI3;
                    objU3 = i0Var.U();
                    if (z6) {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    } else {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.ui.q qVarK3 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA5, z3, lVar2, kVar3, (Function1) objU3), 2.0f);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK3);
                    androidx.compose.ui.node.g.N0.getClass();
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.g gVar14 = androidx.compose.ui.b.f6882e;
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3660a;
                    androidx.compose.ui.q qVarL3 = n2.l(wVar3.a(nVar3, gVar14), f5, f4);
                    zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                    objU4 = i0Var.U();
                    if (zG2) {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar3.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar3.v0(f5);
                                float fV1 = dVar3.v0(f4);
                                float f8 = fV1 / 2.0f;
                                dVar3.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32), (((long) Float.floatToRawIntBits(fV0 - f8)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar3.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar3.v0(f5);
                                float fV1 = dVar3.v0(f4);
                                float f8 = fV1 / 2.0f;
                                dVar3.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32), (((long) Float.floatToRawIntBits(fV0 - f8)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    }
                    f2.c(qVarL3, (Function1) objU4, i0Var, 0);
                    androidx.compose.ui.q qVarA6 = wVar3.a(nVar3, androidx.compose.ui.b.f6881d);
                    zG3 = i0Var.g(y2VarC);
                    objU5 = i0Var.U();
                    if (zG3) {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    }
                    n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA6, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                    i0Var.s(true);
                    j10 = jC2;
                    j8 = j16;
                    j9 = j14;
                    gVar3 = gVar12;
                    gVar4 = gVar13;
                } else {
                    w0Var2 = w0Var;
                }
                z3 = z;
                objU2 = new x(0, strA3, strA4, z3);
                i0Var.t0(objU2);
                androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarA7 = androidx.compose.ui.semantics.r.a(nVar4, (Function1) objU2);
                androidx.compose.ui.semantics.k kVar4 = new androidx.compose.ui.semantics.k(2);
                boolean zI4 = i0Var.i(view);
                if ((i13 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zI4;
                objU3 = i0Var.U();
                if (z6) {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                } else {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarK4 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA7, z3, lVar2, kVar4, (Function1) objU3), 2.0f);
                z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarK4);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.g gVar15 = androidx.compose.ui.b.f6882e;
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarL4 = n2.l(wVar4.a(nVar4, gVar15), f5, f4);
                zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                objU4 = i0Var.U();
                if (zG2) {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar3.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar3.v0(f5);
                            float fV1 = dVar3.v0(f4);
                            float f8 = fV1 / 2.0f;
                            dVar3.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32), (((long) Float.floatToRawIntBits(fV0 - f8)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                } else {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar3.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar3.v0(f5);
                            float fV1 = dVar3.v0(f4);
                            float f8 = fV1 / 2.0f;
                            dVar3.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32), (((long) Float.floatToRawIntBits(fV0 - f8)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                }
                f2.c(qVarL4, (Function1) objU4, i0Var, 0);
                androidx.compose.ui.q qVarA8 = wVar4.a(nVar4, androidx.compose.ui.b.f6881d);
                zG3 = i0Var.g(y2VarC);
                objU5 = i0Var.U();
                if (zG3) {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                }
                n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA8, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                j10 = jC2;
                j8 = j16;
                j9 = j14;
                gVar3 = gVar12;
                gVar4 = gVar13;
            } else {
                i0Var = i0Var2;
                z3 = z;
                function1 = function0;
                i0Var.c0();
                j8 = j7;
                j9 = j6;
                j10 = j5;
                gVar3 = gVar;
                gVar4 = gVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final Function0 function4 = function1;
                final boolean z8 = z3;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        g.c(z8, function4, j9, j8, j4, j10, gVar3, gVar4, (androidx.compose.runtime.m) obj, iT, i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        j6 = j2;
        if ((i2 & 3072) == 0) {
            j7 = j3;
            if ((i3 & 8) == 0) {
                i16 = 1024;
            } else {
                i16 = 1024;
            }
            i4 |= i16;
        } else {
            j7 = j3;
        }
        if ((i2 & 24576) == 0) {
            if (i0Var2.f(j4)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i4 |= i15;
        }
        i5 = i3 & 32;
        if (i5 != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (i0Var2.f(j5)) {
                i6 = 131072;
            } else {
                i6 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i6;
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            if ((i2 & 1572864) == 0) {
                int i19 = i4;
                if (i0Var2.g(gVar)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i9 = i19 | i8;
            }
            i10 = i3 & 128;
            if (i10 != 0) {
                i9 |= 12582912;
            } else if ((i2 & 12582912) != 0) {
                if (i0Var2.g(gVar2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i9 |= i11;
            }
            i12 = i9;
            if ((i12 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var2.Z(i12 & 1, z2)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                    } else {
                        jC = j6;
                    }
                    if ((i3 & 8) != 0) {
                        i12 &= -7169;
                        j7 = jC;
                    }
                    if (i5 != 0) {
                        jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                    } else {
                        jC2 = j5;
                    }
                    if (i7 != 0) {
                        gVar5 = null;
                    } else {
                        gVar5 = gVar;
                    }
                    if (i10 == 0) {
                    }
                    i13 = i12;
                    gVar7 = gVar5;
                } else {
                    if (i17 != 0) {
                        jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                    } else {
                        jC = j6;
                    }
                    if ((i3 & 8) != 0) {
                        i12 &= -7169;
                        j7 = jC;
                    }
                    if (i5 != 0) {
                        jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                    } else {
                        jC2 = j5;
                    }
                    if (i7 != 0) {
                        gVar5 = null;
                    } else {
                        gVar5 = gVar;
                    }
                    if (i10 == 0) {
                    }
                    i13 = i12;
                    gVar7 = gVar5;
                }
                i0Var2.t();
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU;
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                if (gVar7 != null) {
                    f2 = gVar7.f8729a;
                } else {
                    f2 = 40.0f;
                }
                androidx.compose.ui.unit.g gVar16 = gVar7;
                if (gVar6 != null) {
                    f3 = gVar6.f8729a;
                } else {
                    f3 = 24.0f;
                }
                androidx.compose.ui.unit.g gVar17 = gVar6;
                androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                f4 = f3;
                iV0 = (int) dVar3.v0(3.0f);
                iV1 = (int) dVar3.v0((f2 - 18.0f) - 3.0f);
                if (z) {
                    i14 = iV1;
                } else {
                    i14 = iV0;
                }
                y2VarC = androidx.compose.animation.core.e.c(i14, null, null, i0Var2, 0, 14);
                i0Var = i0Var2;
                o0 o0Var3 = (o0) i0Var.k(e1.f5543a);
                float f8 = ((androidx.compose.ui.unit.g) i0Var.k(e1.b)).f8729a + 1.0f;
                androidx.compose.runtime.x xVar3 = androidx.compose.material.i0.f5646a;
                f5 = f2;
                j11 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar3)).f7017a;
                z2Var = androidx.compose.material.d0.f5512a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j11);
                } else {
                    androidx.compose.ui.graphics.i0.l(j11);
                }
                androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j12 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar3)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j12);
                } else {
                    androidx.compose.ui.graphics.i0.l(j12);
                }
                long jF5 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j4, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j13 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar3)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j13);
                } else {
                    androidx.compose.ui.graphics.i0.l(j13);
                }
                j14 = jC;
                androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j7, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                j15 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar3)).f7017a;
                if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                    androidx.compose.ui.graphics.i0.l(j15);
                } else {
                    androidx.compose.ui.graphics.i0.l(j15);
                }
                j16 = j7;
                long jF6 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC2, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
                jC3 = androidx.compose.ui.graphics.a0.c(1.0f, j4, 14);
                jC4 = androidx.compose.ui.graphics.a0.c(1.0f, jC2, 14);
                androidx.compose.ui.graphics.a0.c(1.0f, jF5, 14);
                androidx.compose.ui.graphics.a0.c(1.0f, jF6, 14);
                i0Var.j0(-1176343362);
                if (!z) {
                    jC3 = jC4;
                }
                h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(jC3), i0Var);
                i0Var.s(false);
                i0Var.j0(-66424183);
                if (z) {
                    j17 = j14;
                } else {
                    j17 = j16;
                }
                h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j17), i0Var);
                i0Var.s(false);
                if (androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a, ((androidx.compose.material.c0) i0Var.k(z2Var)).g())) {
                    i0Var.j0(431303778);
                    i0Var.s(false);
                    jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                } else {
                    i0Var.j0(431303778);
                    i0Var.s(false);
                    jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
                }
                String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_select);
                String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_unselect);
                if ((i13 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zG = z4 | i0Var.g(strA5) | i0Var.g(strA6);
                objU2 = i0Var.U();
                if (zG) {
                    w0Var2 = w0Var;
                    if (objU2 == w0Var2) {
                        z3 = z;
                    }
                    androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarA9 = androidx.compose.ui.semantics.r.a(nVar5, (Function1) objU2);
                    androidx.compose.ui.semantics.k kVar5 = new androidx.compose.ui.semantics.k(2);
                    boolean zI5 = i0Var.i(view);
                    if ((i13 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zI5;
                    objU3 = i0Var.U();
                    if (z6) {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    } else {
                        function1 = function0;
                        objU3 = new l0(16, view, function1);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.ui.q qVarK5 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA9, z3, lVar3, kVar5, (Function1) objU3), 2.0f);
                    z0 z0VarD5 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode5 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarK5);
                    androidx.compose.ui.node.g.N0.getClass();
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD5, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.g gVar18 = androidx.compose.ui.b.f6882e;
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3660a;
                    androidx.compose.ui.q qVarL5 = n2.l(wVar5.a(nVar5, gVar18), f5, f4);
                    zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                    objU4 = i0Var.U();
                    if (zG2) {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar4.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar4.v0(f5);
                                float fV1 = dVar4.v0(f4);
                                float f9 = fV1 / 2.0f;
                                dVar4.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(fV0 - f9)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                                dVar4.getClass();
                                long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                                float fV0 = dVar4.v0(f5);
                                float fV1 = dVar4.v0(f4);
                                float f9 = fV1 / 2.0f;
                                dVar4.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(fV0 - f9)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    }
                    f2.c(qVarL5, (Function1) objU4, i0Var, 0);
                    androidx.compose.ui.q qVarA10 = wVar5.a(nVar5, androidx.compose.ui.b.f6881d);
                    zG3 = i0Var.g(y2VarC);
                    objU5 = i0Var.U();
                    if (zG3) {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new defpackage.r(y2VarC, 7);
                        i0Var.t0(objU5);
                    }
                    n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA10, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                    i0Var.s(true);
                    j10 = jC2;
                    j8 = j16;
                    j9 = j14;
                    gVar3 = gVar16;
                    gVar4 = gVar17;
                } else {
                    w0Var2 = w0Var;
                }
                z3 = z;
                objU2 = new x(0, strA5, strA6, z3);
                i0Var.t0(objU2);
                androidx.compose.ui.n nVar6 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarA11 = androidx.compose.ui.semantics.r.a(nVar6, (Function1) objU2);
                androidx.compose.ui.semantics.k kVar6 = new androidx.compose.ui.semantics.k(2);
                boolean zI6 = i0Var.i(view);
                if ((i13 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zI6;
                objU3 = i0Var.U();
                if (z6) {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                } else {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarK6 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA11, z3, lVar3, kVar6, (Function1) objU3), 2.0f);
                z0 z0VarD6 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarK6);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD6, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM6, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD6, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.g gVar19 = androidx.compose.ui.b.f6882e;
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarL6 = n2.l(wVar6.a(nVar6, gVar19), f5, f4);
                zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                objU4 = i0Var.U();
                if (zG2) {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar4.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar4.v0(f5);
                            float fV1 = dVar4.v0(f4);
                            float f9 = fV1 / 2.0f;
                            dVar4.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(fV0 - f9)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                } else {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar4.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar4.v0(f5);
                            float fV1 = dVar4.v0(f4);
                            float f9 = fV1 / 2.0f;
                            dVar4.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(fV0 - f9)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                }
                f2.c(qVarL6, (Function1) objU4, i0Var, 0);
                androidx.compose.ui.q qVarA12 = wVar6.a(nVar6, androidx.compose.ui.b.f6881d);
                zG3 = i0Var.g(y2VarC);
                objU5 = i0Var.U();
                if (zG3) {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                }
                n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA12, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                j10 = jC2;
                j8 = j16;
                j9 = j14;
                gVar3 = gVar16;
                gVar4 = gVar17;
            } else {
                i0Var = i0Var2;
                z3 = z;
                function1 = function0;
                i0Var.c0();
                j8 = j7;
                j9 = j6;
                j10 = j5;
                gVar3 = gVar;
                gVar4 = gVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final Function0 function5 = function1;
                final boolean z9 = z3;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        g.c(z9, function5, j9, j8, j4, j10, gVar3, gVar4, (androidx.compose.runtime.m) obj, iT, i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 1572864;
        i9 = i4;
        i10 = i3 & 128;
        if (i10 != 0) {
            i9 |= 12582912;
        } else if ((i2 & 12582912) != 0) {
            if (i0Var2.g(gVar2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i9 |= i11;
        }
        i12 = i9;
        if ((i12 & 4793491) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var2.Z(i12 & 1, z2)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if (i17 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                } else {
                    jC = j6;
                }
                if ((i3 & 8) != 0) {
                    i12 &= -7169;
                    j7 = jC;
                }
                if (i5 != 0) {
                    jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                } else {
                    jC2 = j5;
                }
                if (i7 != 0) {
                    gVar5 = null;
                } else {
                    gVar5 = gVar;
                }
                if (i10 == 0) {
                }
                i13 = i12;
                gVar7 = gVar5;
            } else {
                if (i17 != 0) {
                    jC = androidx.compose.ui.graphics.i0.c(4294704123L);
                } else {
                    jC = j6;
                }
                if ((i3 & 8) != 0) {
                    i12 &= -7169;
                    j7 = jC;
                }
                if (i5 != 0) {
                    jC2 = androidx.compose.ui.graphics.i0.c(4292138974L);
                } else {
                    jC2 = j5;
                }
                if (i7 != 0) {
                    gVar5 = null;
                } else {
                    gVar5 = gVar;
                }
                if (i10 == 0) {
                }
                i13 = i12;
                gVar7 = gVar5;
            }
            i0Var2.t();
            objU = i0Var2.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar4 = (androidx.compose.foundation.interaction.l) objU;
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            if (gVar7 != null) {
                f2 = gVar7.f8729a;
            } else {
                f2 = 40.0f;
            }
            androidx.compose.ui.unit.g gVar110 = gVar7;
            if (gVar6 != null) {
                f3 = gVar6.f8729a;
            } else {
                f3 = 24.0f;
            }
            androidx.compose.ui.unit.g gVar111 = gVar6;
            androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            f4 = f3;
            iV0 = (int) dVar4.v0(3.0f);
            iV1 = (int) dVar4.v0((f2 - 18.0f) - 3.0f);
            if (z) {
                i14 = iV1;
            } else {
                i14 = iV0;
            }
            y2VarC = androidx.compose.animation.core.e.c(i14, null, null, i0Var2, 0, 14);
            i0Var = i0Var2;
            o0 o0Var4 = (o0) i0Var.k(e1.f5543a);
            float f9 = ((androidx.compose.ui.unit.g) i0Var.k(e1.b)).f8729a + 1.0f;
            androidx.compose.runtime.x xVar4 = androidx.compose.material.i0.f5646a;
            f5 = f2;
            j11 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar4)).f7017a;
            z2Var = androidx.compose.material.d0.f5512a;
            if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                androidx.compose.ui.graphics.i0.l(j11);
            } else {
                androidx.compose.ui.graphics.i0.l(j11);
            }
            androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
            j12 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar4)).f7017a;
            if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                androidx.compose.ui.graphics.i0.l(j12);
            } else {
                androidx.compose.ui.graphics.i0.l(j12);
            }
            long jF7 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j4, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
            j13 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar4)).f7017a;
            if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                androidx.compose.ui.graphics.i0.l(j13);
            } else {
                androidx.compose.ui.graphics.i0.l(j13);
            }
            j14 = jC;
            androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, j7, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
            j15 = ((androidx.compose.ui.graphics.a0) i0Var.k(xVar4)).f7017a;
            if (((androidx.compose.material.c0) i0Var.k(z2Var)).h()) {
                androidx.compose.ui.graphics.i0.l(j15);
            } else {
                androidx.compose.ui.graphics.i0.l(j15);
            }
            j16 = j7;
            long jF8 = androidx.compose.ui.graphics.i0.f(androidx.compose.ui.graphics.a0.c(0.38f, jC2, 14), ((androidx.compose.material.c0) i0Var.k(z2Var)).g());
            jC3 = androidx.compose.ui.graphics.a0.c(1.0f, j4, 14);
            jC4 = androidx.compose.ui.graphics.a0.c(1.0f, jC2, 14);
            androidx.compose.ui.graphics.a0.c(1.0f, jF7, 14);
            androidx.compose.ui.graphics.a0.c(1.0f, jF8, 14);
            i0Var.j0(-1176343362);
            if (!z) {
                jC3 = jC4;
            }
            h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(jC3), i0Var);
            i0Var.s(false);
            i0Var.j0(-66424183);
            if (z) {
                j17 = j14;
            } else {
                j17 = j16;
            }
            h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(j17), i0Var);
            i0Var.s(false);
            if (androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a, ((androidx.compose.material.c0) i0Var.k(z2Var)).g())) {
                i0Var.j0(431303778);
                i0Var.s(false);
                jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
            } else {
                i0Var.j0(431303778);
                i0Var.s(false);
                jA = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
            }
            String strA7 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_select);
            String strA8 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.switch_button_content_description_unselect);
            if ((i13 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zG = z4 | i0Var.g(strA7) | i0Var.g(strA8);
            objU2 = i0Var.U();
            if (zG) {
                w0Var2 = w0Var;
                if (objU2 == w0Var2) {
                    z3 = z;
                }
                androidx.compose.ui.n nVar7 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarA13 = androidx.compose.ui.semantics.r.a(nVar7, (Function1) objU2);
                androidx.compose.ui.semantics.k kVar7 = new androidx.compose.ui.semantics.k(2);
                boolean zI7 = i0Var.i(view);
                if ((i13 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zI7;
                objU3 = i0Var.U();
                if (z6) {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                } else {
                    function1 = function0;
                    objU3 = new l0(16, view, function1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarK7 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA13, z3, lVar4, kVar7, (Function1) objU3), 2.0f);
                z0 z0VarD7 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarK7);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD7, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM7, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.g gVar112 = androidx.compose.ui.b.f6882e;
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarL7 = n2.l(wVar7.a(nVar7, gVar112), f5, f4);
                zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
                objU4 = i0Var.U();
                if (zG2) {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar5.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar5.v0(f5);
                            float fV1 = dVar5.v0(f4);
                            float f10 = fV1 / 2.0f;
                            dVar5.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (((long) Float.floatToRawIntBits(fV0 - f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                } else {
                    objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                            dVar5.getClass();
                            long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                            float fV0 = dVar5.v0(f5);
                            float fV1 = dVar5.v0(f4);
                            float f10 = fV1 / 2.0f;
                            dVar5.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (((long) Float.floatToRawIntBits(fV0 - f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU4);
                }
                f2.c(qVarL7, (Function1) objU4, i0Var, 0);
                androidx.compose.ui.q qVarA14 = wVar7.a(nVar7, androidx.compose.ui.b.f6881d);
                zG3 = i0Var.g(y2VarC);
                objU5 = i0Var.U();
                if (zG3) {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new defpackage.r(y2VarC, 7);
                    i0Var.t0(objU5);
                }
                n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA14, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
                i0Var.s(true);
                j10 = jC2;
                j8 = j16;
                j9 = j14;
                gVar3 = gVar110;
                gVar4 = gVar111;
            } else {
                w0Var2 = w0Var;
            }
            z3 = z;
            objU2 = new x(0, strA7, strA8, z3);
            i0Var.t0(objU2);
            androidx.compose.ui.n nVar8 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA15 = androidx.compose.ui.semantics.r.a(nVar8, (Function1) objU2);
            androidx.compose.ui.semantics.k kVar8 = new androidx.compose.ui.semantics.k(2);
            boolean zI8 = i0Var.i(view);
            if ((i13 & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | zI8;
            objU3 = i0Var.U();
            if (z6) {
                function1 = function0;
                objU3 = new l0(16, view, function1);
                i0Var.t0(objU3);
            } else {
                function1 = function0;
                objU3 = new l0(16, view, function1);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarK8 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.selection.g.a(qVarA15, z3, lVar4, kVar8, (Function1) objU3), 2.0f);
            z0 z0VarD8 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode8 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarK8);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD8, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM8, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.g gVar113 = androidx.compose.ui.b.f6882e;
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarL8 = n2.l(wVar8.a(nVar8, gVar113), f5, f4);
            zG2 = i0Var.g(h1VarW) | i0Var.d(f5) | i0Var.d(f4);
            objU4 = i0Var.U();
            if (zG2) {
                objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar5.getClass();
                        long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                        float fV0 = dVar5.v0(f5);
                        float fV1 = dVar5.v0(f4);
                        float f10 = fV1 / 2.0f;
                        dVar5.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (((long) Float.floatToRawIntBits(fV0 - f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            } else {
                objU4 = new Function1() { // from class: in.swiggy.android.composer.common.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar5.getClass();
                        long j18 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
                        float fV0 = dVar5.v0(f5);
                        float fV1 = dVar5.v0(f4);
                        float f10 = fV1 / 2.0f;
                        dVar5.w(j18, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (((long) Float.floatToRawIntBits(fV0 - f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.E0() & 4294967295L)))) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            }
            f2.c(qVarL8, (Function1) objU4, i0Var, 0);
            androidx.compose.ui.q qVarA16 = wVar8.a(nVar8, androidx.compose.ui.b.f6881d);
            zG3 = i0Var.g(y2VarC);
            objU5 = i0Var.U();
            if (zG3) {
                objU5 = new defpackage.r(y2VarC, 7);
                i0Var.t0(objU5);
            } else {
                objU5 = new defpackage.r(y2VarC, 7);
                i0Var.t0(objU5);
            }
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.k(n1.f(qVarA16, (Function1) objU5), 18.0f), jA, androidx.compose.foundation.shape.g.f4514a));
            i0Var.s(true);
            j10 = jC2;
            j8 = j16;
            j9 = j14;
            gVar3 = gVar110;
            gVar4 = gVar111;
        } else {
            i0Var = i0Var2;
            z3 = z;
            function1 = function0;
            i0Var.c0();
            j8 = j7;
            j9 = j6;
            j10 = j5;
            gVar3 = gVar;
            gVar4 = gVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function0 function6 = function1;
            final boolean z10 = z3;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    g.c(z10, function6, j9, j8, j4, j10, gVar3, gVar4, (androidx.compose.runtime.m) obj, iT, i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(int i2, int i3, int i4, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-13071569);
        int i6 = (i0Var.e(i2) ? 32 : 16) | i3;
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 = i6 | 384;
        } else {
            i5 = i6 | (i0Var.g(qVar) ? 256 : 128);
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            if (i7 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            androidx.compose.ui.q qVarE = n2.e(n2.g(androidx.compose.foundation.p.d(qVar, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i2), androidx.compose.ui.graphics.i0.b), 1.0f), 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(i2, i3, i4, qVar);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1517205805);
        int i3 = 16;
        int i4 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            androidx.compose.animation.o.d(((Boolean) h1Var.getValue()).booleanValue(), null, null, null, null, androidx.compose.runtime.internal.g.d(-991731461, new androidx.compose.foundation.contextmenu.i(i3, qVar, str2), i0Var), i0Var, 196608, 30);
            androidx.compose.animation.o.d(!((Boolean) h1Var.getValue()).booleanValue(), null, null, null, null, androidx.compose.runtime.internal.g.d(-1680650588, new in.swiggy.android.accounts.components.ui.screen.i(3, qVar, str, h1Var), i0Var), i0Var, 196608, 30);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(qVar, str, str2, i2);
        }
    }

    public static final void f(String str, int i2, int i3, androidx.compose.ui.layout.p pVar, int i4, int i5, String str2, androidx.compose.ui.q qVar, String str3, androidx.compose.runtime.m mVar, int i6) {
        int i7;
        androidx.compose.ui.layout.p pVar2;
        String str4;
        i0 i0Var;
        Object glideImageKt$GlideImage$1$1;
        int i8;
        h1 h1Var;
        boolean z;
        String str5 = str;
        str5.getClass();
        pVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(125015232);
        if ((i6 & 6) == 0) {
            i7 = (i0Var2.g(str5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= i0Var2.e(i3) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            pVar2 = pVar;
            i7 |= i0Var2.g(pVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            pVar2 = pVar;
        }
        if ((i6 & 24576) == 0) {
            i7 |= i0Var2.e(i4) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= i0Var2.e(i5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i6) == 0) {
            str4 = str2;
            i7 |= i0Var2.g(str4) ? 1048576 : 524288;
        } else {
            str4 = str2;
        }
        if ((i6 & 12582912) == 0) {
            i7 |= i0Var2.g(qVar) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i7 |= i0Var2.g(str3) ? 67108864 : 33554432;
        }
        int i9 = i7 | 805306368;
        if (i0Var2.Z(i9 & 1, (i9 & 306783379) != 306783378)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var2.U();
            Unit unit = null;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                Drawable drawable = context.getDrawable(i4);
                objU = androidx.compose.runtime.t.p(drawable != null ? com.facebook.appevents.iap.t.S(drawable, 0, 0, 7) : null);
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            boolean zI = ((i9 & 14) == 4) | i0Var2.i(context) | ((458752 & i9) == 131072) | ((i9 & 57344) == 16384) | ((i9 & 7168) == 2048) | ((234881024 & i9) == 67108864) | ((i9 & 112) == 32) | ((i9 & 896) == 256) | ((1879048192 & i9) == 536870912);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                i8 = i9;
                h1Var = h1Var2;
                z = false;
                glideImageKt$GlideImage$1$1 = new GlideImageKt$GlideImage$1$1(str5, h1Var, context, i5, i4, pVar2, str3, i2, i3, null);
                i0Var2.t0(glideImageKt$GlideImage$1$1);
            } else {
                i8 = i9;
                h1Var = h1Var2;
                glideImageKt$GlideImage$1$1 = objU2;
                z = false;
            }
            androidx.compose.runtime.j.g(i0Var2, str5, (Function2) glideImageKt$GlideImage$1$1);
            Bitmap bitmap = (Bitmap) h1Var.getValue();
            if (bitmap == null) {
                i0Var2.j0(594258783);
                i0Var2.s(z);
                i0Var = i0Var2;
            } else {
                i0Var2.j0(594258784);
                i0Var = i0Var2;
                androidx.compose.foundation.p.b(new androidx.compose.ui.graphics.i(bitmap), str4, qVar, pVar, null, i0Var, ((i8 >> 15) & 1008) | ((i8 << 3) & 57344), 232);
                i0Var.s(z);
                unit = Unit.f87273a;
            }
            if (unit == null) {
                i0Var.j0(-119371372);
                int i10 = i8 >> 15;
                i0 i0Var3 = i0Var;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, (i8 >> 12) & 14), str2, qVar, null, pVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, (i10 & 896) | (i10 & 112) | 8 | ((i8 << 3) & 57344), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var3;
                i0Var.s(z);
            } else {
                i0Var.j0(-119377944);
                i0Var.s(z);
            }
        } else {
            str5 = str5;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.k(str5, i2, i3, pVar, i4, i5, str2, qVar, str3, i6);
        }
    }

    public static final void g(final String str, final int i2, final int i3, final androidx.compose.ui.layout.p pVar, final androidx.compose.runtime.internal.f fVar, final String str2, androidx.compose.ui.q qVar, String str3, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        int i7;
        androidx.compose.ui.layout.p pVar2;
        String str4;
        Function0 function2;
        final androidx.compose.ui.q qVar2;
        i0 i0Var;
        final Function0 function3;
        final Function0 function4;
        final String str5;
        int i8;
        h1 h1Var;
        String str6;
        boolean z;
        str.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-234558041);
        if ((i4 & 6) == 0) {
            i6 = (i0Var2.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 = i3;
            i6 |= i0Var2.e(i7) ? 256 : 128;
        } else {
            i7 = i3;
        }
        if ((i4 & 3072) == 0) {
            pVar2 = pVar;
            i6 |= i0Var2.g(pVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            pVar2 = pVar;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var2.i(fVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= i0Var2.g(str2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i6 |= i0Var2.g(qVar) ? 1048576 : 524288;
        }
        int i9 = i5 & 128;
        if (i9 != 0) {
            i6 |= 12582912;
            str4 = str3;
        } else {
            str4 = str3;
            if ((i4 & 12582912) == 0) {
                i6 |= i0Var2.g(str4) ? 8388608 : 4194304;
            }
        }
        int i10 = i5 & 256;
        if (i10 != 0) {
            i6 |= 100663296;
            function2 = function0;
        } else {
            function2 = function0;
            if ((i4 & 100663296) == 0) {
                i6 |= i0Var2.i(function2) ? 67108864 : 33554432;
            }
        }
        int i11 = i5 & 512;
        int i12 = i6;
        if (i11 != 0) {
            i12 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i12 |= i0Var2.i(function1) ? 536870912 : 268435456;
        }
        int i13 = i12;
        if (i0Var2.Z(i13 & 1, (i13 & 306783379) != 306783378)) {
            Unit unit = null;
            str5 = i9 != 0 ? null : str4;
            Function0 function5 = i10 != 0 ? null : function2;
            Function0 function6 = i11 != 0 ? null : function1;
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            boolean zI = ((i13 & 7168) == 2048) | ((i13 & 14) == 4) | i0Var2.i(context) | ((29360128 & i13) == 8388608) | ((i13 & 112) == 32) | ((i13 & 896) == 256) | ((1879048192 & i13) == 536870912) | ((234881024 & i13) == 67108864);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                i8 = i13;
                h1Var = h1Var2;
                GlideImageKt$GlideImage$4$1 glideImageKt$GlideImage$4$1 = new GlideImageKt$GlideImage$4$1(str, h1Var, context, pVar2, str5, i2, i7, function6, function5, null);
                str6 = str;
                i0Var2.t0(glideImageKt$GlideImage$4$1);
                objU2 = glideImageKt$GlideImage$4$1;
            } else {
                h1Var = h1Var2;
                i8 = i13;
                str6 = str;
            }
            androidx.compose.runtime.j.g(i0Var2, str6, (Function2) objU2);
            Bitmap bitmap = (Bitmap) h1Var.getValue();
            if (bitmap == null) {
                i0Var2.j0(195168280);
                z = false;
                i0Var2.s(false);
                qVar2 = qVar;
                i0Var = i0Var2;
            } else {
                i0Var2.j0(195168281);
                i0Var = i0Var2;
                androidx.compose.foundation.p.b(new androidx.compose.ui.graphics.i(bitmap), str2, qVar, pVar, null, i0Var, ((i8 >> 12) & 1008) | ((i8 << 3) & 57344), 232);
                qVar2 = qVar;
                z = false;
                i0Var.s(false);
                unit = Unit.f87273a;
            }
            if (unit == null) {
                i0Var.j0(-2071908029);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function7 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                fVar.invoke(i0Var, Integer.valueOf((i8 >> 12) & 14));
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(-2071914601);
                i0Var.s(z);
            }
            function4 = function5;
            function3 = function6;
        } else {
            qVar2 = qVar;
            i0Var = i0Var2;
            i0Var.c0();
            function3 = function1;
            function4 = function2;
            str5 = str4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.common.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g.g(str, i2, i3, pVar, fVar, str2, qVar2, str5, function4, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$11, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r6v15, types: [in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$9, kotlin.jvm.internal.Lambda] */
    public static final void h(int i2, y2 y2Var, y2 y2Var2, String str, String str2, Function0 function0, String str3, Function0 function1, String str4, y2 y2Var3, androidx.compose.runtime.m mVar, int i3) {
        boolean z;
        y2Var.getClass();
        y2Var2.getClass();
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        y2Var3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(791371782);
        int i4 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.g(y2Var) ? 32 : 16) | (i0Var.g(y2Var2) ? 256 : 128) | (i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str2) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(str3) ? 1048576 : 524288) | (i0Var.i(function1) ? 8388608 : 4194304) | (i0Var.g(str4) ? 67108864 : 33554432) | (i0Var.g(y2Var3) ? 536870912 : 268435456);
        if (i0Var.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.f3607c, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white100), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.compose.search.result.overlays.x(10);
                i0Var.t0(objU);
            }
            Function1 function4 = (Function1) objU;
            function4.getClass();
            androidx.constraintlayout.compose.t tVar = new androidx.constraintlayout.compose.t(function4);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
            final androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(462049926, new p(i2, y2Var, y2Var2, str, str2, y2Var3, str3, function0, str4, function1), i0Var);
            i0Var.k0(-270262526);
            androidx.compose.animation.core.c.i(0, 0, null, 7);
            i0Var.k0(-270260735);
            i0Var.k0(-3687241);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(0L);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            h1 h1Var = (h1) objU2;
            i0Var.k0(-3687241);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new androidx.constraintlayout.compose.w();
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            final androidx.constraintlayout.compose.w wVar = (androidx.constraintlayout.compose.w) objU3;
            h1Var.getClass();
            wVar.getClass();
            i0Var.k0(-441904281);
            Object value = h1Var.getValue();
            i0Var.k0(-3686095);
            boolean zG = i0Var.g(value) | i0Var.g(257) | i0Var.g(tVar);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new androidx.constraintlayout.compose.j(wVar, tVar);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            z0 z0Var = (z0) objU4;
            i0Var.s(false);
            float f2 = wVar.f8948i;
            if (Float.isNaN(f2)) {
                z = false;
                i0Var.k0(-270259531);
                androidx.compose.ui.layout.i0.a(androidx.compose.ui.semantics.r.b(qVarW, false, new Function1<androidx.compose.ui.semantics.b0, Unit>() { // from class: in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$10
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        b0Var.getClass();
                        androidx.constraintlayout.compose.y.a(b0Var, wVar);
                        return Unit.f87273a;
                    }
                }), androidx.compose.runtime.internal.g.b(i0Var, -819901739, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$11
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        if (((((Number) obj2).intValue() & 11) ^ 2) == 0) {
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.I()) {
                                i0Var2.c0();
                            } else {
                                wVar.c(mVar2, 8);
                                fVarD.invoke(mVar2, 6);
                            }
                        } else {
                            wVar.c(mVar2, 8);
                            fVarD.invoke(mVar2, 6);
                        }
                        return Unit.f87273a;
                    }
                }), z0Var, i0Var, 48);
                i0Var.s(false);
            } else {
                i0Var.k0(-270260121);
                androidx.compose.ui.q qVarI = androidx.transition.o.I(qVarW, wVar.f8948i);
                i0Var.k0(-1990474327);
                androidx.compose.foundation.layout.u uVarE = androidx.compose.foundation.layout.r.e(androidx.compose.ui.b.f6879a, false, i0Var, 0);
                i0Var.k0(1376089335);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                androidx.compose.runtime.internal.f fVarD2 = androidx.compose.ui.layout.i0.d(nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                z = false;
                i0Var.y = false;
                androidx.compose.runtime.j.r(i0Var, uVarE, function3);
                androidx.compose.runtime.j.r(i0Var, dVar, androidx.compose.ui.node.f.f7795e);
                androidx.compose.runtime.j.r(i0Var, layoutDirection, androidx.compose.ui.node.f.f7798h);
                i0Var.r();
                fVarD2.invoke(new l2(i0Var), i0Var, 0);
                i0Var.k0(2058660585);
                i0Var.k0(-1253629305);
                androidx.compose.ui.layout.i0.a(androidx.compose.ui.semantics.r.b(qVarI, false, new Function1<androidx.compose.ui.semantics.b0, Unit>() { // from class: in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$8
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        b0Var.getClass();
                        androidx.constraintlayout.compose.y.a(b0Var, wVar);
                        return Unit.f87273a;
                    }
                }), androidx.compose.runtime.internal.g.b(i0Var, -819901215, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: in.swiggy.android.composer.common.IllustrationDetailsKt$ItemIllustrationDetails$lambda$0$$inlined$ConstraintLayout$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        if (((((Number) obj2).intValue() & 11) ^ 2) == 0) {
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.I()) {
                                i0Var2.c0();
                            } else {
                                wVar.c(mVar2, 8);
                                fVarD.invoke(mVar2, 6);
                            }
                        } else {
                            wVar.c(mVar2, 8);
                            fVarD.invoke(mVar2, 6);
                        }
                        return Unit.f87273a;
                    }
                }), z0Var, i0Var, 48);
                wVar.d(f2, i0Var, 518);
                i0Var.s(false);
                i0Var.s(false);
                i0Var.s(true);
                i0Var.s(false);
                i0Var.s(false);
                i0Var.s(false);
            }
            a1.x(i0Var, z, z, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(i2, y2Var, y2Var2, str, str2, function0, str3, function1, str4, y2Var3, i3);
        }
    }

    public static final void i(androidx.compose.ui.q qVar, String str, String str2, int i2, Function0 function0, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.ui.q qVar2;
        str.getClass();
        str2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-615623992);
        int i4 = i3 | 6 | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 1048576 : 524288);
        if (i0Var.Z(i4 & 1, (599187 & i4) != 599186)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, fVarB), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var, 0, 62).getValue(), n2.o(nVar, 54.0f), false, null, i2, false, androidx.compose.ui.layout.o.f7682e, false, i0Var, 1572864, 1572864, 4128700);
            com.facebook.internal.x.g(str, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 3, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, ((i4 >> 3) & 14) | 28080, 0, 8128);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            boolean z = (i4 & 3670016) == 1048576;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(17, function0);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, "Okay", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1536), qVarO2, null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(qVar2, str, str2, i2, function0, i3);
        }
    }

    public static final void j(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-326439731);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.ui.q qVarW = n2.w(n2.e(androidx.compose.ui.n.b, 1.0f), null, 3);
            androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095219293247L), 1.0f);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarW, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(23.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA2 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095219293247L), 1.0f);
            androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK, c0VarA2.f2969a, c0VarA2.b, androidx.compose.foundation.shape.g.b(22.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA3 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095236070463L), 1.0f);
            androidx.compose.ui.q qVarK3 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK2, c0VarA3.f2969a, c0VarA3.b, androidx.compose.foundation.shape.g.b(21.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA4 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095252847679L), 1.0f);
            androidx.compose.ui.q qVarK4 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK3, c0VarA4.f2969a, c0VarA4.b, androidx.compose.foundation.shape.g.b(20.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA5 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095269624895L), 1.0f);
            androidx.compose.ui.q qVarK5 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK4, c0VarA5.f2969a, c0VarA5.b, androidx.compose.foundation.shape.g.b(19.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA6 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095286402111L), 1.0f);
            androidx.compose.ui.q qVarK6 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK5, c0VarA6.f2969a, c0VarA6.b, androidx.compose.foundation.shape.g.b(18.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA7 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095303179327L), 1.0f);
            androidx.compose.ui.q qVarK7 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK6, c0VarA7.f2969a, c0VarA7.b, androidx.compose.foundation.shape.g.b(17.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA8 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095319956543L), 1.0f);
            androidx.compose.ui.q qVarK8 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK7, c0VarA8.f2969a, c0VarA8.b, androidx.compose.foundation.shape.g.b(16.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA9 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095336733759L), 1.0f);
            androidx.compose.ui.q qVarK9 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK8, c0VarA9.f2969a, c0VarA9.b, androidx.compose.foundation.shape.g.b(15.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA10 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095353510975L), 1.0f);
            androidx.compose.ui.q qVarK10 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK9, c0VarA10.f2969a, c0VarA10.b, androidx.compose.foundation.shape.g.b(14.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA11 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095370288191L), 1.0f);
            androidx.compose.ui.q qVarK11 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK10, c0VarA11.f2969a, c0VarA11.b, androidx.compose.foundation.shape.g.b(13.0f)), 1.0f);
            androidx.compose.foundation.c0 c0VarA12 = com.facebook.appevents.j.a(androidx.compose.ui.graphics.i0.c(1095487728703L), 1.0f);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.g(qVarK11, c0VarA12.f2969a, c0VarA12.b, androidx.compose.foundation.shape.g.b(12.0f)), 1.0f), androidx.compose.ui.graphics.i0.c(1099511627775L), androidx.compose.foundation.shape.g.b(12.0f));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            fVar.invoke(androidx.compose.foundation.layout.w.f3660a, i0Var, 54);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s0(fVar, i2, 7);
        }
    }

    public static final b1 k(b1 b1Var, androidx.compose.runtime.m mVar) {
        long jB;
        b1Var.getClass();
        androidx.compose.ui.text.s0 s0Var = b1Var.f8379a;
        androidx.compose.ui.text.c0 c0Var = b1Var.b;
        if ((s0Var.b & 1095216660480L) == 0) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-1480710521);
            i0Var.s(false);
            jB = s0Var.b;
        } else {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-1480771994);
            long j2 = s0Var.b;
            float fS0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(j2);
            jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
            i0Var2.s(false);
        }
        long j3 = s0Var.f8639h;
        long jB2 = s0Var.f8639h;
        if ((j3 & 1095216660480L) == 0) {
            i0 i0Var3 = (i0) mVar;
            i0Var3.j0(-1480566526);
            i0Var3.s(false);
        } else {
            i0 i0Var4 = (i0) mVar;
            i0Var4.j0(-1480632959);
            float fS1 = ((androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(jB2);
            jB2 = com.google.android.gms.internal.ads.a.b(fS1, jB2, jB2 & 1095216660480L);
            i0Var4.s(false);
        }
        long j4 = c0Var.f8385c;
        long jB3 = c0Var.f8385c;
        if ((j4 & 1095216660480L) == 0) {
            i0 i0Var5 = (i0) mVar;
            i0Var5.j0(-1480426747);
            i0Var5.s(false);
        } else {
            i0 i0Var6 = (i0) mVar;
            i0Var6.j0(-1480490204);
            float fS2 = ((androidx.compose.ui.unit.d) i0Var6.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(jB3);
            jB3 = com.google.android.gms.internal.ads.a.b(fS2, jB3, 1095216660480L & jB3);
            i0Var6.s(false);
        }
        return b1.b(b1Var, 0L, jB, null, null, jB2, 0, jB3, null, null, 16646013);
    }

    public static final long l(androidx.compose.runtime.m mVar, int i2) {
        return com.google.android.gms.dynamite.f.F0(4294967296L, i2 / ((androidx.compose.ui.unit.d) ((i0) mVar).k(i1.f8066h)).s0());
    }
}
