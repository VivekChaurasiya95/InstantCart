package in.swiggy.android.rating.compose.screen;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:102:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x018b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:94:0x019c  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a2  */
    public static final void a(String str, int i2, in.swiggy.android.dls.imageloading.a aVar, q qVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        i0 i0Var;
        q qVar2;
        Object obj;
        boolean z;
        boolean z2;
        Object objU;
        w0 w0Var;
        h1 h1Var;
        boolean zF;
        Object objU2;
        h1 h1Var2;
        androidx.compose.ui.graphics.painter.c cVarA0;
        boolean z3;
        boolean z4;
        String str2 = str;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1522652477);
        if ((i3 & 6) == 0) {
            i4 = (i0Var2.g(str2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if (i0Var2.Z(i5 & 1, (i5 & 1171) != 1170)) {
            Object objU3 = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU3 == w0Var2) {
                objU3 = t.p(new androidx.compose.ui.unit.m(0L));
                i0Var2.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarG = n2.g(n2.e(nVar, 1.0f), 176.0f);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var2) {
                objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(6, h1Var3);
                i0Var2.t0(objU4);
            }
            q qVarH = f0.h(qVarG, (Function1) objU4);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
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
            if (str2.length() == 0) {
                i0Var2.j0(-169437281);
                Integer numValueOf = Integer.valueOf(i2);
                if (!(i2 != 0)) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    i0Var2.j0(-169437282);
                    i0Var2.s(false);
                    cVarA0 = null;
                } else {
                    i0Var2.j0(-169437281);
                    cVarA0 = com.google.android.play.core.appupdate.b.A0(numValueOf.intValue(), i0Var2, 0);
                    i0Var2.s(false);
                }
                i0Var2.s(false);
                z3 = false;
            } else {
                i0Var2.j0(-169387805);
                long j2 = ((androidx.compose.ui.unit.m) h1Var3.getValue()).f8737a;
                int i6 = ((i5 >> 3) & 112) | (i5 & 14);
                int i7 = (i6 & 14) ^ 6;
                boolean z5 = (i7 > 4 && i0Var2.g(str2)) || (i6 & 6) == 4;
                int i8 = (i6 & 112) ^ 48;
                if (i8 <= 32 || !i0Var2.g(aVar)) {
                    obj = null;
                    if ((i6 & 48) != 32) {
                        z = false;
                    }
                    z2 = z | z5;
                    objU = i0Var2.U();
                    if (z2) {
                        w0Var = w0Var2;
                    } else {
                        w0Var = w0Var2;
                        if (objU == w0Var) {
                        }
                        h1Var = (h1) objU;
                        androidx.compose.ui.unit.m mVar2 = new androidx.compose.ui.unit.m(j2);
                        zF = ((i7 <= 4 && i0Var2.g(str2)) || (i6 & 6) == 4) | i0Var2.f(j2) | ((i8 <= 32 && i0Var2.i(aVar)) || (i6 & 48) == 32) | i0Var2.g(h1Var);
                        objU2 = i0Var2.U();
                        if (!zF || objU2 == w0Var) {
                            h1Var2 = h1Var;
                            RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$1 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                            str2 = str2;
                            i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$1);
                            objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$1;
                        } else {
                            h1Var2 = h1Var;
                        }
                        androidx.compose.runtime.j.h(str2, aVar, mVar2, (Function2) objU2, i0Var2);
                        cVarA0 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
                        z3 = false;
                        i0Var2.s(false);
                    }
                    objU = t.p(obj);
                    i0Var2.t0(objU);
                    h1Var = (h1) objU;
                    androidx.compose.ui.unit.m mVar3 = new androidx.compose.ui.unit.m(j2);
                    zF = ((i7 <= 4 && i0Var2.g(str2)) || (i6 & 6) == 4) | i0Var2.f(j2) | ((i8 <= 32 && i0Var2.i(aVar)) || (i6 & 48) == 32) | i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zF) {
                        h1Var2 = h1Var;
                        RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$2 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                        str2 = str2;
                        i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$2);
                        objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$2;
                    } else {
                        h1Var2 = h1Var;
                        RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$3 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                        str2 = str2;
                        i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$3);
                        objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$3;
                    }
                    androidx.compose.runtime.j.h(str2, aVar, mVar3, (Function2) objU2, i0Var2);
                    cVarA0 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
                    z3 = false;
                    i0Var2.s(false);
                } else {
                    obj = null;
                }
                z = true;
                z2 = z | z5;
                objU = i0Var2.U();
                if (z2) {
                    w0Var = w0Var2;
                    if (objU == w0Var) {
                    }
                    h1Var = (h1) objU;
                    androidx.compose.ui.unit.m mVar4 = new androidx.compose.ui.unit.m(j2);
                    zF = ((i7 <= 4 && i0Var2.g(str2)) || (i6 & 6) == 4) | i0Var2.f(j2) | ((i8 <= 32 && i0Var2.i(aVar)) || (i6 & 48) == 32) | i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zF) {
                        h1Var2 = h1Var;
                        RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$4 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                        str2 = str2;
                        i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$4);
                        objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$4;
                    } else {
                        h1Var2 = h1Var;
                        RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$5 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                        str2 = str2;
                        i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$5);
                        objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$5;
                    }
                    androidx.compose.runtime.j.h(str2, aVar, mVar4, (Function2) objU2, i0Var2);
                    cVarA0 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
                    z3 = false;
                    i0Var2.s(false);
                } else {
                    w0Var = w0Var2;
                }
                objU = t.p(obj);
                i0Var2.t0(objU);
                h1Var = (h1) objU;
                androidx.compose.ui.unit.m mVar5 = new androidx.compose.ui.unit.m(j2);
                zF = ((i7 <= 4 && i0Var2.g(str2)) || (i6 & 6) == 4) | i0Var2.f(j2) | ((i8 <= 32 && i0Var2.i(aVar)) || (i6 & 48) == 32) | i0Var2.g(h1Var);
                objU2 = i0Var2.U();
                if (zF) {
                    h1Var2 = h1Var;
                    RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$6 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                    str2 = str2;
                    i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$6);
                    objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$6;
                } else {
                    h1Var2 = h1Var;
                    RatingErrorScreenKt$rememberRemoteIllustration$1$1 ratingErrorScreenKt$rememberRemoteIllustration$1$7 = new RatingErrorScreenKt$rememberRemoteIllustration$1$1(j2, aVar, str2, h1Var2, null);
                    str2 = str2;
                    i0Var2.t0(ratingErrorScreenKt$rememberRemoteIllustration$1$7);
                    objU2 = ratingErrorScreenKt$rememberRemoteIllustration$1$7;
                }
                androidx.compose.runtime.j.h(str2, aVar, mVar5, (Function2) objU2, i0Var2);
                cVarA0 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
                z3 = false;
                i0Var2.s(false);
            }
            if (cVarA0 == null) {
                i0Var2.j0(-169273695);
                i0Var2.s(z3);
                i0Var = i0Var2;
                qVar2 = nVar;
                z4 = true;
            } else {
                i0Var2.j0(-169273694);
                qVar2 = nVar;
                boolean z6 = z3;
                z4 = true;
                androidx.compose.foundation.p.a(cVarA0, null, n2.f3607c, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var2;
                i0Var.s(z6);
            }
            i0Var.s(z4);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(str2, i2, aVar, qVar2, i3, 14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    public static final void b(in.swiggy.android.viewmodelfactoryutils.d dVar, in.swiggy.android.dls.imageloading.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        i0 i0Var;
        String str;
        Function2 function2;
        androidx.compose.ui.n nVar;
        Function1 function1;
        Function0 function0;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        ?? r0;
        i0 i0Var2;
        int i3;
        androidx.compose.ui.n nVar2;
        boolean z;
        Function0 function6;
        i0 i0Var3;
        i0 i0Var4;
        i0 i0Var5;
        dVar.getClass();
        aVar.getClass();
        i0 i0Var6 = (i0) mVar;
        i0Var6.l0(1206584132);
        int i4 = i2 | (i0Var6.i(dVar) ? 4 : 2) | (i0Var6.g(aVar) ? 32 : 16) | 384;
        if (i0Var6.Z(i4 & 1, (i4 & 147) != 146)) {
            String str2 = (String) dVar.f68375f.b;
            String str3 = str2 == null ? "" : str2;
            String str4 = (String) dVar.f68376g.b;
            String str5 = str4 == null ? "" : str4;
            String str6 = (String) dVar.f68380k.b;
            String str7 = str6 == null ? "" : str6;
            Function0 function7 = dVar.f68381l;
            Function0 function8 = (function7 == null || StringsKt.T(str7)) ? null : function7;
            boolean z2 = dVar.f68377h.b;
            k0 k0Var = n2.f3607c;
            i0Var6.j0(468356887);
            w wVar = (w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var6.s(false);
            q qVarG = f2.g(androidx.compose.foundation.p.d(k0Var, wVar.Q1(), androidx.compose.ui.graphics.i0.b), f2.f(i0Var6), true);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var6.T);
            androidx.compose.runtime.internal.k kVarM = i0Var6.m();
            q qVarD = androidx.compose.ui.j.d(i0Var6, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function9);
            } else {
                i0Var6.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var6, z0VarD, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var6, kVarM, function11);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var6, numValueOf, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var6, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var6, qVarD, function14);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            String str8 = str3;
            q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 1, n2.e(nVar3, 0.8f));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var6, 48);
            int iHashCode2 = Long.hashCode(i0Var6.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var6, qVarM);
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function9);
            } else {
                i0Var6.w0();
            }
            androidx.compose.runtime.j.r(i0Var6, a0VarA, function10);
            androidx.compose.runtime.j.r(i0Var6, kVarM2, function11);
            androidx.activity.a.u(iHashCode2, i0Var6, function12, i0Var6, function13);
            androidx.compose.runtime.j.r(i0Var6, qVarD2, function14);
            String str9 = (String) dVar.f68374e.b;
            a(str9 == null ? "" : str9, dVar.f68373d.b, aVar, null, i0Var6, (i4 << 3) & 896);
            n1.a(i0Var6, n2.g(nVar3, 12.0f));
            if (str8.length() > 0) {
                i0Var6.j0(-1897638421);
                i0 i0Var7 = i0Var6;
                str = str8;
                function5 = function14;
                function2 = function12;
                nVar = nVar3;
                function1 = function13;
                function0 = function9;
                function3 = function10;
                function4 = function11;
                r0 = 0;
                x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar3, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var7, 3504, 0, 8144);
                i0Var2 = i0Var7;
            } else {
                str = str8;
                function2 = function12;
                nVar = nVar3;
                function1 = function13;
                function0 = function9;
                function3 = function10;
                function4 = function11;
                function5 = function14;
                r0 = 0;
                i0 i0Var8 = i0Var6;
                i0Var8.j0(-1903400422);
                i0Var2 = i0Var8;
            }
            i0Var2.s(r0);
            if (str5.length() > 0) {
                i0Var2.j0(-1897260035);
                x.g(str5, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str.length() == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 432, 0, 8144);
                i0Var2.s(r0);
                i3 = -1903400422;
            } else {
                i3 = -1903400422;
                i0Var2.j0(-1903400422);
                i0Var2.s(r0);
            }
            if (z2 == 0 && function8 == null) {
                i0Var2.j0(i3);
                i0Var2.s(r0);
                nVar2 = nVar;
                z = true;
                i0Var5 = i0Var2;
            } else {
                i0Var2.j0(-1896624845);
                androidx.compose.ui.n nVar4 = nVar;
                q qVarO = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar2 = nVar4;
                z = true;
                a0 a0VarA2 = z.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0((boolean) r0)), eVar, i0Var2, 54);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
                i0Var2.n0();
                if (i0Var2.S) {
                    function6 = function0;
                    i0Var2.l(function6);
                } else {
                    function6 = function0;
                    i0Var2.w0();
                }
                Function2 function15 = function3;
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, function15);
                Function2 function16 = function4;
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function16);
                Function2 function17 = function2;
                Function1 function18 = function1;
                androidx.activity.a.u(iHashCode3, i0Var2, function17, i0Var2, function18);
                Function2 function19 = function5;
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function19);
                if (z2) {
                    i0Var2.j0(1981464333);
                    i0 i0Var9 = i0Var2;
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(dVar.R3(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var9, 0, 7);
                    q qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 288.0f, 1, nVar2);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, r0);
                    int iHashCode4 = Long.hashCode(i0Var9.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var9.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var9, qVarU);
                    i0Var9.n0();
                    if (i0Var9.S) {
                        i0Var9.l(function6);
                    } else {
                        i0Var9.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var9, z0VarD2, function15);
                    androidx.compose.runtime.j.r(i0Var9, kVarM4, function16);
                    androidx.activity.a.u(iHashCode4, i0Var9, function17, i0Var9, function18);
                    androidx.compose.runtime.j.r(i0Var9, qVarD4, function19);
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.g((in.swiggy.android.dlsutils.state.a) y2VarCollectAsStateWithLifecycle.getValue(), i0Var9, r0);
                    i0Var9.s(true);
                    i0Var3 = i0Var9;
                } else {
                    i0 i0Var10 = i0Var2;
                    i0Var10.j0(1974443267);
                    i0Var3 = i0Var10;
                }
                i0Var3.s(r0);
                if (function8 != null) {
                    i0Var3.j0(1981872727);
                    i0 i0Var11 = i0Var3;
                    in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str7, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function8, 1792), null, null, null, null, null, i0Var11, 0, 62);
                    i0Var4 = i0Var11;
                } else {
                    i0 i0Var12 = i0Var3;
                    i0Var12.j0(1974443267);
                    i0Var4 = i0Var12;
                }
                i0Var4.s(r0);
                i0Var4.s(true);
                i0Var4.s(r0);
                i0Var5 = i0Var4;
            }
            i0Var5.s(z);
            i0Var5.s(z);
            qVar2 = nVar2;
            i0Var = i0Var5;
        } else {
            i0Var6.c0();
            qVar2 = qVar;
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(dVar, aVar, qVar2, i2, 3);
        }
    }
}
