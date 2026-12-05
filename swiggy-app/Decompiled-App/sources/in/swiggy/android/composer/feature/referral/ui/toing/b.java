package in.swiggy.android.composer.feature.referral.ui.toing;

import android.view.View;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.material.y2;
import androidx.compose.material.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.referral.data.g1;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final void a(androidx.compose.ui.q qVar, g1 g1Var, androidx.compose.runtime.m mVar, int i2) {
        g1Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-64734101);
        int i3 = (i0Var.g(g1Var) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(g1Var.f38224a, TextStyleV2.HERO_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            com.facebook.internal.x.g(g1Var.b, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(qVar, g1Var, i2, 18);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.u uVar, androidx.compose.runtime.m mVar, int i2) {
        ArrayList arrayList = uVar.f38283a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1958617574);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.i(uVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarE = n1.e(qVar, IntrinsicSize.Max);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6887j, i0Var, 6);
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
            int size = arrayList.size() - 1;
            i0Var.j0(-1237205564);
            int i4 = 0;
            for (Object obj : arrayList) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                a(n2.c(nVar, 1.0f), (g1) obj, i0Var, 6);
                if (i4 != size) {
                    i0Var.j0(14493201);
                    androidx.compose.ui.q qVarC = n2.c(nVar, 1.0f);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, wVar.X1(), i0Var, qVarC);
                } else {
                    i0Var.j0(12309809);
                }
                i0Var.s(false);
                i4 = i5;
            }
            i0Var.s(false);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(uVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ReferralCompactTrackerWidgetKt$ReferralCompactTrackerWidget$2$1(uVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(qVar, uVar, i2, 17);
        }
    }

    public static final void c(float f2, int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1334613582);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            h0 h0VarB = u1.b(u1.h(null, i0Var, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1000.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, androidx.compose.animation.core.a0.f2462a, 2), RepeatMode.Restart), null, i0Var, 4536, 8);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.composer.a.toing_color_referral_shimmer);
            List listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jN), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.5f, jN, 14)), new androidx.compose.ui.graphics.a0(jN));
            com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), in.swiggy.android.composer.utils.a.d(qVar, "referral_loading_shimmer_item"), androidx.compose.runtime.internal.g.d(249166642, new in.swiggy.address.ui.editaddressV2.g(f2, new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) & 4294967295L), null, listJ)), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new w(f2, qVar, i2, 0);
        }
    }

    public static final void d(final List list, final n0 n0Var, final Function1 function1, final Function1 function2, final Function1 function3, final Function0 function0, final Function2 function4, final Function0 function5, final Function0 function6, final Function1 function7, final float f2, final Function2 function8, final Function1 function9, final Function1 function10, final Function0 function11, final Function0 function12, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var;
        list.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        function11.getClass();
        function12.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1724410633);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.g(n0Var) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? 2048 : 1024) | (i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function4) ? 1048576 : 524288) | (i0Var2.i(function5) ? 8388608 : 4194304) | (i0Var2.i(function6) ? 67108864 : 33554432) | (i0Var2.d(16.0f) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, ((i3 & 306775187) == 306775186 && (599059 & ((((((i0Var2.i(function7) ? (char) 4 : (char) 2) | (i0Var2.d(f2) ? ' ' : (char) 16)) | (i0Var2.i(function9) ? (char) 2048 : (char) 1024)) | (i0Var2.i(function10) ? 16384 : 8192)) | (i0Var2.i(function11) ? (char) 0 : (char) 0)) | (i0Var2.i(function12) ? (char) 0 : (char) 0))) == 599058) ? false : true)) {
            final float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f2);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            i0Var = i0Var2;
            com.facebook.appevents.internal.e.e(n0Var.b, androidx.compose.runtime.internal.g.d(12088994, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    final Function0 function13;
                    final Function0 function14;
                    float f3;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        d0 d0VarA = g0.a(0, 0, i0Var3, 3);
                        Object objU2 = i0Var3.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.search.result.overlays.x(29);
                            i0Var3.t0(objU2);
                        }
                        androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU2), "referral_flow");
                        n0 n0Var2 = n0Var;
                        androidx.compose.ui.q qVarThen = androidx.compose.foundation.p.d(qVarD, n0Var2.f38255c, androidx.compose.ui.graphics.i0.b).then(n2.f3607c);
                        final List list2 = list;
                        boolean zI = i0Var3.i(list2) | i0Var3.d(16.0f);
                        final float f4 = f2;
                        boolean zD = zI | i0Var3.d(f4);
                        Function0 function15 = function6;
                        boolean zG = zD | i0Var3.g(function15);
                        Function0 function16 = function11;
                        boolean zG2 = zG | i0Var3.g(function16);
                        final Function0 function17 = function12;
                        boolean zG3 = zG2 | i0Var3.g(function17);
                        final Function1 function18 = function2;
                        boolean zG4 = zG3 | i0Var3.g(function18);
                        final Function0 function19 = function5;
                        boolean zG5 = zG4 | i0Var3.g(function19);
                        final Function2 function20 = function4;
                        boolean zG6 = zG5 | i0Var3.g(function20);
                        final Function0 function21 = function0;
                        boolean zG7 = zG6 | i0Var3.g(function21);
                        final Function1 function22 = function7;
                        boolean zG8 = zG7 | i0Var3.g(function22);
                        final Function1 function23 = function1;
                        boolean zG9 = zG8 | i0Var3.g(function23);
                        final Function1 function24 = function10;
                        boolean zG10 = zG9 | i0Var3.g(function24);
                        Object objU3 = i0Var3.U();
                        if (zG10 || objU3 == w0Var) {
                            final h1 h1Var2 = h1Var;
                            function13 = function15;
                            function14 = function16;
                            objU3 = new Function1() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj3;
                                    lVar.getClass();
                                    List list3 = list2;
                                    lVar.n(list3.size(), null, new in.swiggy.address.ui.editaddressV2.j(list3, 8), new androidx.compose.runtime.internal.f(new s(list3, f4, function13, function14, function17, h1Var2, function18, function19, function20, function21, function22, function23, function24), true, 802480018));
                                    return Unit.f87273a;
                                }
                            };
                            f3 = f4;
                            i0Var3.t0(objU3);
                        } else {
                            f3 = f4;
                            function13 = function15;
                            function14 = function16;
                        }
                        androidx.compose.foundation.lazy.s.a(qVarThen, d0VarA, null, null, null, null, false, null, (Function1) objU3, i0Var3, 0, 508);
                        b.g(n0Var2, d0VarA, fV0, function9, function24, f3, function13, function14, i0Var3, 0);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 48);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(list, n0Var, function1, function2, function3, function0, function4, function5, function6, function7, f2, function8, function9, function10, function11, function12, i2) { // from class: in.swiggy.android.composer.feature.referral.ui.toing.o

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f38673a;
                public final /* synthetic */ n0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f38674c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f38675d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f38676e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f38677f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function2 f38678g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f38679h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f38680i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function1 f38681j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ float f38682k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ Function2 f38683l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ Function1 f38684m;
                public final /* synthetic */ Function1 n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ Function0 p;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    b.d(this.f38673a, this.b, this.f38674c, this.f38675d, this.f38676e, this.f38677f, this.f38678g, this.f38679h, this.f38680i, this.f38681j, this.f38682k, this.f38683l, this.f38684m, this.n, this.o, this.p, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(Function0 function0, float f2, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(730702281);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2 | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Haptic haptic3 = Haptic.Weak;
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1227723724, new in.swiggy.android.composer.feature.referral.ui.pop.r(f2, (androidx.compose.foundation.interaction.l) objU, (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f), haptic3, function0), i0Var), i0Var, 54);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(function0, f2, haptic2, i2, 6);
        }
    }

    public static final void f(androidx.compose.ui.q qVar, final float f2, final float f3, final String str, final Function0 function0, final Function0 function1, final Function0 function2, Haptic haptic, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.ui.q qVar2;
        final Haptic haptic2;
        Haptic haptic3;
        str.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(931116271);
        int i3 = i2 | 6 | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.d(16.0f) ? 16384 : 8192) | (i0Var.g(str) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function0) ? 1048576 : 524288) | (i0Var.i(function1) ? 8388608 : 4194304);
        if ((i2 & 100663296) == 0) {
            i3 |= i0Var.i(function2) ? 67108864 : 33554432;
        }
        int i4 = i3 | 805306368;
        if (i0Var.Z(i4 & 1, (306783379 & i4) != 306783378)) {
            Haptic haptic4 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Unit unit = Unit.f87273a;
            boolean z = (i4 & 234881024) == 67108864;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new ToingReferralTopBarKt$ToingReferralTopBar$1$1(function2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.n(nVar, 16.0f, f2, 16.0f, f3), 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean zI = i0Var.i(view) | ((i4 & 3670016) == 1048576);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new defpackage.s(view, haptic4, function0, 4);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar, lVar, z2VarA, false, null, null, (Function0) objU3, 28);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            IconColor iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarI, iconColor, false, i0Var, 3120, 16);
            com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, ((i4 >> 15) & 14) | 432, 0, 8184);
            i0Var = i0Var;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU4;
            z2 z2VarA2 = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean zI2 = i0Var.i(view) | ((i4 & 29360128) == 8388608);
            Object objU5 = i0Var.U();
            if (zI2 || objU5 == w0Var) {
                haptic3 = haptic4;
                objU5 = new defpackage.s(view, haptic3, function1, 5);
                i0Var.t0(objU5);
            } else {
                haptic3 = haptic4;
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(nVar, lVar2, z2VarA2, false, null, null, (Function0) objU5, 28);
            in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.dodineoutwidgets.di.a.f46552e;
            if (bVar2 == null) {
                bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_info_20dp);
                in.swiggy.android.dodineoutwidgets.di.a.f46552e = bVar2;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, qVarI2, iconColor, false, i0Var, 3120, 16);
            i0Var.s(true);
            haptic2 = haptic3;
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    b.f(qVar2, f2, f3, str, function0, function1, function2, haptic2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(final n0 n0Var, final d0 d0Var, final float f2, final Function1 function1, final Function1 function2, final float f3, final Function0 function0, final Function0 function3, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(440244568);
        int i3 = 2;
        int i4 = i2 | (i0Var.g(n0Var) ? 4 : 2) | (i0Var.g(d0Var) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.d(16.0f) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.d(f3) ? 1048576 : 524288) | (i0Var.i(function0) ? 8388608 : 4194304) | (i0Var.i(function3) ? 67108864 : 33554432);
        if (i0Var.Z(i4 & 1, (38347923 & i4) != 38347922)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new in.swiggy.address.requestAddress.ui.b(d0Var, f2, i3));
                i0Var.t0(objU);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU;
            Boolean bool = (Boolean) y2Var.getValue();
            bool.getClass();
            boolean z = ((i4 & 14) == 4) | ((i4 & 57344) == 16384);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new ToingReferralFlowKt$UpdateToolBarVisibility$1$1(n0Var, function2, y2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU2);
            function1.invoke(Boolean.FALSE);
            androidx.compose.animation.o.d(((Boolean) y2Var.getValue()).booleanValue(), null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(1665104432, new com.swiggy.android.dw.renderer.compose.view.l(n0Var, f3, function0, function3), i0Var), i0Var, 200064, 18);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(d0Var, f2, function1, function2, f3, function0, function3, i2) { // from class: in.swiggy.android.composer.feature.referral.ui.toing.m
                public final /* synthetic */ d0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f38655c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f38656d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f38657e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f38658f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f38659g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f38660h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    b.g(this.f38654a, this.b, this.f38655c, this.f38656d, this.f38657e, this.f38658f, this.f38659g, this.f38660h, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(float f2, float f3, float f4, int i2, long j2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.ui.q qVar2;
        float f5;
        float f6;
        float f7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-838363431);
        int i3 = i2 | 3504 | (i0Var.f(j2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean z = true;
            float fV0 = dVar.v0(2.0f);
            float fV1 = dVar.v0(4.0f);
            float fV2 = dVar.v0(4.0f);
            qVar2 = qVar;
            androidx.compose.ui.q qVarS = n2.s(androidx.compose.foundation.layout.k.l(qVar2, 12.0f, 4.0f), 2.0f);
            boolean zD = i0Var.d(fV1) | i0Var.d(fV2);
            if ((i3 & 57344) != 16384) {
                z = false;
            }
            boolean zD2 = zD | z | i0Var.d(fV0);
            Object objU = i0Var.U();
            if (zD2 || objU == androidx.compose.runtime.l.f6605a) {
                in.swiggy.android.composer.feature.referral.ui.pop.k kVar = new in.swiggy.android.composer.feature.referral.ui.pop.k(fV1, fV2, j2, fV0);
                i0Var.t0(kVar);
                objU = kVar;
            }
            f2.c(qVarS, (Function1) objU, i0Var, 0);
            f5 = 2.0f;
            f6 = 4.0f;
            f7 = 4.0f;
        } else {
            qVar2 = qVar;
            i0Var.c0();
            f5 = f2;
            f6 = f3;
            f7 = f4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.l(qVar2, f5, f6, f7, j2, i2);
        }
    }
}
