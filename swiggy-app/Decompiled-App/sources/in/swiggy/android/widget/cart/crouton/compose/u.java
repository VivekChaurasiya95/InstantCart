package in.swiggy.android.widget.cart.crouton.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.o1;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlin.coroutines.d] */
    public static final void a(in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, boolean z, boolean z2, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, boolean z3, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.cart.crouton.compose.kit.k kVar2;
        Object instamartCartCroutonKt$CartCroutonPill$7$1;
        androidx.compose.ui.unit.d dVar;
        int i3;
        boolean z4;
        f fVar;
        boolean z5;
        boolean z6;
        boolean z7;
        in.swiggy.android.widget.cart.crouton.compose.kit.c cVar;
        float f2;
        in.swiggy.android.widget.cart.crouton.compose.kit.k kVar3;
        Function0 function2;
        final androidx.compose.ui.unit.d dVar2;
        androidx.compose.ui.e eVar;
        androidx.compose.foundation.layout.w wVar;
        androidx.compose.ui.e eVar2 = androidx.compose.ui.b.o;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        in.swiggy.android.widget.cart.crouton.compose.kit.h hVar = kVar.f69198i;
        ArrayList arrayList = kVar.f69191a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1219999578);
        int i4 = i2 | (i0Var.g(kVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.h(z3) ? 1048576 : 524288);
        if (i0Var.Z(i4 & 1, (i4 & 599187) != 599186)) {
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Configuration configuration = (Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a);
            androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var.k(i1.f8070l);
            float f3 = d.b;
            boolean zE = i0Var.e(configuration.screenWidthDp);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var) {
                androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(configuration.screenWidthDp);
                androidx.compose.ui.unit.g gVar3 = new androidx.compose.ui.unit.g(430.0f);
                if (gVar2.compareTo(gVar3) > 0) {
                    gVar2 = gVar3;
                }
                objU = new androidx.compose.ui.unit.g(gVar2.f8729a - 56.0f);
                i0Var.t0(objU);
            }
            float f4 = ((androidx.compose.ui.unit.g) objU).f8729a;
            int i5 = i4 & 14;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new f(kVar);
                i0Var.t0(objU2);
            }
            f fVar2 = (f) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU3);
            }
            final androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU4);
            }
            final d0 d0Var = (d0) objU4;
            boolean zB = fVar2.b();
            h1 h1Var = fVar2.f69144e;
            h1 h1Var2 = fVar2.f69145f;
            h1 h1Var3 = fVar2.f69147h;
            y2 y2VarA = androidx.compose.animation.core.e.a(zB ? f4 : 160.0f, androidx.compose.animation.core.c.h(0.6f, 240.0f, null, 4), null, i0Var, 48, 12);
            float fC = kotlin.ranges.r.c((((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a - 160.0f) / (f4 - 160.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            int iD = kotlin.ranges.r.d(arrayList.size(), 0, 3);
            y2 y2VarA2 = androidx.compose.animation.core.e.a(fVar2.b() ? 6.0f : 18.0f, null, null, i0Var, 0, 14);
            y2 y2VarA3 = androidx.compose.animation.core.e.a(iD <= 1 ? 28.0f : (((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a * (iD - 1)) + 28.0f, null, null, i0Var, 0, 14);
            Boolean boolValueOf = Boolean.valueOf(fVar2.b());
            boolean zI = i0Var.i(fVar2) | i0Var.i(aVar);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                objU5 = new InstamartCartCroutonKt$CartCroutonPill$2$1(fVar2, aVar, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU5);
            if (z) {
                Boolean bool = Boolean.FALSE;
                ((w2) h1Var2).setValue(bool);
                ((w2) h1Var3).setValue(bool);
                ((w2) fVar2.f69143d).setValue(bool);
                ((w2) h1Var).setValue(null);
            }
            if (kVar.f69196g && !((Boolean) ((w2) h1Var2).getValue()).booleanValue()) {
                ((w2) h1Var3).setValue(Boolean.TRUE);
                fVar2.d(j.f69167d);
            }
            Boolean bool2 = (Boolean) ((w2) h1Var3).getValue();
            bool2.getClass();
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zI2 = ((i4 & 112) == 32) | i0Var.i(fVar2) | i0Var.g(dVar3);
            Object objU6 = i0Var.U();
            if (zI2 || objU6 == w0Var) {
                objU6 = new InstamartCartCroutonKt$CartCroutonPill$3$1(z, fVar2, dVar3, null);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.i(bool2, boolValueOf2, (Function2) objU6, i0Var);
            Boolean boolValueOf3 = Boolean.valueOf(z2);
            int i6 = i4 & 896;
            boolean zI3 = (i6 == 256) | i0Var.i(fVar2) | (i5 == 4);
            Object objU7 = i0Var.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new InstamartCartCroutonKt$CartCroutonPill$4$1(z2, fVar2, kVar, null);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf3, (Function2) objU7);
            Object[] objArr = {Boolean.valueOf(fVar2.a()), Boolean.valueOf(fVar2.c()), Boolean.valueOf(kVar.f69192c), kVar.f69197h};
            boolean zI4 = i0Var.i(fVar2) | (i5 == 4);
            Object objU8 = i0Var.U();
            if (zI4 || objU8 == w0Var) {
                objU8 = new InstamartCartCroutonKt$CartCroutonPill$5$1(fVar2, kVar, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU8, i0Var);
            Object[] objArr2 = {kVar.f69194e, Boolean.valueOf(fVar2.a()), Boolean.valueOf(fVar2.c()), hVar};
            boolean zI5 = i0Var.i(fVar2) | (i5 == 4);
            Object objU9 = i0Var.U();
            if (zI5 || objU9 == w0Var) {
                objU9 = new InstamartCartCroutonKt$CartCroutonPill$6$1(fVar2, kVar, null);
                i0Var.t0(objU9);
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) objU9, i0Var);
            Boolean boolValueOf4 = Boolean.valueOf(fVar2.a());
            Boolean boolValueOf5 = Boolean.valueOf(z2);
            boolean zI6 = i0Var.i(fVar2) | (i6 == 256) | (i5 == 4) | ((57344 & i4) == 16384);
            Object objU10 = i0Var.U();
            if (zI6 || objU10 == w0Var) {
                dVar = dVar3;
                i3 = i4;
                z4 = false;
                instamartCartCroutonKt$CartCroutonPill$7$1 = new InstamartCartCroutonKt$CartCroutonPill$7$1(fVar2, z2, kVar, function1, null);
                fVar = fVar2;
                i0Var.t0(instamartCartCroutonKt$CartCroutonPill$7$1);
            } else {
                i3 = i4;
                instamartCartCroutonKt$CartCroutonPill$7$1 = objU10;
                fVar = fVar2;
                z4 = false;
                dVar = dVar3;
            }
            androidx.compose.runtime.j.h(hVar, boolValueOf4, boolValueOf5, (Function2) instamartCartCroutonKt$CartCroutonPill$7$1, i0Var);
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            ((Context) i0Var.k(z2Var)).getResources();
            androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6885h;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar4, z4);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            boolean zA = fVar.a();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.unit.d dVar4 = dVar;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (zA) {
                i0Var.j0(1467107191);
                androidx.compose.ui.q qVarA = wVar2.a(h2.g(nVar, "basketLayer"), gVar4);
                a aVar2 = fVar.f69149j;
                in.swiggy.android.widget.cart.crouton.compose.kit.j jVar = (in.swiggy.android.widget.cart.crouton.compose.kit.j) CollectionsKt.firstOrNull(arrayList);
                androidx.transition.o.d(aVar2, jVar != null ? jVar.b : null, qVarA, i0Var, 8);
                z5 = false;
            } else {
                z5 = false;
                i0Var.j0(1446508962);
            }
            i0Var.s(z5);
            if (((Boolean) ((w2) fVar.f69148i).getValue()).booleanValue()) {
                i0Var.j0(1467568130);
                androidx.compose.ui.q qVarG = h2.g(nVar, "floatingCartCrouton");
                boolean zI7 = i0Var.i(fVar) | i0Var.i(r30);
                Object objU11 = i0Var.U();
                if (zI7 || objU11 == w0Var) {
                    objU11 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(1, fVar, r30);
                    i0Var.t0(objU11);
                }
                f fVar3 = fVar;
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(n2.s(in.swiggy.android.swiggylynx.utils.f.f(androidx.compose.ui.draw.n.e(androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU11), 8.0f, androidx.compose.foundation.shape.g.b(8.0f), false, 0L, 0L, 24), null, function0, 15), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), androidx.compose.ui.graphics.i0.b(Color.parseColor("#FF0050FF")), androidx.compose.foundation.shape.g.b(12.0f));
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                boolean zI8 = i0Var.i(fVar3);
                Object objU12 = i0Var.U();
                if (zI8 || objU12 == w0Var) {
                    objU12 = new in.swiggy.android.swiggylynx.webchromeclient.a(fVar3, 21);
                    i0Var.t0(objU12);
                }
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU12), 12.0f, 8.0f);
                androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar5 = androidx.compose.foundation.layout.k.f3587c;
                a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar5, eVar3, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
                androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar4, i0Var, 54);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarE2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function5);
                androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function8);
                if (fVar3.b()) {
                    i0Var.j0(810774254);
                    androidx.compose.ui.q qVarA2 = j2.a(nVar, 1.0f);
                    boolean zD = i0Var.d(fC);
                    Object objU13 = i0Var.U();
                    if (zD || objU13 == w0Var) {
                        objU13 = new com.swiggy.android.dw.renderer.compose.view.u(fC, 6);
                        i0Var.t0(objU13);
                    }
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.graphics.i0.h(qVarA2, (Function1) objU13), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    f2 = 8.0f;
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode5 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function4);
                    androidx.compose.runtime.j.r(i0Var, kVarM5, function5);
                    androidx.activity.a.u(iHashCode5, i0Var, function6, i0Var, function7);
                    androidx.compose.runtime.j.r(i0Var, qVarD6, function8);
                    kVar3 = kVar;
                    androidx.compose.ui.text.h hVar2 = kVar3.f69193d;
                    i0Var.j0(-840073753);
                    eVar = eVar3;
                    wVar = wVar2;
                    cVar = null;
                    function2 = function3;
                    dVar2 = dVar4;
                    com.google.android.play.core.splitinstall.l.b(hVar2, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, n2.e(nVar, 1.0f), 2, 2, null, i0Var, 224688, 64);
                    i0Var = i0Var;
                    a1.x(i0Var, false, true, false);
                } else {
                    cVar = null;
                    f2 = 8.0f;
                    kVar3 = kVar;
                    function2 = function3;
                    dVar2 = dVar4;
                    eVar = eVar3;
                    wVar = wVar2;
                    i0Var.j0(788468080);
                    i0Var.s(false);
                }
                androidx.compose.ui.e eVar4 = fVar3.b() ? eVar2 : eVar;
                androidx.compose.ui.q qVarG2 = h2.g(nVar, "quantityTextColumn");
                if (!fVar3.b()) {
                    qVarG2 = j2.a(qVarG2, 1.0f);
                }
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.z(qVarG2, fVar3.b() ? eVar2 : eVar, 2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar5, eVar4, i0Var, 0);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function5);
                androidx.activity.a.u(iHashCode6, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function8);
                i0 i0Var2 = i0Var;
                com.google.android.play.core.splitinstall.l.c("CART", TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_BUTTON_PRIMARY, null, 0, 0, null, i0Var2, 438);
                com.google.android.play.core.splitinstall.l.c(kVar3.b, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 0, 0, null, i0Var2, 432);
                i0Var2.s(true);
                androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6883f;
                androidx.compose.ui.q qVarS = n2.s(nVar, ((androidx.compose.ui.unit.g) y2VarA3.getValue()).f8729a);
                float f5 = d.b;
                androidx.compose.ui.q qVarG3 = n2.g(qVarS, 28.0f);
                z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar5, false);
                int iHashCode7 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarG3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD4, function4);
                androidx.compose.runtime.j.r(i0Var2, kVarM7, function5);
                androidx.activity.a.u(iHashCode7, i0Var2, function6, i0Var2, function7);
                androidx.compose.runtime.j.r(i0Var2, qVarD8, function8);
                in.swiggy.android.widget.cart.crouton.compose.kit.c cVar2 = fVar3.a() ? cVar : kVar3.f69195f;
                float f6 = ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a;
                boolean zG = i0Var2.g(dVar2) | i0Var2.i(d0Var) | i0Var2.i(r30);
                Object objU14 = i0Var2.U();
                if (zG || objU14 == w0Var) {
                    objU14 = new Function1() { // from class: in.swiggy.android.widget.cart.crouton.compose.s
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new InstamartCartCroutonKt$CartCroutonPill$bouncePill$1(bVar, dVar2.v0(((Boolean) obj).booleanValue() ? d.f69133g : -d.f69133g), null), 3);
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU14);
                }
                ?? r7 = cVar;
                g.d(arrayList, f6, cVar2, (Function1) objU14, null, i0Var2, 0);
                i0Var2.s(true);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var2, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, i0Var2), 5), i0Var2, 440, 56);
                i0Var = i0Var2;
                i0Var.s(true);
                in.swiggy.android.widget.cart.crouton.compose.kit.i iVar = (in.swiggy.android.widget.cart.crouton.compose.kit.i) ((w2) fVar3.f69142c).getValue();
                if (iVar == null) {
                    i0Var.j0(-891567403);
                    i0Var.s(false);
                    kVar2 = kVar3;
                } else {
                    i0Var.j0(-891567402);
                    kVar2 = kVar;
                    j.a(iVar, fVar3.b(), z3, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, ((i3 >> 12) & 896) | 3072);
                    i0Var.s(false);
                }
                i0Var.s(true);
                if (r2.c()) {
                    i0Var.j0(2084677963);
                    in.swiggy.android.widget.cart.crouton.compose.kit.h hVar3 = (in.swiggy.android.widget.cart.crouton.compose.kit.h) ((w2) h1Var).getValue();
                    if (hVar3 == null) {
                        i0Var.j0(200507414);
                        z7 = false;
                    } else {
                        i0Var.j0(200507415);
                        boolean zI9 = i0Var.i(r2) | (i5 == 4);
                        Object objU15 = i0Var.U();
                        if (zI9 || objU15 == w0Var) {
                            objU15 = new InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1(fVar3, kVar2, r7);
                            i0Var.t0(objU15);
                        }
                        z7 = false;
                        g.a(hVar3, (Function1) objU15, androidx.compose.ui.draw.n.a(n2.g(n2.e(wVar.a(nVar, gVar), 1.0f), d.f69134h), androidx.compose.foundation.shape.g.b(12.0f)), i0Var, 0);
                    }
                    i0Var.s(z7);
                } else {
                    z7 = false;
                    i0Var.j0(174188074);
                }
                i0Var.s(z7);
                z6 = true;
                i0Var.s(true);
            } else {
                z6 = true;
                z7 = false;
                kVar2 = kVar;
                i0Var.j0(1446508962);
            }
            i0Var.s(z7);
            i0Var.s(z6);
        } else {
            kVar2 = kVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.e(kVar2, z, z2, function0, function1, qVar, z3, i2);
        }
    }

    public static final void b(in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, androidx.compose.ui.text.h hVar, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function2;
        Function0 function3;
        boolean z2;
        androidx.compose.ui.q qVar2;
        h1 h1Var;
        androidx.compose.animation.core.w wVar;
        f0 f0VarP;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1806161159);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(hVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function2 = function0;
            i3 |= i0Var.i(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i2 & 3072) == 0) {
            function3 = function1;
            i3 |= i0Var.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function3 = function1;
        }
        int i4 = i3 | 24576;
        if ((196608 & i2) == 0) {
            z2 = z;
            i4 |= i0Var.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            z2 = z;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(kVar);
                i0Var.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            boolean z3 = (i4 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new InstamartCartCroutonKt$InstamartCartCrouton$2$1(kVar, h1Var2, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, kVar, (Function2) objU2);
            final boolean z4 = kVar == null;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            boolean z5 = ((Boolean) h1Var3.getValue()).booleanValue() && (kVar == null || !kVar.f69196g);
            h1Var3.setValue(Boolean.valueOf(z4));
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU4);
            }
            h1 h1Var4 = (h1) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU5);
            }
            h1 h1Var5 = (h1) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU6);
            }
            d0 d0Var = (d0) objU6;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU7);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU7;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Configuration configuration = (Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a);
            boolean zE = i0Var.e(configuration.screenHeightDp);
            Object objU8 = i0Var.U();
            if (zE || objU8 == w0Var) {
                objU8 = Float.valueOf(dVar.v0(configuration.screenHeightDp));
                i0Var.t0(objU8);
            }
            float fFloatValue = ((Number) objU8).floatValue();
            boolean zI = i0Var.i(d0Var) | i0Var.i(bVar) | i0Var.i(lifecycleOwner);
            Object objU9 = i0Var.U();
            if (zI || objU9 == w0Var) {
                h1Var = h1Var4;
                objU9 = new androidx.activity.compose.c((Object) lifecycleOwner, h1Var, (Object) d0Var, (Object) bVar, (Object) h1Var5, 15);
                i0Var.t0(objU9);
            } else {
                h1Var = h1Var4;
            }
            androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU9, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean zI2 = i0Var.i(bVar) | i0Var.d(fFloatValue);
            Object objU10 = i0Var.U();
            if (zI2 || objU10 == w0Var) {
                objU10 = new o1(bVar, fFloatValue, 7);
                i0Var.t0(objU10);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU10);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6885h, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z6 = z4 && hVar != null;
            w1 w1Var = new w1(200, 600, androidx.compose.animation.core.a0.f2464d);
            Object objU11 = i0Var.U();
            if (objU11 == w0Var) {
                objU11 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU11);
            }
            androidx.compose.animation.o.d(z6, null, c0.p(w1Var, (Function1) objU11), g0.b, null, androidx.compose.runtime.internal.g.d(858528489, new in.swiggy.android.dogallery.ui.gallery.tab.a(hVar, 15), i0Var), i0Var, 196608, 18);
            final in.swiggy.android.widget.cart.crouton.compose.kit.k kVar2 = (in.swiggy.android.widget.cart.crouton.compose.kit.k) h1Var2.getValue();
            if (kVar2 == null) {
                i0Var.j0(-680895378);
            } else {
                i0Var.j0(-680895377);
                boolean z7 = !z4;
                if (z5) {
                    i0Var.j0(307507157);
                    wVar = null;
                    w1 w1VarI = androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6);
                    Object objU12 = i0Var.U();
                    if (objU12 == w0Var) {
                        objU12 = new com.mixpanel.android.sessionreplay.models.a(22);
                        i0Var.t0(objU12);
                    }
                    f0VarP = c0.p(w1VarI, (Function1) objU12);
                    i0Var.s(false);
                } else {
                    wVar = null;
                    i0Var.j0(307714857);
                    i0Var.s(false);
                    f0VarP = f0.b;
                }
                w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, wVar, 6);
                Object objU13 = i0Var.U();
                if (objU13 == w0Var) {
                    objU13 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU13);
                }
                final Function0 function5 = function2;
                final boolean z8 = z2;
                final h1 h1Var6 = h1Var;
                final Function0 function6 = function3;
                androidx.compose.animation.o.d(z7, null, f0VarP, c0.s(w1VarI2, (Function1) objU13), null, androidx.compose.runtime.internal.g.d(-924630507, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.cart.crouton.compose.r
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        ((androidx.compose.animation.p) obj).getClass();
                        boolean zBooleanValue = ((Boolean) h1Var6.getValue()).booleanValue();
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 7);
                        u.a(kVar2, z4, zBooleanValue, function5, function6, qVarO, z8, (androidx.compose.runtime.m) obj2, 196608);
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 199680, 18);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(kVar, hVar, function0, function1, qVar2, z, i2);
        }
    }

    public static final void c(androidx.compose.ui.text.h hVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1904078260);
        int i4 = (i0Var.g(hVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f2 = d.f69135i;
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(f2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVar, androidx.compose.ui.graphics.a0.f7009e, fVarD);
            long j2 = d.f69137k;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.c(qVarD, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(d.f69138l), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), fVarD, 4), d.f69136j);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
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
            com.google.android.play.core.splitinstall.l.b(hVar, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, n2.e(androidx.compose.ui.n.b, 1.0f), 1, 2, new androidx.compose.ui.text.style.j(3), i0Var, (i4 & 14) | 224688, 0);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.track.v4.ui.orderinfo.widgets.b(hVar, qVar, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, f fVar, ContinuationImpl continuationImpl) {
        InstamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1 instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1;
        if (continuationImpl instanceof InstamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1) {
            instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1 = (InstamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1) continuationImpl;
            int i2 = instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69102c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69102c = i2 - Integer.MIN_VALUE;
            } else {
                instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1 = new InstamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1(continuationImpl);
            }
        } else {
            instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1 = new InstamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1(continuationImpl);
        }
        Object obj = instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69102c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (kVar.f69192c) {
                fVar.e(true);
            } else {
                long jLongValue = kVar.f69197h.longValue();
                instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69101a = fVar;
                instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69102c = 1;
                if (kotlinx.coroutines.n.l(jLongValue, instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fVar = instamartCartCroutonKt$CartCroutonPill$applyExpansionDecision$1.f69101a;
        kotlin.l.b(obj);
        fVar.e(false);
        return Unit.f87273a;
    }
}
