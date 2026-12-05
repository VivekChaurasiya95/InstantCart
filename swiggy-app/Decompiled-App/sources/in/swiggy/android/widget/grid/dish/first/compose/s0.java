package in.swiggy.android.widget.grid.dish.first.compose;

import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class s0 {
    public static final void a(final in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, final in.swiggy.android.dls.imageloading.a aVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, androidx.compose.runtime.m mVar, int i2) {
        c0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(548459073);
        int i3 = i2 | (i0Var.g(c0Var) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304) | (i0Var.i(function5) ? 67108864 : 33554432);
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            final y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(c0Var.v, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            final androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "toing-card-press", null, i0Var, 3120, 20);
            boolean zI = i0Var.i(view) | ((57344 & i3) == 16384);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(14, view, function1);
                i0Var.t0(objU2);
            }
            final Function0 function6 = (Function0) objU2;
            boolean zI2 = i0Var.i(view) | ((i3 & 458752) == 131072);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new in.swiggy.address.formV2.ui.buildingPhoto.f(15, view, function2);
                i0Var.t0(objU3);
            }
            final Function0 function7 = (Function0) objU3;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            boolean zG = i0Var.g(y2VarB);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new defpackage.r(y2VarB, 23);
                i0Var.t0(objU4);
            }
            z2.a(androidx.compose.foundation.p.i(androidx.compose.ui.graphics.i0.h(qVarD, (Function1) objU4), lVar, null, false, null, null, function0, 28), null, false, androidx.compose.runtime.internal.g.d(-302007893, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.dish.first.compose.q0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    float fFloatValue;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var2 = c0Var;
                        float f2 = c0Var2.n ? 39.0f : 31.0f;
                        boolean z = c0Var2.o;
                        float f3 = z ? 22.0f : 0.0f;
                        float f4 = 8.0f + f2 + f3 + (c0Var2.p ? 21.0f : 0.0f) + ((z || !c0Var2.q) ? 0.0f : 20.0f) + 8.0f + (c0Var2.r ? 25.0f : 18.0f) + 4.0f;
                        Float f5 = c0Var2.f72140g;
                        if (f5 != null) {
                            fFloatValue = f5.floatValue();
                        } else {
                            float fD = yVar.d();
                            float f6 = c0Var2.f72139f;
                            Float fValueOf = Float.valueOf(f6);
                            if (f6 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf = null;
                            }
                            fFloatValue = fD * (fValueOf != null ? fValueOf.floatValue() : 1.0f);
                        }
                        if (c0Var2.f72141h) {
                            fFloatValue = 385.0f;
                        }
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), fFloatValue + f4);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarG);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function8 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function8);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                        in.swiggy.android.dls.imageloading.a aVar2 = aVar;
                        androidx.compose.foundation.interaction.l lVar2 = lVar;
                        s0.d(c0Var2, aVar2, lVar2, function6, function3, function4, function5, i0Var2, 384);
                        s0.g(c0Var2, i0Var2, 0);
                        String str = c0Var2.f72144k;
                        if (str == null || StringsKt.T(str)) {
                            str = null;
                        }
                        if (str == null) {
                            i0Var2.j0(-1489715063);
                        } else {
                            i0Var2.j0(-1489715062);
                            com.facebook.internal.x.g(defpackage.w.m(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.dls_ck_restaurant_name_prefix), " ", str), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.p.i(androidx.compose.foundation.layout.k.o(nVar, 4.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), lVar2, null, false, null, null, function7, 28), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                            i0Var2 = i0Var2;
                        }
                        i0Var2.s(false);
                        s0.f(c0Var2, i0Var2, 0);
                        n1.a(i0Var2, n2.g(nVar, (c0Var2.f72142i == null && c0Var2.f72145l == null) ? 8.0f : 6.0f));
                        s0.e((in.swiggy.android.widget.grid.dish.first.compose.kit.b0) y2VarCollectAsStateWithLifecycle.getValue(), androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 6), i0Var2, 48);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.f(c0Var, aVar, qVar, function0, function1, function2, function3, function4, function5, i2, 4);
        }
    }

    public static final void b(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var2;
        Function0 function3;
        Function0 function4;
        Function0 function5;
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2043500569);
        int i3 = (i0Var.g(c0Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            c0Var2 = c0Var;
            function3 = function0;
            function4 = function1;
            function5 = function2;
            qVar2 = qVar;
            com.facebook.appevents.internal.e.e(ThemeColorMode.TOING, androidx.compose.runtime.internal.g.d(-1345335918, new p0(c0Var2, qVar2, function3, function4, function5), i0Var), i0Var, 54);
        } else {
            c0Var2 = c0Var;
            function3 = function0;
            function4 = function1;
            function5 = function2;
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p0(c0Var2, function3, function4, function5, qVar2, i2);
        }
    }

    public static final void c(in.swiggy.android.widget.grid.dish.first.compose.kit.b0 b0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.foundation.shape.f fVarB;
        long jE;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVarF;
        boolean z;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(728644801);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(b0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar2);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            boolean z3 = b0Var.f72131c;
            String str = b0Var.f72133e;
            String str2 = b0Var.f72132d;
            if (!z3 || str2 == null || StringsKt.T(str2)) {
                fVarB = z3 ? androidx.compose.foundation.shape.g.b(6.0f) : androidx.compose.foundation.shape.g.b(16.0f);
            } else {
                fVarB = androidx.compose.foundation.shape.g.c(6.0f, 2.0f, 2.0f, 6.0f);
            }
            String str3 = b0Var.f72130a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = z3 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.SPECIAL_PRICE_TEXT;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar2, fVarB);
            if (z3) {
                i0Var.j0(1873144270);
                jE = androidx.compose.ui.text.android.k.e(TextColor.FOOD_DEAL_RUSH_PRIMARY, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(1873146510);
                jE = androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_BACKGROUND, i0Var);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, jE, androidx.compose.ui.graphics.i0.b);
            if (z3) {
                i0Var.j0(1873149549);
                z = false;
                i0Var.s(false);
                nVar = nVar2;
                qVarF = nVar;
            } else {
                i0Var.j0(1873151126);
                nVar = nVar2;
                qVarF = androidx.compose.foundation.p.f(nVar, 1.0f, androidx.compose.ui.graphics.a0.c(0.15f, androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_TEXT, i0Var), 14), fVarB);
                z = false;
                i0Var.s(false);
            }
            boolean z4 = z;
            androidx.compose.ui.n nVar3 = nVar;
            com.facebook.internal.x.g(str3, textStyleV2, textColor, androidx.compose.foundation.layout.k.n(qVarD2.then(qVarF), 5.0f, 1.0f, 6.0f, 1.0f), 1, null, 1, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
            if (!z3 || str2 == null || StringsKt.T(str2) || str == null || StringsKt.T(str)) {
                z2 = true;
                i0Var.j0(-2084533891);
            } else {
                i0Var.j0(-2061360740);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, z4 ? 1 : 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.FOOD_DEAL_RUSH_PRIMARY;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, null, 1, null, 1, false, null, false, null, null, null, i0Var, 806904240, 0, 7592);
                com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, null, 1, null, 1, false, null, false, null, null, null, i0Var, 806904240, 0, 7592);
                z2 = true;
                i0Var.s(true);
            }
            i0Var.s(z4);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(b0Var, i2, 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    public static final void d(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, in.swiggy.android.dls.imageloading.a aVar, androidx.compose.foundation.interaction.l lVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarA;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(579286134);
        int i3 = i2 | (i0Var.g(c0Var) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f2 = c0Var.f72139f;
            Float fValueOf = Float.valueOf(f2);
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            Float f3 = c0Var.f72140g;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (f3 == null) {
                qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
            } else {
                Float f4 = f3.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f3 : null;
                if (f4 != null) {
                    qVarA = n2.g(n2.e(nVar, 1.0f), f4.floatValue());
                    if (qVarA == null) {
                        qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
                    }
                } else {
                    qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
                }
            }
            z2.a(qVarA, null, false, androidx.compose.runtime.internal.g.d(1490431968, new in.swiggy.android.widget.dynamic.banner.compose.c(c0Var, lVar, function0, function1, function2, function3, aVar, 3), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(c0Var, aVar, lVar, function0, function1, function2, function3, i2, 8);
        }
    }

    public static final void e(final in.swiggy.android.widget.grid.dish.first.compose.kit.b0 b0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-114211749);
        int i4 = i2 | (i0Var.g(b0Var) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = b0Var.b;
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(-867967411);
                com.facebook.internal.x.g(b0Var.f72130a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar, 1, null, 1, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i5 = 1;
                    y1VarW.f6839d = new Function2(b0Var, qVar, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.m0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72305a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.b0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72306c;

                        {
                            this.f72305a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f72305a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    s0.e(this.b, this.f72306c, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                                default:
                                    s0.e(this.b, this.f72306c, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-888463929);
            i0Var.s(false);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            String str2 = b0Var.b;
            if (str2 == null) {
                str2 = "";
            }
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 1597872, 384, 4008);
            i0Var = i0Var;
            n1.a(i0Var, n2.s(androidx.compose.ui.n.b, 4.0f));
            c(b0Var, i0Var, i4 & 14);
            i0Var.s(true);
            i3 = 0;
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(b0Var, qVar, i2, i3) { // from class: in.swiggy.android.widget.grid.dish.first.compose.m0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72305a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.b0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72306c;

                {
                    this.f72305a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f72305a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            s0.e(this.b, this.f72306c, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                        default:
                            s0.e(this.b, this.f72306c, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1846870060);
        int i4 = (i0Var.g(c0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            Float f2 = c0Var.f72142i;
            boolean z2 = c0Var.f72146m;
            String strConcat = c0Var.f72145l;
            if (strConcat == null || StringsKt.T(strConcat)) {
                strConcat = null;
            }
            if (f2 == null && strConcat == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new o0(c0Var, i2, 1);
                    return;
                }
                return;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (f2 == null) {
                i0Var.j0(364545814);
                i0Var.s(false);
                z = false;
            } else {
                i0Var.j0(364545815);
                float fFloatValue = f2.floatValue();
                if (z2) {
                    i3 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_dark;
                } else if (fFloatValue >= 4.0f) {
                    i3 = in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_4_5;
                } else {
                    i3 = fFloatValue >= 3.0f ? in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_3_4 : in.swiggy.dls.componentkit.d.dls_ck_toing_dish_rating_text_color_0_3;
                }
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i3);
                String str = strConcat;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.g(n2.s(nVar, 12.0f), 16.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jN, 5), i0Var, 25016, 40);
                n1.a(i0Var, n2.s(nVar, 3.0f));
                String strValueOf = String.valueOf(fFloatValue);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                z = false;
                com.facebook.internal.x.g(strValueOf, textStyleV2, textColor, null, 1, null, 1, false, null, false, null, new androidx.compose.ui.graphics.a0(jN), null, i0Var, 1597872, 0, 6056);
                String str2 = c0Var.f72143j;
                if (str2 == null || StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    i0Var.j0(-222915339);
                } else {
                    com.swiggy.assure.v1.x0.t(i0Var, -222915338, nVar, 4.0f, i0Var);
                    TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    if (!z2) {
                        textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    com.facebook.internal.x.g(str2, textStyleV3, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
                }
                i0Var.s(false);
                i0Var.s(false);
                strConcat = str;
            }
            if (strConcat == null) {
                i0Var.j0(366251651);
            } else {
                i0Var.j0(366251652);
                if (f2 != null) {
                    strConcat = " • ".concat(strConcat);
                }
                com.facebook.internal.x.g(strConcat, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new o0(c0Var, i2, 2);
        }
    }

    public static final void g(in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var, androidx.compose.runtime.m mVar, int i2) {
        final int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1779217908);
        int i4 = (i0Var.g(c0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            boolean z = c0Var.n;
            TextStyleV2 textStyleV2 = z ? TextStyleV2.BODY1_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            final float f2 = z ? 14.0f : 12.0f;
            float f3 = z ? 39.0f : 31.0f;
            int i5 = r0.f72337a[c0Var.b.ordinal()];
            if (i5 == 1) {
                i3 = in.swiggy.dls.componentkit.f.dls_ck_veg_white_12;
            } else if (i5 == 2) {
                i3 = in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_12;
            } else if (i5 == 3) {
                i3 = in.swiggy.android.dls.i.dls_ic_egg_12dp;
            } else {
                if (i5 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = in.swiggy.dls.componentkit.f.dls_ck_ic_dietary_none;
            }
            String strM = c0Var.f72135a;
            if (strM.length() > 10 && !StringsKt.K(strM.substring(0, 10), " ", false)) {
                strM = defpackage.w.m(strM.substring(0, 10), " ", strM.substring(10));
            }
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            d1.a(dVar, "toing-dietary-icon", " ");
            dVar.c(" ");
            dVar.c(strM);
            androidx.compose.ui.text.h hVarJ = dVar.j();
            Map mapB = kotlin.collections.o0.b(new Pair("toing-dietary-icon", new b1(new androidx.compose.ui.text.e0(7, com.google.android.gms.dynamite.f.F0(4294967296L, f2), com.google.android.gms.dynamite.f.F0(4294967296L, f2)), androidx.compose.runtime.internal.g.d(1283928750, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.dish.first.compose.n0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((String) obj).getClass();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0), null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 * 0.1f, 1, n2.f3607c), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var))));
            androidx.compose.ui.q qVarI = n2.i(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f, 8.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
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
            com.facebook.internal.x.d(null, hVarJ, textStyleV2, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 2, null, 2, false, null, mapB, false, i0Var, 1600512, 1441);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o0(c0Var, i2, 0);
        }
    }
}
