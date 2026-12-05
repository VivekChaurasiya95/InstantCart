package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.i1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.pager.f0;
import androidx.compose.foundation.pager.k0;
import androidx.compose.material.k1;
import androidx.compose.material.q3;
import androidx.compose.material.t2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.instamart.print.viewmodel.b0;
import in.swiggy.android.compose.instamart.print.viewmodel.d0;
import in.swiggy.android.compose.instamart.print.viewmodel.e0;
import in.swiggy.android.compose.instamart.print.viewmodel.z;
import in.swiggy.android.compose.screen.host.DocUploadStatusRouteItem;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q {
    public static final void a(z zVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1405156645);
        int i3 = (i0Var.g(zVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = z2.k(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            if (zVar.b) {
                i0Var.j0(1978170809);
                d(i0Var, 0);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(1978273760);
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 16.0f, 14.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function6, 1.0f, true);
                a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                x.g(zVar.f33728c, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                x.g(zVar.f33729d, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                i0Var.s(true);
                z = true;
                i0Var = i0Var;
                in.swiggy.android.instamart_widgets.di.b.i(new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, zVar.f33730e, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1536), n2.g(n2.s(nVar, 169.0f), 54.0f), null, null, null, null, i0Var, 48, 60);
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(zVar, function0, i2);
        }
    }

    public static final void b(b0 b0Var, in.swiggy.android.compose.instamart.print.viewmodel.k kVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2117569257);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(b0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(kVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_SECONDARY), in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56), androidx.compose.foundation.layout.k.n(n2.e(androidx.compose.ui.n.b, 1.0f), 12.0f, 20.0f, 12.0f, 16.0f), androidx.compose.runtime.internal.g.d(757176499, new c(b0Var, kVar), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(b0Var, kVar, i2, 15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v4, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v7, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r19v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r20v5, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    public static final void c(in.swiggy.android.compose.instamart.print.viewmodel.a aVar, in.swiggy.android.commons.utils.a aVar2, Function0 function0, Function0 function1, Function1 function2, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        ?? r13;
        ?? r5;
        Function2 function4;
        androidx.compose.foundation.layout.d dVar;
        Function0 function5;
        Function1 function6;
        in.swiggy.android.compose.instamart.print.viewmodel.f fVar;
        ?? r14;
        ?? r15;
        in.swiggy.android.compose.instamart.print.viewmodel.c cVar;
        boolean z;
        Object obj;
        ?? r16;
        Function1 function7 = function3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1711885529);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function7) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74883 & i3) != 74882)) {
            in.swiggy.android.compose.instamart.print.viewmodel.f fVar2 = aVar.f33656f;
            boolean z2 = fVar2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.c;
            float f2 = fVar2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.e ? 12.0f : 0.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function8);
            } else {
                i0Var.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function10);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function13);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function8);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function9);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function10);
            androidx.activity.a.u(iHashCode2, i0Var, function11, i0Var, function12);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function13, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function8);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function9);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function10);
            androidx.activity.a.u(iHashCode3, i0Var, function11, i0Var, function12);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function13);
            if (aVar.f33653c.length() > 0) {
                i0Var.j0(-989024216);
                function4 = function10;
                r5 = 0;
                fVar = fVar2;
                dVar = dVar2;
                function5 = function8;
                function6 = function12;
                x.g(aVar.f33653c, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                r14 = i0Var;
            } else {
                r5 = 0;
                function4 = function10;
                dVar = dVar2;
                function5 = function8;
                function6 = function12;
                fVar = fVar2;
                i0Var.j0(-1015247829);
                r14 = i0Var;
            }
            r14.s(r5);
            if (aVar.f33654d.length() > 0) {
                r14.j0(-988597656);
                ?? r20 = r14;
                x.g(aVar.f33654d, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2 ? 12.0f : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, r20, 1597872, 0, 8096);
                r15 = r20;
            } else {
                r14.j0(-1015247829);
                r15 = r14;
            }
            r15.s(r5);
            r15.s(true);
            in.swiggy.android.compose.instamart.print.viewmodel.f fVar3 = fVar;
            if (fVar3 instanceof in.swiggy.android.compose.instamart.print.viewmodel.d) {
                r15.j0(244784244);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, r5);
                int iHashCode4 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM4 = r15.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r15, qVarO3);
                r15.n0();
                if (r15.S) {
                    r15.l(function5);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD, function9);
                androidx.compose.runtime.j.r(r15, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, r15, function11, r15, function6);
                androidx.compose.runtime.j.r(r15, qVarD4, function13);
                cVar = null;
                in.swiggy.android.dls.compose.addbutton.n.b(new in.swiggy.android.dls.compose.addbutton.a(function0, function1, null, null, 0, ItemEmphasis.LOW, in.swiggy.android.apputils.c.h(BusinessLine.Instamart, AppType.Instamart, null, 28), false, 16), ((in.swiggy.android.compose.instamart.print.viewmodel.d) fVar3).f33672a, null, ItemButtonSize.XSMALL, null, false, r15, 199680, 20);
                r15.s(true);
                r15.s(r5);
                z = true;
                r16 = r15;
            } else {
                cVar = null;
                Function0 function14 = function5;
                Function2 function15 = function4;
                Function1 function16 = function6;
                if (fVar3 instanceof in.swiggy.android.compose.instamart.print.viewmodel.e) {
                    r15.j0(244815203);
                    androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, r15, r5);
                    int iHashCode5 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM5 = r15.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(r15, qVarO4);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function14);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, a0VarA3, function9);
                    androidx.compose.runtime.j.r(r15, kVarM5, function15);
                    androidx.activity.a.u(iHashCode5, r15, function11, r15, function16);
                    androidx.compose.runtime.j.r(r15, qVarD5, function13);
                    boolean z3 = ((in.swiggy.android.compose.instamart.print.viewmodel.e) fVar3).f33675a;
                    int i4 = (r15.i(fVar3) ? 1 : 0) | ((i3 & 57344) == 16384 ? 1 : r5);
                    Object objU = r15.U();
                    if (i4 != 0 || objU == androidx.compose.runtime.l.f6605a) {
                        f fVar4 = new f(2, function2, fVar3);
                        r15.t0(fVar4);
                        obj = fVar4;
                    } else {
                        obj = objU;
                    }
                    Function0 function17 = (Function0) obj;
                    r15.j0(468356887);
                    w wVar = (w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(r5);
                    ?? r19 = r15;
                    in.swiggy.android.composer.common.g.c(z3, function17, 0L, 0L, wVar.g(), 0L, null, null, r19, 0, 236);
                    ?? r17 = r19;
                    z = true;
                    r17.s(true);
                    r17.s(r5);
                    r16 = r17;
                } else {
                    z = true;
                    r15.j0(244826673);
                    r15.s(r5);
                    r16 = r15;
                }
            }
            r16.s(z);
            in.swiggy.android.compose.instamart.print.viewmodel.c cVar2 = fVar3 instanceof in.swiggy.android.compose.instamart.print.viewmodel.c ? (in.swiggy.android.compose.instamart.print.viewmodel.c) fVar3 : cVar;
            if (cVar2 == null) {
                r16.j0(-606795879);
                r16.s(r5);
                function7 = function3;
            } else {
                r16.j0(-606795878);
                function7 = function3;
                m(cVar2.f33667a, function7, r16, (i3 >> 12) & 112);
                r16.s(r5);
            }
            if (aVar.f33655e) {
                r16.j0(673167574);
                f(r16, 6);
            } else {
                r16.j0(-635413807);
            }
            r16.s(r5);
            r16.s(true);
            r13 = r16;
        } else {
            i0Var.c0();
            r13 = i0Var;
        }
        y1 y1VarW = r13.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(aVar, aVar2, function0, function1, function2, function7, i2);
        }
    }

    public static final void d(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(628054162);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 16.0f, 14.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, function5, 1.0f, true);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            n(0.6f, 12.0f, i0Var, 54);
            n(0.35f, 20.0f, i0Var, 54);
            i0Var.s(true);
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 169.0f), 54.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.r0(), androidx.compose.foundation.shape.g.b(8.0f)), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 17);
        }
    }

    public static final void e(final List list, final int i2, final Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i3) {
        y1 y1VarW;
        Function2 function3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2015970311);
        int i4 = i3 | (i0Var.i(list) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            if (list.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function3 = new Function2(list, i2, function1, function2, i3, i5) { // from class: in.swiggy.android.compose.instamart.print.composable.d

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f33556a;
                    public final /* synthetic */ List b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ int f33557c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ Function1 f33558d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function1 f33559e;

                    {
                        this.f33556a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f33556a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                q.e(this.b, this.f33557c, this.f33558d, this.f33559e, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                q.e(this.b, this.f33557c, this.f33558d, this.f33559e, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
                float f3 = 0.5f * f2;
                float f4 = ((androidx.compose.ui.unit.g) kotlin.comparisons.b.e(new androidx.compose.ui.unit.g(1.39f * f3), new androidx.compose.ui.unit.g(240.0f))).f8729a;
                int iD = kotlin.ranges.r.d(i2, 0, list.size() - 1);
                boolean zI = i0Var.i(list);
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zI || objU == w0Var) {
                    objU = new androidx.compose.foundation.pager.b(list, 3);
                    i0Var.t0(objU);
                }
                final androidx.compose.foundation.pager.c cVarB = k0.b(iD, (Function0) objU, i0Var, 0, 2);
                Integer numValueOf = Integer.valueOf(i2);
                Integer numValueOf2 = Integer.valueOf(list.size());
                boolean zI2 = ((i4 & 112) == 32) | i0Var.i(list) | i0Var.g(cVarB);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    objU2 = new InstamartPrintPreviewScreenKt$DocPreviewPager$2$1(i2, list, cVarB, null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.i(numValueOf, numValueOf2, (Function2) objU2, i0Var);
                boolean zG = i0Var.g(cVarB) | ((i4 & 896) == 256);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new InstamartPrintPreviewScreenKt$DocPreviewPager$3$1(function1, cVarB, null);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.g(i0Var, cVarB, (Function2) objU3);
                androidx.compose.foundation.pager.g.a(cVarB, androidx.compose.foundation.layout.k.o(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), f4 + 12.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), androidx.compose.foundation.layout.k.b((f2 - f3) / 2.0f, 2), null, 1, 8.0f, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(155338904, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.instamart.print.composable.e
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        int iIntValue = ((Integer) obj2).intValue();
                        ((Integer) obj4).getClass();
                        ((androidx.compose.foundation.pager.a0) obj).getClass();
                        in.swiggy.android.compose.instamart.print.viewmodel.g gVar = (in.swiggy.android.compose.instamart.print.viewmodel.g) list.get(iIntValue);
                        f0 f0Var = cVarB;
                        float fC = kotlin.ranges.r.c(Math.abs(f0Var.k() + (f0Var.f4370d.d() - iIntValue)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                        i0 i0Var2 = (i0) ((androidx.compose.runtime.m) obj3);
                        boolean zD = i0Var2.d(fC);
                        Object objU4 = i0Var2.U();
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zD || objU4 == w0Var2) {
                            objU4 = new com.swiggy.android.dw.renderer.compose.view.u(fC, 2);
                            i0Var2.t0(objU4);
                        }
                        androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(androidx.compose.ui.graphics.i0.h(k0Var, (Function1) objU4), ((1.0f - fC) * 0.5f) + 0.5f);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function4 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
                        Function2 function5 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
                        Integer numValueOf3 = Integer.valueOf(iHashCode);
                        Function2 function6 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf3, function6);
                        Function1 function7 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function7);
                        Function2 function8 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function8);
                        com.facebook.appevents.iap.t.m(gVar.f33682c, gVar.f33686g, gVar.f33685f, iIntValue == f0Var.f4370d.d() && gVar.f33683d > 1, k0Var, i0Var2, 24576);
                        String str = gVar.f33684e;
                        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), androidx.compose.ui.graphics.a0.c(0.6f, androidx.compose.ui.graphics.a0.b, 14), androidx.compose.foundation.shape.g.b(16.0f)), 8.0f, 4.0f), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                        androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(n1.g(wVar.a(nVar, androidx.compose.ui.b.f6880c), 4.0f, -4.0f), 6.0f, androidx.compose.foundation.shape.g.b(8.0f), true, 0L, 0L, 24);
                        i0Var2.j0(468356887);
                        w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarE, wVar2.Q1(), androidx.compose.foundation.shape.g.b(8.0f));
                        Function1 function9 = function2;
                        boolean zG2 = i0Var2.g(function9) | i0Var2.g(gVar);
                        Object objU5 = i0Var2.U();
                        if (zG2 || objU5 == w0Var2) {
                            objU5 = new f(0, function9, gVar);
                            i0Var2.t0(objU5);
                        }
                        androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(n2.o(androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU5, 15), 32.0f), 6.0f);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarK);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
                        androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
                        k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.print.r.ic_delete, i0Var2, 0), null, k0Var, androidx.compose.ui.graphics.a0.f7015k, i0Var2, 3512, 0);
                        i0Var2.s(true);
                        i0Var2.s(true);
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 221184, 16328);
            }
            y1VarW.f6839d = function3;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function3 = new Function2(list, i2, function1, function2, i3, i6) { // from class: in.swiggy.android.compose.instamart.print.composable.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f33556a;
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f33557c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f33558d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f33559e;

                {
                    this.f33556a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f33556a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            q.e(this.b, this.f33557c, this.f33558d, this.f33559e, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            q.e(this.b, this.f33557c, this.f33558d, this.f33559e, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void f(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1659840392);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(androidx.compose.ui.n.b, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
            i0Var.j0(468356887);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.12f, 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x030c  */
    /* JADX WARN: Code duplicated, block: B:103:0x032d  */
    /* JADX WARN: Code duplicated, block: B:105:0x033f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0343  */
    /* JADX WARN: Code duplicated, block: B:109:0x0356  */
    /* JADX WARN: Code duplicated, block: B:110:0x0363  */
    /* JADX WARN: Code duplicated, block: B:113:0x0377  */
    /* JADX WARN: Code duplicated, block: B:117:0x0399  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:128:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:131:0x0414  */
    /* JADX WARN: Code duplicated, block: B:134:0x042d  */
    /* JADX WARN: Code duplicated, block: B:137:0x044d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0476  */
    /* JADX WARN: Code duplicated, block: B:141:0x0485  */
    /* JADX WARN: Code duplicated, block: B:146:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:150:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:154:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:156:0x0504  */
    /* JADX WARN: Code duplicated, block: B:159:0x0522  */
    /* JADX WARN: Code duplicated, block: B:166:0x0575  */
    /* JADX WARN: Code duplicated, block: B:168:0x058b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0142  */
    /* JADX WARN: Code duplicated, block: B:52:0x0169  */
    /* JADX WARN: Code duplicated, block: B:59:0x018b  */
    /* JADX WARN: Code duplicated, block: B:65:0x019b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x024d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0251  */
    /* JADX WARN: Code duplicated, block: B:80:0x026a  */
    /* JADX WARN: Code duplicated, block: B:81:0x026d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0270  */
    /* JADX WARN: Code duplicated, block: B:84:0x0272  */
    /* JADX WARN: Code duplicated, block: B:90:0x028e  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:99:0x0308  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static final void g(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, in.swiggy.android.compose.instamart.print.viewmodel.y yVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.compose.instamart.print.viewmodel.y yVar2;
        i0 i0Var;
        Object obj;
        androidx.activity.compose.r rVarA;
        boolean zI;
        Object objU;
        boolean zI2;
        Object objU2;
        boolean z;
        boolean zI3;
        Object objU3;
        ?? r14;
        boolean zI4;
        Object objU4;
        Function0 function0;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Object obj2;
        e0 e0Var;
        b0 b0Var;
        boolean z2;
        boolean zI5;
        Object objU5;
        Function2 function5;
        Function2 function6;
        Function2 function7;
        ?? r7;
        Function0 function1;
        boolean zI6;
        Object objU6;
        Function0 function8;
        e0 e0Var2;
        Object obj3;
        String str;
        boolean zI7;
        Object objU7;
        in.swiggy.android.compose.instamart.print.composable.common.c cVar;
        String str2;
        boolean zI8;
        Object objU8;
        in.swiggy.android.compose.instamart.print.composable.common.c cVar2;
        in.swiggy.android.compose.instamart.print.viewmodel.a0 a0Var;
        boolean zI9;
        Object objU9;
        boolean zI10;
        Object objU10;
        Object obj4;
        i0 i0Var2;
        final List list;
        boolean zI11;
        Object objU11;
        i0 i0Var3;
        boolean zI12;
        Object objU12;
        boolean zI13;
        Object objU13;
        final in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = kVar;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(960981724);
        int i3 = i2 | (i0Var4.i(kVar2) ? 4 : 2) | (i0Var4.i(yVar) ? 32 : 16);
        if (i0Var4.Z(i3 & 1, (i3 & 19) != 18)) {
            v1 v1Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var4.k(v1Var);
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(kVar2.x, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(kVar2.z, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(kVar2.B, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(kVar2.D, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(yVar.s, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
            Object objU14 = i0Var4.U();
            Object obj5 = androidx.compose.runtime.l.f6605a;
            if (objU14 == obj5) {
                objU14 = new q3();
                i0Var4.t0(objU14);
            }
            q3 q3Var = (q3) objU14;
            l2 l2VarF = f2.f(i0Var4);
            Object objU15 = i0Var4.U();
            if (objU15 == obj5) {
                objU15 = androidx.compose.runtime.t.p("idle");
                i0Var4.t0(objU15);
            }
            h1 h1Var = (h1) objU15;
            boolean zG = i0Var4.g(l2VarF);
            Object objU16 = i0Var4.U();
            if (zG || objU16 == obj5) {
                objU16 = new InstamartPrintPreviewScreenKt$rememberScrollDirection$1$1(l2VarF, h1Var, null);
                i0Var4.t0(objU16);
            }
            androidx.compose.runtime.j.g(i0Var4, l2VarF, (Function2) objU16);
            String str3 = (String) h1Var.getValue();
            boolean zG2 = i0Var4.g((e0) y2VarCollectAsStateWithLifecycle.getValue()) | i0Var4.g(l2VarF);
            Object objU17 = i0Var4.U();
            if (zG2 || objU17 == obj5) {
                objU17 = androidx.compose.runtime.t.h(new f(3, l2VarF, y2VarCollectAsStateWithLifecycle));
                i0Var4.t0(objU17);
            }
            in.swiggy.android.perfmetrics.i.a(kVar2.C0, kVar2.e1, (String) ((y2) objU17).getValue(), str3, null, i0Var4, 0, 16);
            i0 i0Var5 = i0Var4;
            boolean z3 = ((((in.swiggy.android.compose.instamart.print.viewmodel.v) y2VarCollectAsStateWithLifecycle5.getValue()) instanceof in.swiggy.android.compose.instamart.print.viewmodel.o) || (((in.swiggy.android.compose.instamart.print.viewmodel.v) y2VarCollectAsStateWithLifecycle5.getValue()) instanceof in.swiggy.android.compose.instamart.print.viewmodel.m)) ? false : true;
            androidx.activity.result.contract.k kVar3 = new androidx.activity.result.contract.k(2);
            boolean zI14 = i0Var5.i(context) | i0Var5.i(yVar);
            Object objU18 = i0Var5.U();
            if (zI14) {
                obj = obj5;
            } else {
                obj = obj5;
                if (objU18 == obj) {
                }
                rVarA = com.google.common.util.concurrent.c.A(kVar3, (Function1) objU18, i0Var5, 0);
                zI = i0Var5.i(kVar2);
                objU = i0Var5.U();
                if (zI || objU == obj) {
                    objU = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1(kVar2, q3Var, null);
                    i0Var5.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var5, kVar2, (Function2) objU);
                zI2 = i0Var5.i(kVar2) | i0Var5.i(rVarA) | i0Var5.i(yVar);
                objU2 = i0Var5.U();
                if (zI2 || objU2 == obj) {
                    objU2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1(kVar2, rVarA, yVar, null);
                    i0Var5.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var5, kVar2, (Function2) objU2);
                if (((in.swiggy.android.compose.instamart.print.viewmodel.a0) y2VarCollectAsStateWithLifecycle3.getValue()) == null || ((List) y2VarCollectAsStateWithLifecycle4.getValue()) != null || z3) {
                    z = false;
                } else {
                    z = true;
                }
                zI3 = i0Var5.i(kVar2);
                objU3 = i0Var5.U();
                if (!zI3 || objU3 == obj) {
                    r14 = 0;
                    objU3 = new l(kVar2, 0);
                    i0Var5.t0(objU3);
                } else {
                    r14 = 0;
                }
                coil3.svg.internal.a.a(z, (Function0) objU3, i0Var5, r14, r14);
                zI4 = i0Var5.i(yVar);
                objU4 = i0Var5.U();
                if (zI4 || objU4 == obj) {
                    objU4 = new m(yVar, r14);
                    i0Var5.t0(objU4);
                }
                coil3.svg.internal.a.a(z3, (Function0) objU4, i0Var5, r14, r14);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, r14);
                int iHashCode = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM = i0Var5.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var5, z0VarD, function2);
                Function2 function9 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var5, kVarM, function9);
                Integer numValueOf = Integer.valueOf(iHashCode);
                function3 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var5, numValueOf, function3);
                Function1 function10 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var5, function10);
                function4 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var5, qVarD, function4);
                i0Var5.j0(468356887);
                w wVar = (w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var5.s(false);
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(k0Var, wVar.l1(), androidx.compose.ui.graphics.i0.b);
                a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
                obj2 = obj;
                int iHashCode2 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var5, qVarD2);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var5, kVarM2, function9);
                androidx.activity.a.u(iHashCode2, i0Var5, function3, i0Var5, function10);
                androidx.compose.runtime.j.r(i0Var5, qVarD3, function4);
                e0Var = (e0) y2VarCollectAsStateWithLifecycle.getValue();
                if (e0Var instanceof b0) {
                    b0Var = (b0) e0Var;
                } else {
                    b0Var = null;
                }
                if (b0Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zI5 = i0Var5.i(kVar2);
                objU5 = i0Var5.U();
                if (!zI5 || objU5 == obj2) {
                    function5 = function4;
                    function6 = function2;
                    function7 = function3;
                    r7 = 0;
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onCloseClicked", "onCloseClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1);
                    objU5 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1;
                } else {
                    function7 = function3;
                    function6 = function2;
                    function5 = function4;
                    r7 = 0;
                }
                function1 = (Function0) ((kotlin.reflect.f) objU5);
                zI6 = i0Var5.i(kVar2);
                objU6 = i0Var5.U();
                if (!zI6 || objU6 == obj2) {
                    function8 = function1;
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddDocumentsClicked", "onAddDocumentsClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1);
                    objU6 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1;
                } else {
                    function8 = function1;
                }
                k(z2, function8, (Function0) ((kotlin.reflect.f) objU6), i0Var5, r7);
                r1 r1Var = new r1(1.0f, true);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, r7);
                int iHashCode3 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var5, r1Var);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, z0VarD2, function6);
                androidx.compose.runtime.j.r(i0Var5, kVarM3, function9);
                androidx.activity.a.u(iHashCode3, i0Var5, function7, i0Var5, function10);
                androidx.compose.runtime.j.r(i0Var5, qVarD4, function5);
                e0Var2 = (e0) y2VarCollectAsStateWithLifecycle.getValue();
                if (Intrinsics.e(e0Var2, d0.f33674a)) {
                    i0Var5.j0(-1661324371);
                    i(i0Var5, r7);
                    i0Var5.s(r7);
                    kVar2 = kVar2;
                    obj3 = obj2;
                } else if (e0Var2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.c0) {
                    i0Var5.j0(-1661321541);
                    in.swiggy.android.compose.instamart.print.viewmodel.c0 c0Var = (in.swiggy.android.compose.instamart.print.viewmodel.c0) e0Var2;
                    String str4 = c0Var.f33668a;
                    String str5 = c0Var.b;
                    in.swiggy.android.compose.instamart.print.composable.common.f fVar = c0Var.f33669c;
                    str = c0Var.f33670d;
                    if (str == null) {
                        i0Var5.j0(38903499);
                        i0Var5.s(r7);
                        obj3 = r11;
                        cVar = null;
                    } else {
                        i0Var5.j0(38903500);
                        zI7 = i0Var5.i(kVar2);
                        objU7 = i0Var5.U();
                        obj3 = r11;
                        if (zI7 || objU7 == obj3) {
                            Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorSuperCtaClicked", "onErrorSuperCtaClicked()V", 0);
                            i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1);
                            objU7 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1;
                        }
                        in.swiggy.android.compose.instamart.print.composable.common.c cVar3 = new in.swiggy.android.compose.instamart.print.composable.common.c(str, (Function0) ((kotlin.reflect.f) objU7));
                        i0Var5.s(r7);
                        cVar = cVar3;
                    }
                    str2 = c0Var.f33671e;
                    if (str2 == null) {
                        i0Var5.j0(39086058);
                        i0Var5.s(r7);
                        kVar2 = kVar2;
                        cVar2 = null;
                    } else {
                        i0Var5.j0(39086059);
                        zI8 = i0Var5.i(kVar2);
                        objU8 = i0Var5.U();
                        if (zI8 || objU8 == obj3) {
                            Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorCommonCtaClicked", "onErrorCommonCtaClicked()V", 0);
                            i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1);
                            objU8 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1;
                        }
                        cVar2 = new in.swiggy.android.compose.instamart.print.composable.common.c(str2, (Function0) ((kotlin.reflect.f) objU8));
                        i0Var5.s(r7);
                    }
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.d(new in.swiggy.android.compose.instamart.print.composable.common.h(str4, str5, fVar, cVar, cVar2), null, i0Var5, r7);
                    i0Var5.s(r7);
                } else {
                    kVar2 = kVar2;
                    obj3 = r11;
                    if (e0Var2 instanceof b0) {
                        throw defpackage.w.y(-1661326168, i0Var5, r7);
                    }
                    i0Var5.j0(-1661299960);
                    j((b0) e0Var2, kVar2, l2VarF, i0Var5, (i3 << 3) & 112);
                    i0Var5.s(r7);
                }
                i0Var5.s(true);
                if (((z) y2VarCollectAsStateWithLifecycle2.getValue()).f33727a) {
                    i0Var5.j0(1093826327);
                    z zVar = (z) y2VarCollectAsStateWithLifecycle2.getValue();
                    zI13 = i0Var5.i(kVar2);
                    objU13 = i0Var5.U();
                    if (zI13 || objU13 == obj3) {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1(0, kVar, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddToCartClicked", "onAddToCartClicked()V", 0);
                        kVar2 = kVar;
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1);
                        objU13 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1;
                    }
                    a(zVar, (Function0) ((kotlin.reflect.f) objU13), i0Var5, r7);
                } else {
                    i0Var5.j0(1081581482);
                }
                i0Var5.s(r7);
                i0Var5.s(true);
                androidx.compose.material.f0.l(q3Var, z2.k(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h)), null, i0Var5, 6, 4);
                a0Var = (in.swiggy.android.compose.instamart.print.viewmodel.a0) y2VarCollectAsStateWithLifecycle3.getValue();
                if (a0Var == null) {
                    i0Var5.j0(1009060051);
                    i0Var5.s(r7);
                    kVar2 = kVar2;
                    obj4 = obj3;
                    i0Var2 = i0Var5;
                } else {
                    i0Var5.j0(1009060052);
                    String str6 = a0Var.b;
                    String str7 = a0Var.f33658c;
                    String str8 = a0Var.f33659d;
                    String str9 = a0Var.f33660e;
                    zI9 = i0Var5.i(kVar2);
                    objU9 = i0Var5.U();
                    if (!zI9 || objU9 == obj3) {
                        kVar2 = kVar;
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogPositiveClicked", "onDialogPositiveClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1);
                        objU9 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1;
                    } else {
                        kVar2 = kVar2;
                    }
                    kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU9;
                    zI10 = i0Var5.i(kVar2);
                    objU10 = i0Var5.U();
                    if (zI10 || objU10 == obj3) {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogNegativeClicked", "onDialogNegativeClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1);
                        objU10 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1;
                    }
                    obj4 = obj3;
                    com.google.android.play.core.splitinstall.o.l(0, 0, i0Var5, str6, str7, str8, str9, (Function0) fVar2, (Function0) ((kotlin.reflect.f) objU10));
                    i0 i0Var6 = i0Var5;
                    i0Var6.s(r7);
                    i0Var2 = i0Var6;
                }
                list = (List) y2VarCollectAsStateWithLifecycle4.getValue();
                if (list == null) {
                    i0Var2.j0(1009492160);
                    i0Var3 = i0Var2;
                } else {
                    i0Var2.j0(1009492161);
                    boolean zE = com.facebook.appevents.c.E((Context) i0Var2.k(v1Var));
                    zI11 = i0Var2.i(kVar2);
                    objU11 = i0Var2.U();
                    if (zI11 || objU11 == obj4) {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryDismissed", "onUploadSummaryDismissed()V", 0);
                        i0Var2.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1);
                        objU11 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1;
                    }
                    i0 i0Var7 = i0Var2;
                    obj4 = obj4;
                    in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function0) ((kotlin.reflect.f) objU11), false, zE, androidx.compose.runtime.internal.g.d(-951658332, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.instamart.print.composable.n
                        @Override // kotlin.jvm.functions.d
                        public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                            ((Boolean) obj7).getClass();
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj8;
                            int iIntValue = ((Integer) obj9).intValue();
                            ((androidx.compose.foundation.layout.v) obj6).getClass();
                            i0 i0Var8 = (i0) mVar2;
                            if (i0Var8.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                                List<DocUploadStatusRouteItem> list2 = list;
                                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                for (DocUploadStatusRouteItem docUploadStatusRouteItem : list2) {
                                    arrayList.add(new v(docUploadStatusRouteItem.f33915a, docUploadStatusRouteItem.b, docUploadStatusRouteItem.f33916c));
                                }
                                in.swiggy.android.compose.instamart.print.viewmodel.k kVar4 = kVar2;
                                boolean zI15 = i0Var8.i(kVar4);
                                Object objU19 = i0Var8.U();
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (zI15 || objU19 == w0Var) {
                                    InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1 instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1(0, kVar4, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryContinueClicked", "onUploadSummaryContinueClicked()V", 0);
                                    i0Var8.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1);
                                    objU19 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1;
                                }
                                Function0 function11 = (Function0) ((kotlin.reflect.f) objU19);
                                boolean zI16 = i0Var8.i(kVar4);
                                Object objU20 = i0Var8.U();
                                if (zI16 || objU20 == w0Var) {
                                    InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1 instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1(0, kVar4, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryReuploadClicked", "onUploadSummaryReuploadClicked()V", 0);
                                    i0Var8.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1);
                                    objU20 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1;
                                }
                                in.swiggy.android.widget.rxcards.viewmodels.rig.h.i(arrayList, function11, (Function0) ((kotlin.reflect.f) objU20), androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15.0f, 7), i0Var8, 3072, 0);
                            } else {
                                i0Var8.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var7, 100663296, 95);
                    i0Var3 = i0Var7;
                }
                i0Var3.s(r7);
                yVar2 = yVar;
                zI12 = i0Var3.i(r28) | i0Var3.i(yVar2);
                objU12 = i0Var3.U();
                if (zI12 || objU12 == obj4) {
                    objU12 = new o(rVarA, yVar2, r7);
                    i0Var3.t0(objU12);
                }
                in.swiggy.android.compose.instamart.print.composable.common.l.b(yVar2, (Function0) objU12, i0Var3, (i3 >> 3) & 14);
                i0Var3.s(true);
                i0Var = i0Var3;
            }
            objU18 = new i(yVar, context, 2);
            i0Var5.t0(objU18);
            rVarA = com.google.common.util.concurrent.c.A(kVar3, (Function1) objU18, i0Var5, 0);
            zI = i0Var5.i(kVar2);
            objU = i0Var5.U();
            if (zI) {
                objU = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1(kVar2, q3Var, null);
                i0Var5.t0(objU);
            } else {
                objU = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1(kVar2, q3Var, null);
                i0Var5.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var5, kVar2, (Function2) objU);
            zI2 = i0Var5.i(kVar2) | i0Var5.i(rVarA) | i0Var5.i(yVar);
            objU2 = i0Var5.U();
            if (zI2) {
                objU2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1(kVar2, rVarA, yVar, null);
                i0Var5.t0(objU2);
            } else {
                objU2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1(kVar2, rVarA, yVar, null);
                i0Var5.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var5, kVar2, (Function2) objU2);
            if (((in.swiggy.android.compose.instamart.print.viewmodel.a0) y2VarCollectAsStateWithLifecycle3.getValue()) == null) {
                z = false;
            } else {
                z = false;
            }
            zI3 = i0Var5.i(kVar2);
            objU3 = i0Var5.U();
            if (zI3) {
                r14 = 0;
                objU3 = new l(kVar2, 0);
                i0Var5.t0(objU3);
            } else {
                r14 = 0;
                objU3 = new l(kVar2, 0);
                i0Var5.t0(objU3);
            }
            coil3.svg.internal.a.a(z, (Function0) objU3, i0Var5, r14, r14);
            zI4 = i0Var5.i(yVar);
            objU4 = i0Var5.U();
            if (zI4) {
                objU4 = new m(yVar, r14);
                i0Var5.t0(objU4);
            } else {
                objU4 = new m(yVar, r14);
                i0Var5.t0(objU4);
            }
            coil3.svg.internal.a.a(z3, (Function0) objU4, i0Var5, r14, r14);
            androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, r14);
            int iHashCode4 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var5, k0Var2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, z0VarD3, function2);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM4, function11);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            function3 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf2, function3);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function12);
            function4 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD5, function4);
            i0Var5.j0(468356887);
            w wVar2 = (w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var5.s(false);
            androidx.compose.ui.q qVarD6 = androidx.compose.foundation.p.d(k0Var2, wVar2.l1(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
            obj2 = obj;
            int iHashCode5 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var5.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var5, qVarD6);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM5, function11);
            androidx.activity.a.u(iHashCode5, i0Var5, function3, i0Var5, function12);
            androidx.compose.runtime.j.r(i0Var5, qVarD7, function4);
            e0Var = (e0) y2VarCollectAsStateWithLifecycle.getValue();
            if (e0Var instanceof b0) {
                b0Var = (b0) e0Var;
            } else {
                b0Var = null;
            }
            if (b0Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            zI5 = i0Var5.i(kVar2);
            objU5 = i0Var5.U();
            if (zI5) {
                function5 = function4;
                function6 = function2;
                function7 = function3;
                r7 = 0;
                Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onCloseClicked", "onCloseClicked()V", 0);
                i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$2);
                objU5 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$2;
            } else {
                function5 = function4;
                function6 = function2;
                function7 = function3;
                r7 = 0;
                Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onCloseClicked", "onCloseClicked()V", 0);
                i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$3);
                objU5 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$1$3;
            }
            function1 = (Function0) ((kotlin.reflect.f) objU5);
            zI6 = i0Var5.i(kVar2);
            objU6 = i0Var5.U();
            if (zI6) {
                function8 = function1;
                Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddDocumentsClicked", "onAddDocumentsClicked()V", 0);
                i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$2);
                objU6 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$2;
            } else {
                function8 = function1;
                Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddDocumentsClicked", "onAddDocumentsClicked()V", 0);
                i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$3);
                objU6 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$2$3;
            }
            k(z2, function8, (Function0) ((kotlin.reflect.f) objU6), i0Var5, r7);
            r1 r1Var2 = new r1(1.0f, true);
            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar2, r7);
            int iHashCode6 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var5.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var5, r1Var2);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, z0VarD4, function6);
            androidx.compose.runtime.j.r(i0Var5, kVarM6, function11);
            androidx.activity.a.u(iHashCode6, i0Var5, function7, i0Var5, function12);
            androidx.compose.runtime.j.r(i0Var5, qVarD8, function5);
            e0Var2 = (e0) y2VarCollectAsStateWithLifecycle.getValue();
            if (Intrinsics.e(e0Var2, d0.f33674a)) {
                i0Var5.j0(-1661324371);
                i(i0Var5, r7);
                i0Var5.s(r7);
                kVar2 = kVar2;
                obj3 = obj2;
            } else if (e0Var2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.c0) {
                i0Var5.j0(-1661321541);
                in.swiggy.android.compose.instamart.print.viewmodel.c0 c0Var2 = (in.swiggy.android.compose.instamart.print.viewmodel.c0) e0Var2;
                String str10 = c0Var2.f33668a;
                String str11 = c0Var2.b;
                in.swiggy.android.compose.instamart.print.composable.common.f fVar3 = c0Var2.f33669c;
                str = c0Var2.f33670d;
                if (str == null) {
                    i0Var5.j0(38903499);
                    i0Var5.s(r7);
                    obj3 = r11;
                    cVar = null;
                } else {
                    i0Var5.j0(38903500);
                    zI7 = i0Var5.i(kVar2);
                    objU7 = i0Var5.U();
                    obj3 = r11;
                    if (zI7) {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorSuperCtaClicked", "onErrorSuperCtaClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$2);
                        objU7 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$2;
                    } else {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorSuperCtaClicked", "onErrorSuperCtaClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$3);
                        objU7 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$1$1$3;
                    }
                    in.swiggy.android.compose.instamart.print.composable.common.c cVar4 = new in.swiggy.android.compose.instamart.print.composable.common.c(str, (Function0) ((kotlin.reflect.f) objU7));
                    i0Var5.s(r7);
                    cVar = cVar4;
                }
                str2 = c0Var2.f33671e;
                if (str2 == null) {
                    i0Var5.j0(39086058);
                    i0Var5.s(r7);
                    kVar2 = kVar2;
                    cVar2 = null;
                } else {
                    i0Var5.j0(39086059);
                    zI8 = i0Var5.i(kVar2);
                    objU8 = i0Var5.U();
                    if (zI8) {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorCommonCtaClicked", "onErrorCommonCtaClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$2);
                        objU8 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$2;
                    } else {
                        Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onErrorCommonCtaClicked", "onErrorCommonCtaClicked()V", 0);
                        i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$3);
                        objU8 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$3$2$1$3;
                    }
                    cVar2 = new in.swiggy.android.compose.instamart.print.composable.common.c(str2, (Function0) ((kotlin.reflect.f) objU8));
                    i0Var5.s(r7);
                }
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.d(new in.swiggy.android.compose.instamart.print.composable.common.h(str10, str11, fVar3, cVar, cVar2), null, i0Var5, r7);
                i0Var5.s(r7);
            } else {
                kVar2 = kVar2;
                obj3 = r11;
                if (e0Var2 instanceof b0) {
                    throw defpackage.w.y(-1661326168, i0Var5, r7);
                }
                i0Var5.j0(-1661299960);
                j((b0) e0Var2, kVar2, l2VarF, i0Var5, (i3 << 3) & 112);
                i0Var5.s(r7);
            }
            i0Var5.s(true);
            if (((z) y2VarCollectAsStateWithLifecycle2.getValue()).f33727a) {
                i0Var5.j0(1093826327);
                z zVar2 = (z) y2VarCollectAsStateWithLifecycle2.getValue();
                zI13 = i0Var5.i(kVar2);
                objU13 = i0Var5.U();
                if (zI13) {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1(0, kVar, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddToCartClicked", "onAddToCartClicked()V", 0);
                    kVar2 = kVar;
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$2);
                    objU13 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$2;
                } else {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$1(0, kVar, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onAddToCartClicked", "onAddToCartClicked()V", 0);
                    kVar2 = kVar;
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$3);
                    objU13 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$1$4$3;
                }
                a(zVar2, (Function0) ((kotlin.reflect.f) objU13), i0Var5, r7);
            } else {
                i0Var5.j0(1081581482);
            }
            i0Var5.s(r7);
            i0Var5.s(true);
            androidx.compose.material.f0.l(q3Var, z2.k(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h)), null, i0Var5, 6, 4);
            a0Var = (in.swiggy.android.compose.instamart.print.viewmodel.a0) y2VarCollectAsStateWithLifecycle3.getValue();
            if (a0Var == null) {
                i0Var5.j0(1009060051);
                i0Var5.s(r7);
                kVar2 = kVar2;
                obj4 = obj3;
                i0Var2 = i0Var5;
            } else {
                i0Var5.j0(1009060052);
                String str12 = a0Var.b;
                String str13 = a0Var.f33658c;
                String str14 = a0Var.f33659d;
                String str15 = a0Var.f33660e;
                zI9 = i0Var5.i(kVar2);
                objU9 = i0Var5.U();
                if (zI9) {
                    kVar2 = kVar;
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogPositiveClicked", "onDialogPositiveClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$2);
                    objU9 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$2;
                } else {
                    kVar2 = kVar;
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogPositiveClicked", "onDialogPositiveClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$3);
                    objU9 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$1$3;
                }
                kotlin.reflect.f fVar4 = (kotlin.reflect.f) objU9;
                zI10 = i0Var5.i(kVar2);
                objU10 = i0Var5.U();
                if (zI10) {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogNegativeClicked", "onDialogNegativeClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$2);
                    objU10 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$2;
                } else {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDialogNegativeClicked", "onDialogNegativeClicked()V", 0);
                    i0Var5.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$3);
                    objU10 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$3;
                }
                obj4 = obj3;
                com.google.android.play.core.splitinstall.o.l(0, 0, i0Var5, str12, str13, str14, str15, (Function0) fVar4, (Function0) ((kotlin.reflect.f) objU10));
                i0 i0Var8 = i0Var5;
                i0Var8.s(r7);
                i0Var2 = i0Var8;
            }
            list = (List) y2VarCollectAsStateWithLifecycle4.getValue();
            if (list == null) {
                i0Var2.j0(1009492160);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(1009492161);
                boolean zE2 = com.facebook.appevents.c.E((Context) i0Var2.k(v1Var));
                zI11 = i0Var2.i(kVar2);
                objU11 = i0Var2.U();
                if (zI11) {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$2 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryDismissed", "onUploadSummaryDismissed()V", 0);
                    i0Var2.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$2);
                    objU11 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$2;
                } else {
                    Object instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$3 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$1(0, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryDismissed", "onUploadSummaryDismissed()V", 0);
                    i0Var2.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$3);
                    objU11 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$1$3;
                }
                i0 i0Var9 = i0Var2;
                obj4 = obj4;
                in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function0) ((kotlin.reflect.f) objU11), false, zE2, androidx.compose.runtime.internal.g.d(-951658332, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.instamart.print.composable.n
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                        ((Boolean) obj7).getClass();
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj8;
                        int iIntValue = ((Integer) obj9).intValue();
                        ((androidx.compose.foundation.layout.v) obj6).getClass();
                        i0 i0Var10 = (i0) mVar2;
                        if (i0Var10.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                            List<DocUploadStatusRouteItem> list2 = list;
                            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                            for (DocUploadStatusRouteItem docUploadStatusRouteItem : list2) {
                                arrayList.add(new v(docUploadStatusRouteItem.f33915a, docUploadStatusRouteItem.b, docUploadStatusRouteItem.f33916c));
                            }
                            in.swiggy.android.compose.instamart.print.viewmodel.k kVar4 = kVar2;
                            boolean zI15 = i0Var10.i(kVar4);
                            Object objU19 = i0Var10.U();
                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (zI15 || objU19 == w0Var) {
                                InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1 instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1(0, kVar4, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryContinueClicked", "onUploadSummaryContinueClicked()V", 0);
                                i0Var10.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1);
                                objU19 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$2$1;
                            }
                            Function0 function13 = (Function0) ((kotlin.reflect.f) objU19);
                            boolean zI16 = i0Var10.i(kVar4);
                            Object objU20 = i0Var10.U();
                            if (zI16 || objU20 == w0Var) {
                                InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1 instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1 = new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1(0, kVar4, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onUploadSummaryReuploadClicked", "onUploadSummaryReuploadClicked()V", 0);
                                i0Var10.t0(instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1);
                                objU20 = instamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$3$2$3$1;
                            }
                            in.swiggy.android.widget.rxcards.viewmodels.rig.h.i(arrayList, function13, (Function0) ((kotlin.reflect.f) objU20), androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15.0f, 7), i0Var10, 3072, 0);
                        } else {
                            i0Var10.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var2), i0Var9, 100663296, 95);
                i0Var3 = i0Var9;
            }
            i0Var3.s(r7);
            yVar2 = yVar;
            zI12 = i0Var3.i(r28) | i0Var3.i(yVar2);
            objU12 = i0Var3.U();
            if (zI12) {
                objU12 = new o(rVarA, yVar2, r7);
                i0Var3.t0(objU12);
            } else {
                objU12 = new o(rVarA, yVar2, r7);
                i0Var3.t0(objU12);
            }
            in.swiggy.android.compose.instamart.print.composable.common.l.b(yVar2, (Function0) objU12, i0Var3, (i3 >> 3) & 14);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            yVar2 = yVar;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(kVar2, yVar2, i2, 2);
        }
    }

    public static final void h(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, in.swiggy.android.compose.instamart.print.viewmodel.y yVar, androidx.compose.runtime.m mVar, int i2) {
        kVar.getClass();
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-528511027);
        int i3 = (i0Var.i(kVar) ? 4 : 2) | i2 | (i0Var.i(yVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(BusinessLine.Instamart, AppType.Instamart, null, 28), androidx.compose.runtime.internal.g.d(1018595640, new a(kVar, yVar), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(kVar, yVar, i2, 1);
        }
    }

    public static final void i(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1624871479);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6882e);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            t2.a(qVarA, wVar.g(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var, 0, 28);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 19);
        }
    }

    public static final void j(b0 b0Var, in.swiggy.android.compose.instamart.print.viewmodel.k kVar, l2 l2Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        int i4;
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = kVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(302008458);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(b0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(kVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(l2Var) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(kVar2.H, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.ui.q qVarG = f2.g(n2.f3607c, l2Var, true);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            List list = b0Var.f33663a;
            int iIntValue = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
            boolean zI = i0Var.i(kVar2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                z = true;
                i4 = i3;
                InstamartPrintPreviewScreenKt$PreviewBody$1$1$1 instamartPrintPreviewScreenKt$PreviewBody$1$1$1 = new InstamartPrintPreviewScreenKt$PreviewBody$1$1$1(1, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onPageChanged", "onPageChanged(I)V", 0);
                i0Var.t0(instamartPrintPreviewScreenKt$PreviewBody$1$1$1);
                objU = instamartPrintPreviewScreenKt$PreviewBody$1$1$1;
            } else {
                i4 = i3;
                z = true;
            }
            Function1 function1 = (Function1) ((kotlin.reflect.f) objU);
            boolean zI2 = i0Var.i(kVar2);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                InstamartPrintPreviewScreenKt$PreviewBody$1$2$1 instamartPrintPreviewScreenKt$PreviewBody$1$2$1 = new InstamartPrintPreviewScreenKt$PreviewBody$1$2$1(1, kVar2, in.swiggy.android.compose.instamart.print.viewmodel.k.class, "onDeleteDocumentClicked", "onDeleteDocumentClicked(Ljava/lang/String;)V", 0);
                i0Var.t0(instamartPrintPreviewScreenKt$PreviewBody$1$2$1);
                objU2 = instamartPrintPreviewScreenKt$PreviewBody$1$2$1;
            }
            e(list, iIntValue, function1, (Function1) ((kotlin.reflect.f) objU2), i0Var, 0);
            b(b0Var, kVar2, i0Var, i4 & 126);
            i0Var.s(z);
        } else {
            kVar2 = kVar2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(b0Var, kVar2, l2Var, i2, 25);
        }
    }

    public static final void k(boolean z, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-351107029);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(z2.m(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b)), 12.0f, 12.0f, 12.0f, 12.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_cross, i0Var, 0), null, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, 1, androidx.compose.foundation.p.k(n2.o(nVar, 36.0f), false, null, null, null, function0, 15)), androidx.compose.ui.graphics.a0.b, i0Var, 3128, 0);
            i0Var = i0Var;
            x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.customise_print), TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, new r1(1.0f, true)), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            if (z) {
                i0Var.j0(-1730325159);
                in.swiggy.android.instamart_widgets.di.b.i(new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.l.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.add_documents), (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function1, 1536), n2.g(n2.s(nVar, 131.0f), 38.0f), null, null, null, null, i0Var, 48, 60);
            } else {
                i0Var.j0(-1747024301);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(z, function0, function1, i2, 0);
        }
    }

    public static final void l(final in.swiggy.android.compose.instamart.print.viewmodel.f0 f0Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final Function0 function1;
        final androidx.compose.ui.q qVar2;
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.p;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1624002525);
        int i3 = (i0Var.g(f0Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z = f0Var.f33680f;
            in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
            function1 = function0;
            qVar2 = qVar;
            com.facebook.appevents.c.a(z ? new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_PRIMARY), fVar, hVar, CardThemeColor.COLOR_PRIMARY_SUB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48) : new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.DIVIDER_COLOR), fVar, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56), androidx.compose.foundation.p.k(qVar2, false, null, null, null, function1, 15), androidx.compose.runtime.internal.g.d(-938366343, new in.swiggy.android.commonsui.ui.view.quickfilter.d(f0Var, 6), i0Var), i0Var, 384);
        } else {
            function1 = function0;
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(function1, qVar2, i2) { // from class: in.swiggy.android.compose.instamart.print.composable.k
                public final /* synthetic */ Function0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f33572c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    q.l(this.f33571a, this.b, this.f33572c, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void m(ArrayList arrayList, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(945975078);
        char c2 = 2;
        int i3 = (i2 & 6) == 0 ? (i0Var.i(arrayList) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        boolean z = false;
        boolean z2 = true;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-280507690);
            for (List<in.swiggy.android.compose.instamart.print.viewmodel.f0> list : CollectionsKt.M(arrayList, 2)) {
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                char c3 = c2;
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, z2, new c0(z)), androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-233947431);
                for (in.swiggy.android.compose.instamart.print.viewmodel.f0 f0Var : list) {
                    boolean zG = i0Var.g(f0Var) | ((i3 & 112) == 32);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new f(4, function1, f0Var);
                        i0Var.t0(objU);
                    }
                    l(f0Var, (Function0) objU, j2.a(nVar, 1.0f), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.j0(-233938749);
                int size = 2 - list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    n1.a(i0Var, j2.a(nVar, 1.0f));
                }
                i0Var.s(false);
                i0Var.s(true);
                z2 = true;
                z = false;
                c2 = c3;
            }
            i0Var.s(z);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(arrayList, function1, i2, 16);
        }
    }

    public static final void n(float f2, float f3, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(291944965);
        if (i0Var.Z(i2 & 1, (i2 & 19) != 18)) {
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.ui.n.b, f2), f3);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.r0(), androidx.compose.foundation.shape.g.b(4.0f)), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(i2, f2, f3, 0);
        }
    }
}
