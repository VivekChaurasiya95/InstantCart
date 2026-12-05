package in.swiggy.android.compose.instamart.error;

import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i {
    public static final void a(String str, int i2, in.swiggy.android.dls.imageloading.a aVar, q qVar, m mVar, int i3) {
        q qVar2;
        h1 h1Var;
        boolean z;
        n nVar;
        String str2 = str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1224054655);
        int i4 = i3 | (i0Var.g(str2) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.g(aVar) ? 256 : 128) | 3072;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            n nVar2 = n.b;
            q qVarO = k.o(n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 188.0f, 1, n2.e(nVar2, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = null;
            if (str2.length() == 0) {
                i0Var.j0(-294354457);
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 == 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    i0Var.j0(-294354458);
                } else {
                    i0Var.j0(-294354457);
                    cVarA0 = com.google.android.play.core.appupdate.b.A0(numValueOf.intValue(), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(-294274942);
                if (aVar == null) {
                    i0Var.j0(-294274943);
                } else {
                    i0Var.j0(-294274942);
                    long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape0);
                    boolean zF = i0Var.f(jN);
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (zF || objU == w0Var) {
                        objU = new a(jN);
                        i0Var.t0(objU);
                    }
                    a aVar2 = (a) objU;
                    int i5 = (i4 & 14) ^ 6;
                    boolean zG = ((i5 > 4 && i0Var.g(str2)) || (i4 & 6) == 4) | i0Var.g(aVar);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = t.p(aVar2);
                        i0Var.t0(objU2);
                    }
                    h1 h1Var2 = (h1) objU2;
                    boolean zG2 = ((i5 > 4 && i0Var.g(str2)) || (i4 & 6) == 4) | i0Var.g(aVar);
                    Object objU3 = i0Var.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new AtomicBoolean(true);
                        i0Var.t0(objU3);
                    }
                    AtomicBoolean atomicBoolean = (AtomicBoolean) objU3;
                    boolean zI = i0Var.i(atomicBoolean);
                    Object objU4 = i0Var.U();
                    if (zI || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.commonsui.ui.arch.c(atomicBoolean, 6);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.d(str2, aVar, (Function1) objU4, i0Var);
                    boolean zG3 = ((i5 > 4 && i0Var.g(str2)) || (i4 & 6) == 4) | i0Var.g(h1Var2) | i0Var.i(aVar2) | i0Var.i(aVar) | i0Var.i(atomicBoolean);
                    Object objU5 = i0Var.U();
                    if (zG3 || objU5 == w0Var) {
                        h1Var = h1Var2;
                        InstamartErrorScreenKt$rememberRemoteIllustration$2$1 instamartErrorScreenKt$rememberRemoteIllustration$2$1 = new InstamartErrorScreenKt$rememberRemoteIllustration$2$1(aVar2, aVar, str2, h1Var, atomicBoolean, null);
                        str2 = str2;
                        i0Var.t0(instamartErrorScreenKt$rememberRemoteIllustration$2$1);
                        objU5 = instamartErrorScreenKt$rememberRemoteIllustration$2$1;
                    } else {
                        h1Var = h1Var2;
                    }
                    androidx.compose.runtime.j.i(str2, aVar, (Function2) objU5, i0Var);
                    cVarA0 = (androidx.compose.ui.graphics.painter.c) h1Var.getValue();
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
            if (cVar == null) {
                i0Var.j0(-294077907);
                i0Var.s(false);
                nVar = nVar2;
                z = true;
            } else {
                i0Var.j0(-294077906);
                z = true;
                nVar = nVar2;
                p.a(cVar, null, n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 176.0f, 1, n2.e(nVar2, 1.0f)), null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            }
            i0Var.s(z);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(str2, i2, aVar, qVar2, i3, 24);
        }
    }

    public static final void b(j jVar, in.swiggy.android.dls.imageloading.a aVar, q qVar, int i2, int i3, Function1 function1, boolean z, m mVar, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        Function1 function2;
        int i10;
        int i11;
        boolean z2;
        int i12;
        Function1 function3;
        Function1 function4;
        jVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1501867251);
        int i13 = i4 | (i0Var.g(jVar) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16);
        int i14 = i5 & 8;
        if (i14 != 0) {
            i7 = i13 | 3072;
            i6 = i2;
        } else {
            i6 = i2;
            i7 = i13 | (i0Var.e(i6) ? Barcode.FORMAT_PDF417 : 1024);
        }
        int i15 = i5 & 16;
        if (i15 != 0) {
            i9 = i7 | 24576;
            i8 = i3;
        } else {
            i8 = i3;
            i9 = i7 | (i0Var.e(i8) ? 16384 : 8192);
        }
        int i16 = i5 & 32;
        if (i16 != 0) {
            i10 = i9 | 196608;
            function2 = function1;
        } else {
            function2 = function1;
            i10 = i9 | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        int i17 = i5 & 64;
        if (i17 != 0) {
            i11 = i10 | 1572864;
        } else {
            i11 = i10 | (i0Var.h(z) ? 1048576 : 524288);
        }
        if (i0Var.Z(i11 & 1, (599187 & i11) != 599186)) {
            if (i14 != 0) {
                i6 = 0;
            }
            int i18 = i15 != 0 ? 0 : i8;
            if (i16 != 0) {
                Object objU = i0Var.U();
                if (objU == l.f6605a) {
                    objU = new in.swiggy.android.commonsui.ui.arch.b(5);
                    i0Var.t0(objU);
                }
                function4 = (Function1) objU;
            } else {
                function4 = function2;
            }
            boolean z3 = i17 != 0 ? true : z;
            String str = jVar.f33171a;
            String str2 = jVar.b;
            String str3 = jVar.f33174e;
            String str4 = jVar.f33173d;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-865621192, new f(qVar, i6, dVar.n0(i6), z3, str4, jVar, aVar, str, str2, i18, dVar, str3, function4, 0), i0Var), i0Var, 54);
            z2 = z3;
            i12 = i18;
            function3 = function4;
        } else {
            i0Var.c0();
            z2 = z;
            i12 = i8;
            function3 = function2;
        }
        int i19 = i6;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(jVar, aVar, qVar, i19, i12, function3, z2, i4, i5);
        }
    }
}
