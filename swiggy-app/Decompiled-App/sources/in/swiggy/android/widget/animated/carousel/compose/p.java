package in.swiggy.android.widget.animated.carousel.compose;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.pager.b0;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.search.result.overlays.y;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {
    public static final void a(final in.swiggy.android.widget.animated.carousel.compose.kit.n nVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        Object obj;
        final com.google.android.exoplayer2.r rVar;
        final h1 h1Var;
        boolean z;
        HashMap map;
        final HashMap map2;
        nVar.getClass();
        ArrayList arrayList = nVar.f68913g;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(22772546);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(nVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            String str = nVar.f68909c;
            if (arrayList.isEmpty()) {
                y1 y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new e0(nVar, function1, i2);
                    return;
                }
                return;
            }
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var2.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            y2 y2Var = (y2) i0Var2.k(d0.f69864a);
            final y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(nVar.A, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            final y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(nVar.B, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(nVar.C, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            final h1 h1Var2 = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                i0Var2.t0(objU2);
            }
            h1 h1Var3 = (h1) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU3);
            }
            final g1 g1Var = (g1) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var2.t0(objU4);
            }
            h1 h1Var4 = (h1) objU4;
            boolean zG = i0Var2.g(context);
            Object objU5 = i0Var2.U();
            if (zG || objU5 == w0Var) {
                objU5 = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
                i0Var2.t0(objU5);
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = com.airbnb.lottie.compose.a.c(accessibilityManager != null && accessibilityManager.isEnabled(), i0Var2);
            }
            h1 h1Var5 = (h1) objU6;
            boolean zG2 = i0Var2.g(str);
            Object objU7 = i0Var2.U();
            if (zG2 || objU7 == w0Var) {
                objU7 = new HashMap();
                i0Var2.t0(objU7);
            }
            HashMap map3 = (HashMap) objU7;
            boolean zG3 = i0Var2.g(str);
            Object objU8 = i0Var2.U();
            if (zG3 || objU8 == w0Var) {
                objU8 = new HashMap();
                i0Var2.t0(objU8);
            }
            HashMap map4 = (HashMap) objU8;
            boolean zG4 = i0Var2.g(context);
            Object objU9 = i0Var2.U();
            if (zG4 || objU9 == w0Var) {
                com.google.android.exoplayer2.e0 e0VarA = new com.google.android.exoplayer2.q(context).a();
                e0VarA.f0(1);
                e0VarA.j();
                i0Var2.t0(e0VarA);
                obj = e0VarA;
            } else {
                obj = objU9;
            }
            com.google.android.exoplayer2.r rVar2 = (com.google.android.exoplayer2.r) obj;
            rVar2.getClass();
            h1 h1VarW = t.w(function1, i0Var2);
            s2 s2Var = (s2) g1Var;
            Object objW = CollectionsKt.W(s2Var.i(), arrayList);
            in.swiggy.android.widget.animated.carousel.compose.kit.l lVar = objW instanceof in.swiggy.android.widget.animated.carousel.compose.kit.l ? (in.swiggy.android.widget.animated.carousel.compose.kit.l) objW : null;
            String str2 = lVar != null ? lVar.f68908a.f68883c : null;
            if (str2 == null) {
                str2 = "";
            }
            h1 h1VarW2 = t.w(str2, i0Var2);
            boolean z2 = ((Boolean) h1Var2.getValue()).booleanValue() && ((Boolean) h1Var3.getValue()).booleanValue() && ((Boolean) y2Var.getValue()).booleanValue() && !((Boolean) y2VarCollectAsStateWithLifecycle3.getValue()).booleanValue() && !((Boolean) h1Var5.getValue()).booleanValue();
            h1 h1VarW3 = t.w(Boolean.valueOf(z2), i0Var2);
            h1 h1VarW4 = t.w(Integer.valueOf(s2Var.i()), i0Var2);
            boolean zI = i0Var2.i(lifecycleOwner);
            Object objU10 = i0Var2.U();
            if (zI || objU10 == w0Var) {
                objU10 = new g(lifecycleOwner, h1Var3, 0);
                i0Var2.t0(objU10);
            }
            androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU10, i0Var2);
            boolean zI2 = i0Var2.i(accessibilityManager);
            Object objU11 = i0Var2.U();
            if (zI2 || objU11 == w0Var) {
                objU11 = new y(accessibilityManager, h1Var5, 2);
                i0Var2.t0(objU11);
            }
            androidx.compose.runtime.j.e(accessibilityManager, (Function1) objU11, i0Var2);
            boolean zG5 = i0Var2.g(h1VarW) | i0Var2.g(h1VarW2) | i0Var2.g(h1VarW3) | i0Var2.i(rVar2);
            Object objU12 = i0Var2.U();
            if (zG5 || objU12 == w0Var) {
                objU12 = new androidx.activity.compose.c((Object) rVar2, h1Var4, (Object) h1VarW, (Object) h1VarW2, (Object) h1VarW3, 13);
                rVar = rVar2;
                h1Var4 = h1Var4;
                h1Var = h1VarW;
                i0Var2.t0(objU12);
            } else {
                rVar = rVar2;
                h1Var = h1VarW;
            }
            androidx.compose.runtime.j.e(rVar, (Function1) objU12, i0Var2);
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zG6 = i0Var2.g(str2) | i0Var2.i(rVar) | i0Var2.h(z2);
            Object objU13 = i0Var2.U();
            if (zG6 || objU13 == w0Var) {
                boolean z3 = z2;
                objU13 = new AnimatedCarouselRendererKt$AnimatedCarousel$5$1(str2, rVar, z3, h1Var4, null);
                z = z3;
                i0Var2.t0(objU13);
            } else {
                z = z2;
            }
            androidx.compose.runtime.j.i(str2, boolValueOf, (Function2) objU13, i0Var2);
            Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
            bool.getClass();
            boolean zI3 = i0Var2.i(rVar) | i0Var2.g(y2VarCollectAsStateWithLifecycle);
            Object objU14 = i0Var2.U();
            if (zI3 || objU14 == w0Var) {
                objU14 = new AnimatedCarouselRendererKt$AnimatedCarousel$6$1(rVar, y2VarCollectAsStateWithLifecycle, null);
                i0Var2.t0(objU14);
            }
            androidx.compose.runtime.j.g(i0Var2, bool, (Function2) objU14);
            Integer numValueOf = Integer.valueOf(s2Var.i());
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zH = i0Var2.h(z) | i0Var2.g(h1VarW4) | i0Var2.i(map3) | i0Var2.i(rVar) | i0Var2.i(map4);
            Object objU15 = i0Var2.U();
            if (zH || objU15 == w0Var) {
                map = map3;
                objU15 = new AnimatedCarouselRendererKt$AnimatedCarousel$7$1(z, map, rVar, g1Var, h1VarW4, map4, null);
                map2 = map4;
                i0Var2.t0(objU15);
            } else {
                map2 = map4;
                map = map3;
            }
            androidx.compose.runtime.j.i(numValueOf, boolValueOf2, (Function2) objU15, i0Var2);
            i0 i0Var3 = i0Var2;
            final HashMap map5 = map;
            final h1 h1Var6 = h1Var4;
            final boolean z4 = z;
            com.facebook.appevents.internal.e.e(nVar.z, androidx.compose.runtime.internal.g.d(221682167, new Function2() { // from class: in.swiggy.android.widget.animated.carousel.compose.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    long jA;
                    Function2 function2;
                    Function2 function3;
                    w0 w0Var2;
                    Function1 function4;
                    Function2 function5;
                    Function2 function6;
                    Function0 function0;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                        in.swiggy.android.widget.animated.carousel.compose.kit.n nVar3 = nVar;
                        in.swiggy.android.widget.animated.carousel.compose.kit.p pVar = nVar3.f68916j;
                        androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, pVar.f68928a, pVar.b, pVar.f68929c, pVar.f68930d);
                        if (nVar3.z == ThemeColorMode.GourmetDark) {
                            i0Var4.j0(-1711783746);
                            i0Var4.s(false);
                            jA = in.swiggy.android.dls.compose.theme.a.x0;
                        } else {
                            i0Var4.j0(-1711782712);
                            i0Var4.j0(468356887);
                            jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        }
                        androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarN, jA, androidx.compose.ui.graphics.i0.b);
                        Object objU16 = i0Var4.U();
                        h1 h1Var7 = h1Var2;
                        w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (objU16 == w0Var3) {
                            objU16 = new f(h1Var7, 3);
                            i0Var4.t0(objU16);
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.layout.i0.h(qVarD, 0L, 0.5f, (Function1) objU16, 5);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarH);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function7 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function7);
                        } else {
                            i0Var4.w0();
                        }
                        Function2 function8 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, function8);
                        Function2 function9 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var4, kVarM, function9);
                        Integer numValueOf2 = Integer.valueOf(iHashCode);
                        Function2 function10 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var4, numValueOf2, function10);
                        Function1 function11 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var4, function11);
                        Function2 function12 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var4, qVarD2, function12);
                        String str3 = nVar3.f68912f;
                        if (str3 == null) {
                            i0Var4.j0(-119972655);
                            i0Var4.s(false);
                            w0Var2 = w0Var3;
                            function2 = function9;
                            function4 = function11;
                            function5 = function10;
                            function0 = function7;
                            function6 = function8;
                            function3 = function12;
                        } else {
                            i0Var4.j0(-119972654);
                            function2 = function9;
                            function3 = function12;
                            w0Var2 = w0Var3;
                            function4 = function11;
                            function5 = function10;
                            function6 = function8;
                            function0 = function7;
                            coil.compose.l.a(str3, null, n2.e(nVar2, 1.0f), null, null, androidx.compose.ui.layout.o.f7681d, null, i0Var4, 1573296, 952);
                            i0Var4.s(false);
                        }
                        androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                        in.swiggy.android.widget.animated.carousel.compose.kit.p pVar2 = nVar3.f68915i;
                        androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(qVarE2, pVar2.f68928a, pVar2.b, pVar2.f68929c, pVar2.f68930d);
                        a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
                        int iHashCode2 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarN2);
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function0);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, a0VarA, function6);
                        androidx.compose.runtime.j.r(i0Var4, kVarM2, function2);
                        androidx.activity.a.u(iHashCode2, i0Var4, function5, i0Var4, function4);
                        androidx.compose.runtime.j.r(i0Var4, qVarD3, function3);
                        p.c(nVar3, i0Var4, 0);
                        Map map6 = (Map) y2VarCollectAsStateWithLifecycle2.getValue();
                        boolean zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) h1Var6.getValue()).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) h1Var7.getValue()).booleanValue();
                        Object objU17 = i0Var4.U();
                        if (objU17 == w0Var2) {
                            objU17 = new f(g1Var, 4);
                            i0Var4.t0(objU17);
                        }
                        p.d(nVar3, map6, zBooleanValue, z4, zBooleanValue2, rVar, zBooleanValue3, map5, map2, (Function1) objU17, (Function1) h1Var.getValue(), i0Var4, 805306368);
                        i0Var4.s(true);
                        i0Var4.s(true);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var3), i0Var3, 48);
            qVar2 = androidx.compose.ui.n.b;
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            qVar2 = qVar;
            i0Var = i0Var4;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new je(nVar, function1, qVar2, i2, 12);
        }
    }

    public static final void b(final in.swiggy.android.widget.animated.carousel.compose.kit.a aVar, final int i2, final ThemeColorMode themeColorMode, final boolean z, final boolean z2, final boolean z3, final boolean z4, final com.google.android.exoplayer2.r rVar, final float f2, final int i3, final Function1 function1, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i4) {
        i0 i0Var;
        i0 i0Var2;
        boolean z5;
        boolean z6;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(862295088);
        int i5 = i4 | (i0Var3.g(aVar) ? 4 : 2) | (i0Var3.e(i2) ? 32 : 16) | (i0Var3.e(themeColorMode.ordinal()) ? 256 : 128) | (i0Var3.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.h(z2) ? 16384 : 8192) | (i0Var3.h(z3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.h(z4) ? 1048576 : 524288) | (i0Var3.i(rVar) ? 8388608 : 4194304) | (i0Var3.d(f2) ? 67108864 : 33554432) | (i0Var3.e(i3) ? 536870912 : 268435456);
        int i6 = (i0Var3.i(function1) ? 4 : 2) | (i0Var3.g(qVar) ? 32 : 16);
        if (i0Var3.Z(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 19) == 18) ? false : true)) {
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(f2, qVar, i0Var3, 468356887);
            w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            boolean z7 = (i5 & 14) == 4;
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z7 || objU == w0Var) {
                objU = new f(aVar, 1);
                i0Var2 = i0Var3;
                i0Var2.t0(objU);
            } else {
                i0Var2 = i0Var3;
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarB);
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
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (!z2 || StringsKt.T(aVar.f68883c)) {
                z5 = false;
                i0Var2.j0(-917951368);
            } else {
                i0Var2.j0(-890119847);
                k0 k0Var = n2.f3607c;
                boolean zI = i0Var2.i(rVar);
                Object objU2 = i0Var2.U();
                if (zI || objU2 == w0Var) {
                    z5 = false;
                    objU2 = new h(rVar, 0);
                    i0Var2.t0(objU2);
                } else {
                    z5 = false;
                }
                f2.b(k0Var, z5, (Function1) objU2, i0Var2, 6);
            }
            i0Var2.s(z5);
            androidx.compose.animation.o.d((z2 && z3 && z4) ? false : true, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-413705070, new i(aVar, 0), i0Var2), i0Var2, 200064, 18);
            e(r.bg_animated_carousel_bytes_bottom_gradient, 48, i0Var2, n2.f3607c);
            boolean z8 = aVar.f68893m;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z8) {
                i0Var2.j0(-889143316);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(r.ic_animated_carousel_ai_video_tag, i0Var2, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, s.animated_carousel_ai_video), androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), 16.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
                z6 = false;
            } else {
                z6 = false;
                i0Var2.j0(-917951368);
            }
            i0Var2.s(z6);
            in.swiggy.android.dls.icon.compose.b bVar = z ? new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_unmute_24dp) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_mute_24dp);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, z ? s.animated_carousel_unmute_video : s.animated_carousel_mute_video);
            IconColor iconColor = IconColor.TEXT_COLOR_LOW_EMPHASIS;
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.k.k(wVar2.a(nVar, androidx.compose.ui.b.f6880c), 16.0f), 24.0f);
            boolean z9 = ((i6 & 14) == 4) | ((1879048192 & i5) == 536870912);
            Object objU3 = i0Var2.U();
            if (z9 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.composer.common.c0(i3, 4, function1);
                i0Var2.t0(objU3);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, strA, in.swiggy.android.widget.compose.kit.e.c(qVarO, (Function0) objU3), iconColor, false, i0Var2, 3072, 16);
            i0 i0Var4 = i0Var2;
            f(aVar, i2, themeColorMode, i3, function1, wVar2.a(nVar, androidx.compose.ui.b.f6885h), i0Var4, ((i5 >> 18) & 7168) | (i5 & 1022) | ((i6 << 12) & 57344));
            i0Var = i0Var4;
            i0Var.s(true);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2, themeColorMode, z, z2, z3, z4, rVar, f2, i3, function1, qVar, i4) { // from class: in.swiggy.android.widget.animated.carousel.compose.j
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ ThemeColorMode f68862c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f68863d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f68864e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f68865f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f68866g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ com.google.android.exoplayer2.r f68867h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ float f68868i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f68869j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function1 f68870k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f68871l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    p.b(this.f68861a, this.b, this.f68862c, this.f68863d, this.f68864e, this.f68865f, this.f68866g, this.f68867h, this.f68868i, this.f68869j, this.f68870k, this.f68871l, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final in.swiggy.android.widget.animated.carousel.compose.kit.n nVar, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        String str;
        androidx.compose.ui.n nVar2;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1740321667);
        int i4 = (i0Var.g(nVar) ? 4 : 2) | i2;
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            String str2 = nVar.f68910d;
            String str3 = nVar.f68911e;
            if (StringsKt.T(str2) && StringsKt.T(str3)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(nVar, i2, i5) { // from class: in.swiggy.android.widget.animated.carousel.compose.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f68790a;
                        public final /* synthetic */ in.swiggy.android.widget.animated.carousel.compose.kit.n b;

                        {
                            this.f68790a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f68790a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    p.c(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    p.c(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar3, "header"), 1.0f);
            in.swiggy.android.widget.animated.carousel.compose.kit.p pVar = nVar.f68914h;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, pVar.f68928a, pVar.b, pVar.f68929c, pVar.f68930d);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            if (StringsKt.T(nVar.f68910d)) {
                str = str3;
                nVar2 = nVar3;
                z = false;
                i0Var.j0(2009684437);
            } else {
                i0Var.j0(2026656348);
                str = str3;
                z = false;
                nVar2 = nVar3;
                x.g(nVar.f68910d, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar3, "header_title"), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            }
            i0Var.s(z);
            if (StringsKt.T(str)) {
                i0Var.j0(2009684437);
            } else {
                i0Var.j0(2027154518);
                x.g(nVar.f68911e, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar2, "header_sub_title"), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            }
            i0Var.s(z);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(nVar, i2, i3) { // from class: in.swiggy.android.widget.animated.carousel.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f68790a;
                public final /* synthetic */ in.swiggy.android.widget.animated.carousel.compose.kit.n b;

                {
                    this.f68790a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f68790a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            p.c(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            p.c(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.animated.carousel.compose.kit.n nVar, final Map map, final boolean z, final boolean z2, final boolean z3, final com.google.android.exoplayer2.r rVar, final boolean z4, final HashMap map2, final HashMap map3, final Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var;
        w0 w0Var;
        boolean z5;
        androidx.compose.foundation.pager.c cVar;
        int i3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1618982744);
        int i4 = i2 | (i0Var2.g(nVar) ? 4 : 2) | (i0Var2.i(map) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z3) ? 16384 : 8192) | (i0Var2.i(rVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.h(z4) ? 1048576 : 524288) | (i0Var2.i(map2) ? 8388608 : 4194304) | (i0Var2.i(map3) ? 67108864 : 33554432);
        char c2 = i0Var2.i(function2) ? (char) 4 : (char) 2;
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            ArrayList arrayList = nVar.f68913g;
            String str = nVar.f68909c;
            int size = arrayList.size();
            boolean z6 = size > 1;
            int i5 = z6 ? Integer.MAX_VALUE : size;
            boolean zE = i0Var2.e(size);
            Object objU = i0Var2.U();
            boolean z7 = z6;
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var2) {
                objU = Integer.valueOf(!z7 ? 0 : 1073741823 - (1073741823 % size));
                i0Var2.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            boolean zE2 = i0Var2.e(i5);
            Object objU2 = i0Var2.U();
            if (zE2 || objU2 == w0Var2) {
                objU2 = new com.moengage.richnotification.internal.j(i5, 6);
                i0Var2.t0(objU2);
            }
            androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(iIntValue, (Function0) objU2, i0Var2, 0, 2);
            h1 h1VarA = androidx.compose.foundation.interaction.e.a(cVarB.p, i0Var2);
            boolean zG = i0Var2.g(str);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var2) {
                objU3 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU3);
            }
            g1 g1Var = (g1) objU3;
            boolean zG2 = i0Var2.g(str);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var2) {
                objU4 = t.p(null);
                i0Var2.t0(objU4);
            }
            h1 h1Var = (h1) objU4;
            boolean zG3 = i0Var2.g(str);
            Object objU5 = i0Var2.U();
            if (zG3 || objU5 == w0Var2) {
                objU5 = t.p(null);
                i0Var2.t0(objU5);
            }
            h1 h1Var2 = (h1) objU5;
            y2 y2Var = (y2) i0Var2.k(d0.f69864a);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zG4 = i0Var2.g(context);
            Object objU6 = i0Var2.U();
            if (zG4 || objU6 == w0Var2) {
                objU6 = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
                i0Var2.t0(objU6);
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) objU6;
            Integer numValueOf = Integer.valueOf(size);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zG5 = i0Var2.g(cVarB) | ((i4 & 3670016) == 1048576) | i0Var2.g(y2Var) | i0Var2.e(size) | i0Var2.g(h1Var) | i0Var2.g(h1Var2) | i0Var2.i(view) | ((c2 & 14) == 4) | i0Var2.i(map2) | i0Var2.i(map3);
            Object objU7 = i0Var2.U();
            if (zG5 || objU7 == w0Var2) {
                w0Var = w0Var2;
                z5 = true;
                cVar = cVarB;
                AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1 animatedCarouselRendererKt$AnimatedCarouselPager$1$1 = new AnimatedCarouselRendererKt$AnimatedCarouselPager$1$1(cVar, z4, y2Var, size, function1, view, function2, map2, map3, h1Var, h1Var2, null);
                i3 = size;
                i0Var2.t0(animatedCarouselRendererKt$AnimatedCarouselPager$1$1);
                objU7 = animatedCarouselRendererKt$AnimatedCarouselPager$1$1;
            } else {
                w0Var = w0Var2;
                cVar = cVarB;
                z5 = true;
                i3 = size;
            }
            androidx.compose.runtime.j.h(cVar, numValueOf, boolValueOf, (Function2) objU7, i0Var2);
            Boolean bool = (Boolean) h1VarA.getValue();
            bool.getClass();
            boolean zG6 = i0Var2.g(h1VarA) | i0Var2.g(g1Var);
            Object objU8 = i0Var2.U();
            w0 w0Var3 = w0Var;
            if (zG6 || objU8 == w0Var3) {
                objU8 = new AnimatedCarouselRendererKt$AnimatedCarouselPager$2$1(h1VarA, g1Var, null);
                i0Var2.t0(objU8);
            }
            androidx.compose.runtime.j.g(i0Var2, bool, (Function2) objU8);
            int i6 = nVar.w;
            int i7 = i6 > 0 ? i6 * i3 : Integer.MAX_VALUE;
            Boolean boolValueOf2 = Boolean.valueOf(nVar.s);
            Boolean boolValueOf3 = Boolean.valueOf(z2);
            Boolean bool2 = (Boolean) h1VarA.getValue();
            bool2.getClass();
            Object[] objArr = {str, boolValueOf2, boolValueOf3, bool2, Integer.valueOf(i7)};
            boolean z8 = (i4 & 14) == 4 ? z5 : false;
            if ((i4 & 7168) != 2048) {
                z5 = false;
            }
            boolean zG7 = z8 | z5 | i0Var2.g(h1VarA) | i0Var2.h(z7) | i0Var2.i(accessibilityManager) | i0Var2.g(g1Var) | i0Var2.g(cVar) | i0Var2.e(i7);
            Object objU9 = i0Var2.U();
            if (zG7 || objU9 == w0Var3) {
                androidx.compose.foundation.pager.c cVar2 = cVar;
                AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1 animatedCarouselRendererKt$AnimatedCarouselPager$3$1 = new AnimatedCarouselRendererKt$AnimatedCarouselPager$3$1(nVar, z2, z7, accessibilityManager, cVar2, i7, h1VarA, g1Var, null);
                cVar = cVar2;
                i0Var2.t0(animatedCarouselRendererKt$AnimatedCarouselPager$3$1);
                objU9 = animatedCarouselRendererKt$AnimatedCarouselPager$3$1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU9, i0Var2);
            final androidx.compose.foundation.pager.c cVar3 = cVar;
            final androidx.compose.foundation.gestures.snapping.f fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(cVar3, new b0(), androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.b, 2), i0Var2, 24576, 4);
            final androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            final int i8 = i3;
            z2.a(n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(792190846, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.animated.carousel.compose.b
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        float fD = yVar.d();
                        final in.swiggy.android.widget.animated.carousel.compose.kit.n nVar2 = nVar;
                        float f2 = fD * nVar2.f68918l;
                        float f3 = nVar2.r;
                        float f4 = nVar2.q;
                        float f5 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g((((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - f3))).f8729a - f2) - f4))).f8729a;
                        androidx.compose.ui.unit.d dVar2 = dVar;
                        final float fV0 = dVar2.v0(f2);
                        final float fV1 = dVar2.v0(-20.0f);
                        a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, nVar3);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function0);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.foundation.pager.k kVar = new androidx.compose.foundation.pager.k(f2);
                        c2 c2VarC = androidx.compose.foundation.layout.k.c(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                        androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar3, 1.0f), "view_pager"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, nVar2.o, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), f2 * nVar2.f68919m);
                        final int i9 = i8;
                        final androidx.compose.foundation.pager.c cVar4 = cVar3;
                        final Map map4 = map;
                        final boolean z9 = z;
                        final boolean z10 = z2;
                        final boolean z11 = z3;
                        final com.google.android.exoplayer2.r rVar2 = rVar;
                        final Function1 function3 = function2;
                        androidx.compose.foundation.pager.g.a(cVar4, qVarG, c2VarC, kVar, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, fVarZ, false, null, null, null, null, androidx.compose.runtime.internal.g.d(1880800565, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.animated.carousel.compose.d
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                                final q qVar;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj6;
                                ((Integer) obj7).getClass();
                                ((androidx.compose.foundation.pager.a0) obj4).getClass();
                                int i10 = i9;
                                int i11 = ((iIntValue3 % i10) + i10) % i10;
                                in.swiggy.android.widget.animated.carousel.compose.kit.n nVar4 = nVar2;
                                in.swiggy.android.widget.animated.carousel.compose.kit.m mVar4 = (in.swiggy.android.widget.animated.carousel.compose.kit.m) nVar4.f68913g.get(i11);
                                androidx.compose.foundation.pager.c cVar5 = cVar4;
                                float fD2 = (iIntValue3 - cVar5.f4370d.d()) - cVar5.k();
                                if (nVar4.x) {
                                    float f6 = fV1;
                                    if (fD2 <= -1.0f) {
                                        qVar = new q(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -Math.abs(fD2), 14);
                                    } else if (fD2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        float f7 = fD2 + 1.0f;
                                        qVar = new q((1.0f - f7) * f6, kotlin.ranges.r.c(f7 + 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), Math.abs(fD2), 6);
                                    } else if (fD2 <= 2.0f) {
                                        float f8 = ((-0.14f) * fD2) + 1.0f;
                                        float fA = fD2 <= 1.0f ? f8 : a1.a(fD2, 1.0f, (((-0.11f) * fD2) + 1.0f) - f8, f8);
                                        float fA2 = fD2 > 1.0f ? a1.a(fD2, 1.0f, -0.01999998f, 1.15f) : 1.15f;
                                        float fA3 = ((-0.2f) * fD2) + 1.0f;
                                        if (fD2 > 1.0f) {
                                            fA3 = a1.a(fD2, 1.0f, (((-0.35f) * fD2) + 1.0f) - fA3, fA3);
                                        }
                                        qVar = new q((-(fV0 / fA2)) * fD2, f8, fA, kotlin.ranges.r.c(fA3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), -Math.abs(fD2));
                                    } else {
                                        qVar = new q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -Math.abs(fD2), 15);
                                    }
                                } else {
                                    qVar = new q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 31);
                                }
                                boolean z12 = mVar4 instanceof in.swiggy.android.widget.animated.carousel.compose.kit.l;
                                Function1 function4 = function3;
                                w0 w0Var4 = androidx.compose.runtime.l.f6605a;
                                char c3 = 1;
                                final int i12 = 0;
                                float f9 = qVar.f68949e;
                                if (z12) {
                                    i0 i0Var4 = (i0) mVar3;
                                    i0Var4.j0(-731864256);
                                    in.swiggy.android.widget.animated.carousel.compose.kit.a aVar = ((in.swiggy.android.widget.animated.carousel.compose.kit.l) mVar4).f68908a;
                                    Integer num = (Integer) map4.get(aVar.f68882a);
                                    int iIntValue4 = num != null ? num.intValue() : 0;
                                    ThemeColorMode themeColorMode = nVar4.F;
                                    boolean z13 = i11 == ((cVar5.q() % i10) + i10) % i10;
                                    float f10 = nVar4.n;
                                    androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.f3607c, f9);
                                    boolean zG8 = i0Var4.g(qVar);
                                    Object objU10 = i0Var4.U();
                                    if (zG8 || objU10 == w0Var4) {
                                        objU10 = new Function1() { // from class: in.swiggy.android.widget.animated.carousel.compose.e
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj8) {
                                                int i13 = i12;
                                                q qVar2 = qVar;
                                                androidx.compose.ui.graphics.w0 w0Var5 = (androidx.compose.ui.graphics.w0) obj8;
                                                w0Var5.getClass();
                                                switch (i13) {
                                                    case 0:
                                                        w0Var5.F(qVar2.f68946a);
                                                        w0Var5.o(qVar2.b);
                                                        w0Var5.t(qVar2.f68947c);
                                                        w0Var5.b(qVar2.f68948d);
                                                        break;
                                                    default:
                                                        w0Var5.F(qVar2.f68946a);
                                                        w0Var5.o(qVar2.b);
                                                        w0Var5.t(qVar2.f68947c);
                                                        w0Var5.b(qVar2.f68948d);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU10);
                                    }
                                    p.b(aVar, iIntValue4, themeColorMode, z9, z13, z10, z11, rVar2, f10, i11, function4, androidx.compose.ui.graphics.i0.h(qVarL, (Function1) objU10), i0Var4, 0);
                                    i0Var4.s(false);
                                } else {
                                    if (!(mVar4 instanceof in.swiggy.android.widget.animated.carousel.compose.kit.k)) {
                                        throw defpackage.w.y(-731865963, (i0) mVar3, false);
                                    }
                                    i0 i0Var5 = (i0) mVar3;
                                    i0Var5.j0(-1211802874);
                                    in.swiggy.android.widget.animated.carousel.compose.kit.k kVar2 = (in.swiggy.android.widget.animated.carousel.compose.kit.k) mVar4;
                                    in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar = kVar2.f68907a;
                                    androidx.compose.ui.q qVarL2 = com.facebook.appevents.codeless.i.L(n2.f3607c, f9);
                                    boolean zG9 = i0Var5.g(qVar);
                                    Object objU11 = i0Var5.U();
                                    if (zG9 || objU11 == w0Var4) {
                                        final char c4 = c3 == true ? 1 : 0;
                                        objU11 = new Function1() { // from class: in.swiggy.android.widget.animated.carousel.compose.e
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj8) {
                                                int i13 = c4;
                                                q qVar2 = qVar;
                                                androidx.compose.ui.graphics.w0 w0Var5 = (androidx.compose.ui.graphics.w0) obj8;
                                                w0Var5.getClass();
                                                switch (i13) {
                                                    case 0:
                                                        w0Var5.F(qVar2.f68946a);
                                                        w0Var5.o(qVar2.b);
                                                        w0Var5.t(qVar2.f68947c);
                                                        w0Var5.b(qVar2.f68948d);
                                                        break;
                                                    default:
                                                        w0Var5.F(qVar2.f68946a);
                                                        w0Var5.o(qVar2.b);
                                                        w0Var5.t(qVar2.f68947c);
                                                        w0Var5.b(qVar2.f68948d);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var5.t0(objU11);
                                    }
                                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarL2, (Function1) objU11);
                                    boolean zG10 = i0Var5.g(mVar4);
                                    Object objU12 = i0Var5.U();
                                    if (zG10 || objU12 == w0Var4) {
                                        objU12 = new f(kVar2, 0);
                                        i0Var5.t0(objU12);
                                    }
                                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU12);
                                    boolean zG11 = i0Var5.g(function4) | i0Var5.e(i11);
                                    Object objU13 = i0Var5.U();
                                    if (zG11 || objU13 == w0Var4) {
                                        objU13 = new in.swiggy.android.composer.common.c0(i11, 3, function4);
                                        i0Var5.t0(objU13);
                                    }
                                    in.swiggy.android.widget.dynamic.widget.compose.g.a(eVar, qVarB, (Function0) objU13, i0Var5, 0);
                                    i0Var5.s(false);
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var3), i0Var3, 221184, 16192);
                        in.swiggy.android.widget.animated.carousel.compose.kit.o oVar = nVar2.y;
                        if (oVar == null) {
                            i0Var3.j0(2144795722);
                        } else {
                            i0Var3.j0(2144795723);
                            int iQ = ((cVar4.q() % i9) + i9) % i9;
                            int i10 = oVar.f68923e;
                            float f6 = oVar.f68922d;
                            boolean z12 = oVar.f68924f;
                            String str2 = oVar.f68927i;
                            float f7 = oVar.f68920a;
                            String str3 = oVar.f68925g;
                            in.swiggy.android.widget.grid.compose.a aVar = new in.swiggy.android.widget.grid.compose.a(f7, p.g(1.0f, str3), str3, str3);
                            float f8 = oVar.b;
                            String str4 = oVar.f68926h;
                            in.swiggy.android.widget.grid.compose.b bVar = new in.swiggy.android.widget.grid.compose.b(i9, i10, f6, z12, 10.0f, str2, aVar, new in.swiggy.android.widget.grid.compose.a(f8, p.g(0.5f, str4), str4, str4), new in.swiggy.android.widget.grid.compose.a(oVar.f68921c, p.g(0.15f, str4), str4, str4), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(new b1(androidx.compose.ui.b.n), "rx_dots");
                            in.swiggy.android.widget.animated.carousel.compose.kit.p pVar = nVar2.f68917k;
                            in.swiggy.android.widget.grid.compose.f.a(iQ, bVar, androidx.compose.foundation.layout.k.n(qVarJ, pVar.f68928a, pVar.b, pVar.f68929c, pVar.f68930d), i0Var3, 64, 0);
                        }
                        i0Var3.s(false);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, 3078, 6);
            i0Var = i0Var2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(map, z, z2, z3, rVar, z4, map2, map3, function1, function2, i2) { // from class: in.swiggy.android.widget.animated.carousel.compose.c
                public final /* synthetic */ Map b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f68802c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f68803d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f68804e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ com.google.android.exoplayer2.r f68805f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f68806g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ HashMap f68807h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ HashMap f68808i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function1 f68809j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function1 f68810k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(805306369);
                    p.d(this.f68801a, this.b, this.f68802c, this.f68803d, this.f68804e, this.f68805f, this.f68806g, this.f68807h, this.f68808i, this.f68809j, this.f68810k, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1773328224);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context) | ((i4 & 14) == 4);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                Drawable drawable = context.getDrawable(i2);
                if (drawable == null) {
                    com.google.gson.internal.c.t("Required value was null.");
                    return;
                } else {
                    objU = drawable.mutate();
                    i0Var.t0(objU);
                }
            }
            Drawable drawable2 = (Drawable) objU;
            drawable2.getClass();
            boolean zI = i0Var.i(drawable2);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new f(drawable2, 2);
                i0Var.t0(objU2);
            }
            f2.c(qVar, (Function1) objU2, i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(i2, qVar, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:111:0x0401  */
    /* JADX WARN: Code duplicated, block: B:114:0x0491  */
    /* JADX WARN: Code duplicated, block: B:115:0x0497  */
    /* JADX WARN: Code duplicated, block: B:118:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:121:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:122:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:131:0x050e  */
    /* JADX WARN: Code duplicated, block: B:133:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:136:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x0602  */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x05c7, please report this as an issue */
    public static final void f(in.swiggy.android.widget.animated.carousel.compose.kit.a aVar, int i2, ThemeColorMode themeColorMode, int i3, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i4) {
        in.swiggy.android.widget.animated.carousel.compose.kit.a aVar2;
        int i5;
        Function2 function2;
        Function0 function0;
        Function1 function3;
        androidx.compose.foundation.layout.d dVar;
        androidx.compose.ui.n nVar;
        int i6;
        boolean z;
        Function1 function4;
        String str;
        boolean z2;
        int i7;
        w0 w0Var;
        int i8;
        Function1 function5;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objU;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objU2;
        TextStyleV2 textStyleV3;
        TextColor textColor2;
        boolean z9;
        boolean z10;
        Function1 function6 = function1;
        String str2 = aVar.f68887g;
        String str3 = aVar.f68888h;
        boolean z11 = aVar.f68890j;
        String str4 = aVar.f68891k;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1050584916);
        int i9 = (i0Var.g(aVar) ? 4 : 2) | i4 | (i0Var.e(i2) ? 32 : 16) | (i0Var.e(themeColorMode.ordinal()) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i9 |= i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i9 |= i0Var.i(function6) ? 16384 : 8192;
        }
        int i10 = i9 | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i10 & 1, (74899 & i10) != 74898)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(qVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 16.0f, 2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function12);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6889l;
            androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar3, fVar2, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function8);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
            androidx.activity.a.u(iHashCode2, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(j2.a(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            a0 a0VarA2 = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function8);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function9);
            androidx.activity.a.u(iHashCode3, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function12);
            if (StringsKt.T(str4)) {
                function2 = function10;
                function0 = function7;
                function3 = function11;
                dVar = dVar2;
                nVar = nVar2;
                i6 = i10;
                z = false;
                i0Var.j0(1307494590);
            } else {
                i0Var.j0(1338212211);
                i2 i2VarA2 = g2.a(fVar3, fVar, i0Var, 48);
                function2 = function10;
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function8);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function9);
                androidx.activity.a.u(iHashCode4, i0Var, function2, i0Var, function11);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function12);
                function3 = function11;
                function0 = function7;
                dVar = dVar2;
                i6 = i10;
                nVar = nVar2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(r.animated_carousel_discount_badge, i0Var, 0), null, n2.o(nVar2, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                x.g(str4, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_SWIGGY_ONE, j2.a(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                x0.u(i0Var, true, nVar, 4.0f, i0Var);
                z = false;
            }
            i0Var.s(z);
            androidx.compose.ui.text.d dVar3 = new androidx.compose.ui.text.d();
            d1.a(dVar3, "dietary-icon", "  ");
            dVar3.c(" ");
            dVar3.c(aVar.f68884d);
            androidx.compose.ui.text.h hVarJ = dVar3.j();
            Map mapB = o0.b(new Pair("dietary-icon", new androidx.compose.foundation.text.b1(new androidx.compose.ui.text.e0(7, com.google.android.gms.dynamite.f.o0(16), com.google.android.gms.dynamite.f.o0(16)), androidx.compose.runtime.internal.g.d(-1075402683, new i(aVar, 1), i0Var))));
            TextStyleV2 textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            int i11 = 57344 & i6;
            int i12 = i6 & 7168;
            boolean z12 = (i11 == 16384) | (i12 == 2048);
            Object objU3 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z12 || objU3 == w0Var2) {
                objU3 = new in.swiggy.android.composer.common.c0(i3, 5, function1);
                i0Var.t0(objU3);
            }
            aVar2 = aVar;
            i0 i0Var2 = i0Var;
            x.d(in.swiggy.android.widget.compose.kit.e.c(nVar, (Function0) objU3), hVarJ, textStyleV4, textColor3, 2, null, 2, false, null, mapB, false, i0Var2, 1600896, 1440);
            i0 i0Var3 = i0Var2;
            i0Var3.s(true);
            a0 a0VarA3 = z.a(dVar, androidx.compose.ui.b.n, i0Var3, 48);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, nVar);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA3, function8);
            androidx.compose.runtime.j.r(i0Var3, kVarM5, function9);
            Function1 function13 = function3;
            androidx.activity.a.u(iHashCode5, i0Var3, function2, i0Var3, function13);
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function12);
            if (z11) {
                i0Var3.j0(-1205882010);
                str = str3;
                function4 = function13;
                z2 = false;
                i7 = i11;
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var3, 25008, 384, 4072);
                i0Var3 = i0Var3;
            } else {
                function4 = function13;
                str = str3;
                z2 = false;
                i7 = i11;
                i0Var3.j0(-1239250379);
            }
            i0Var3.s(z2);
            if (z11) {
                str = aVar2.f68889i;
            }
            i0 i0Var4 = i0Var3;
            x.g(str, TextStyleV2.BODY1_NEUTRAL_MEDIUM, textColor3, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 25008, 0, 8168);
            boolean z13 = (i12 == 2048 ? true : z2) | (i7 == 16384 ? true : z2);
            Object objU4 = i0Var4.U();
            if (z13) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU4 != w0Var) {
                    i8 = i3;
                    function5 = function1;
                }
                Function0 function14 = (Function0) objU4;
                if (i7 == 16384) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i12 == 2048) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z5 = z3 | z4;
                objU = i0Var4.U();
                if (z5 || objU == w0Var) {
                    objU = new in.swiggy.android.composer.common.c0(i8, 7, function5);
                    i0Var4.t0(objU);
                }
                int i13 = 199680 | (i6 & 112);
                i5 = i3;
                in.swiggy.android.dls.compose.addbutton.n.b(new in.swiggy.android.dls.compose.addbutton.a(function14, (Function0) objU, null, null, 0, ItemEmphasis.LOW, themeColorMode, false, 16), i2, null, ItemButtonSize.SMALL, null, true, i0Var4, i13, 20);
                i0Var4.s(true);
                i0Var4.s(true);
                n1.a(i0Var4, n2.g(nVar, 12.0f));
                e(r.bg_animated_carousel_gradient_divider, 48, i0Var4, n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 96.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1.0f));
                n1.a(i0Var4, n2.g(nVar, 10.0f));
                i2 i2VarA3 = g2.a(fVar3, fVar, i0Var4, 48);
                int iHashCode6 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var4.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var4, nVar);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, i2VarA3, function8);
                androidx.compose.runtime.j.r(i0Var4, kVarM6, function9);
                androidx.activity.a.u(iHashCode6, i0Var4, function2, i0Var4, function4);
                androidx.compose.runtime.j.r(i0Var4, qVarD6, function12);
                String str5 = aVar2.f68885e;
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
                if (i7 == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i12 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7;
                objU2 = i0Var4.U();
                if (!z8 || objU2 == w0Var) {
                    function6 = function1;
                    objU2 = new in.swiggy.android.composer.common.c0(i5, 8, function6);
                    i0Var4.t0(objU2);
                } else {
                    function6 = function1;
                }
                x.g(str5, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.c(qVarA, (Function0) objU2), 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8096);
                i0Var = i0Var4;
                if (StringsKt.T(aVar2.f68886f)) {
                    textStyleV3 = textStyleV2;
                    textColor2 = textColor;
                    z9 = false;
                    i0Var.j0(-1214214241);
                } else {
                    x0.t(i0Var, -1178450595, nVar, 16.0f, i0Var);
                    androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 1.0f), 20.0f);
                    i0Var.j0(468356887);
                    androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (w) i0Var.k(z2Var), 0.8f, 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                    n1.a(i0Var, n2.s(nVar, 16.0f));
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(r.ic_animated_carousel_rating_star, i0Var, 0);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, s.animated_carousel_restaurant_rating);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.foundation.p.a(cVarA0, strA, n2.g(n2.s(nVar, 12.0f), 11.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.k(), 5), i0Var, 392, 56);
                    n1.a(i0Var, n2.s(nVar, 4.0f));
                    textStyleV3 = textStyleV2;
                    textColor2 = textColor;
                    x.g(aVar2.f68886f, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
                    i0Var = i0Var;
                    z9 = false;
                }
                i0Var.s(z9);
                if (StringsKt.T(str2)) {
                    z10 = false;
                    i0Var.j0(-1214214241);
                } else {
                    i0Var.j0(-1177345786);
                    i0 i0Var5 = i0Var;
                    x.g(" • " + str2, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var5, 25008, 0, 8168);
                    i0Var = i0Var5;
                    z10 = false;
                }
                i0Var.s(z10);
                i0Var.s(true);
                i0Var.s(true);
            }
            i8 = i3;
            function5 = function1;
            objU4 = new in.swiggy.android.composer.common.c0(i8, 6, function5);
            i0Var4.t0(objU4);
            Function0 function15 = (Function0) objU4;
            if (i7 == 16384) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i12 == 2048) {
                z4 = true;
            } else {
                z4 = z2;
            }
            z5 = z3 | z4;
            objU = i0Var4.U();
            if (z5) {
                objU = new in.swiggy.android.composer.common.c0(i8, 7, function5);
                i0Var4.t0(objU);
            } else {
                objU = new in.swiggy.android.composer.common.c0(i8, 7, function5);
                i0Var4.t0(objU);
            }
            int i14 = 199680 | (i6 & 112);
            i5 = i3;
            in.swiggy.android.dls.compose.addbutton.n.b(new in.swiggy.android.dls.compose.addbutton.a(function15, (Function0) objU, null, null, 0, ItemEmphasis.LOW, themeColorMode, false, 16), i2, null, ItemButtonSize.SMALL, null, true, i0Var4, i14, 20);
            i0Var4.s(true);
            i0Var4.s(true);
            n1.a(i0Var4, n2.g(nVar, 12.0f));
            e(r.bg_animated_carousel_gradient_divider, 48, i0Var4, n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 96.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1.0f));
            n1.a(i0Var4, n2.g(nVar, 10.0f));
            i2 i2VarA4 = g2.a(fVar3, fVar, i0Var4, 48);
            int iHashCode7 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var4.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var4, nVar);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA4, function8);
            androidx.compose.runtime.j.r(i0Var4, kVarM7, function9);
            androidx.activity.a.u(iHashCode7, i0Var4, function2, i0Var4, function4);
            androidx.compose.runtime.j.r(i0Var4, qVarD7, function12);
            String str6 = aVar2.f68885e;
            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            androidx.compose.ui.q qVarA2 = j2.a(nVar, 1.0f);
            if (i7 == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i12 == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7;
            objU2 = i0Var4.U();
            if (z8) {
                function6 = function1;
                objU2 = new in.swiggy.android.composer.common.c0(i5, 8, function6);
                i0Var4.t0(objU2);
            } else {
                function6 = function1;
                objU2 = new in.swiggy.android.composer.common.c0(i5, 8, function6);
                i0Var4.t0(objU2);
            }
            x.g(str6, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.c(qVarA2, (Function0) objU2), 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8096);
            i0Var = i0Var4;
            if (StringsKt.T(aVar2.f68886f)) {
                x0.t(i0Var, -1178450595, nVar, 16.0f, i0Var);
                androidx.compose.ui.q qVarG2 = n2.g(n2.s(nVar, 1.0f), 20.0f);
                i0Var.j0(468356887);
                androidx.compose.runtime.z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG2, com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (w) i0Var.k(z2Var2), 0.8f, 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                n1.a(i0Var, n2.s(nVar, 16.0f));
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(r.ic_animated_carousel_rating_star, i0Var, 0);
                String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, s.animated_carousel_restaurant_rating);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(z2Var2);
                i0Var.s(false);
                androidx.compose.foundation.p.a(cVarA1, strA2, n2.g(n2.s(nVar, 12.0f), 11.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar2.k(), 5), i0Var, 392, 56);
                n1.a(i0Var, n2.s(nVar, 4.0f));
                textStyleV3 = textStyleV2;
                textColor2 = textColor;
                x.g(aVar2.f68886f, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
                i0Var = i0Var;
                z9 = false;
            } else {
                textStyleV3 = textStyleV2;
                textColor2 = textColor;
                z9 = false;
                i0Var.j0(-1214214241);
            }
            i0Var.s(z9);
            if (StringsKt.T(str2)) {
                i0Var.j0(-1177345786);
                i0 i0Var6 = i0Var;
                x.g(" • " + str2, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var6, 25008, 0, 8168);
                i0Var = i0Var6;
                z10 = false;
            } else {
                z10 = false;
                i0Var.j0(-1214214241);
            }
            i0Var.s(z10);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            aVar2 = aVar;
            i5 = i3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.addbutton.q(aVar2, i2, themeColorMode, i5, function6, qVar, i4);
        }
    }

    public static final float g(float f2, String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Float.valueOf(Color.alpha(Color.parseColor(str)) / 255.0f);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object objValueOf = Float.valueOf(f2);
        if (failure instanceof Result.Failure) {
            failure = objValueOf;
        }
        return ((Number) failure).floatValue();
    }
}
