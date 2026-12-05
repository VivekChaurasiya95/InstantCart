package in.swiggy.android.composer.feature.onboarding.compose.giftreveal;

import androidx.compose.animation.c0;
import androidx.compose.animation.core.i1;
import androidx.compose.animation.p;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.f0;
import androidx.compose.material.w4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.compose.t;
import com.airbnb.lottie.compose.u;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    public static final void a(q qVar, in.swiggy.android.composer.feature.onboarding.data.c cVar, final Function2 function2, Function0 function0, m mVar, int i2) {
        boolean z;
        boolean z2;
        qVar.getClass();
        cVar.getClass();
        String str = cVar.f38112e;
        function2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(271392322);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(cVar) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.composer.feature.onboarding.data.e eVar = cVar.f38114g;
            Long l2 = eVar.b;
            boolean z3 = str == null || str.length() == 0;
            boolean z4 = !z3;
            in.swiggy.android.composer.feature.onboarding.data.b bVar = cVar.f38116i;
            final String str2 = bVar.f38108c;
            if (str2 == null) {
                str2 = "";
            }
            final String str3 = bVar.f38107a;
            if (str3 == null) {
                str3 = "";
            }
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            boolean z5 = z3;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            if (l2 == null) {
                i0Var.j0(1709743163);
                z = false;
            } else {
                i0Var.j0(1709743164);
                long jLongValue = l2.longValue();
                if (!eVar.f38122a || jLongValue <= 0) {
                    z = false;
                    i0Var.j0(1770451485);
                } else {
                    i0Var.j0(1781182693);
                    f(TimeUnit.SECONDS.toMillis(l2.longValue()), androidx.compose.runtime.internal.g.d(1094311778, new w4(cVar, z4, function0, 4), i0Var), i0Var, 48);
                    z = false;
                }
                i0Var.s(z);
            }
            i0Var.s(z);
            n nVar = n.b;
            if (z5) {
                z2 = false;
                i0Var.j0(1699084682);
            } else {
                i0Var.j0(1711238604);
                d(6, i0Var, n2.e(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 25.0f, 5), 1.0f), str == null ? "" : str);
                z2 = false;
            }
            i0Var.s(z2);
            o oVar = new o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str4 = cVar.f38115h.b;
            boolean zG = i0Var.g(str3) | ((i3 & 896) == 256 ? true : z2) | i0Var.g(str2);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new Function0() { // from class: in.swiggy.android.composer.feature.onboarding.compose.giftreveal.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        function2.invoke(str3, str2);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, r.b, buttonElevationConfig, str2, str4, (i) null, (Function0) objU, 1536), nVar, null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 15, qVar, cVar, function2, function0);
        }
    }

    public static final void b(in.swiggy.android.composer.feature.onboarding.data.c cVar, Function2 function2, Function0 function0, m mVar, int i2) {
        function2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1209385720);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-294110867, new a(cVar, function2, function0), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(cVar, function2, function0, i2, 1);
        }
    }

    public static final void c(final q qVar, final in.swiggy.android.composer.feature.onboarding.data.d dVar, final com.airbnb.lottie.compose.l lVar, final float f2, final com.airbnb.lottie.compose.l lVar2, final float f3, m mVar, final int i2) {
        i0 i0Var;
        boolean z;
        qVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-522655562);
        int i3 = i2 | (i0Var2.g(dVar) ? 32 : 16) | (i0Var2.g(lVar) ? 256 : 128) | (i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(lVar2) ? 16384 : 8192) | (i0Var2.d(f3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            String str = b0.M;
            String str2 = dVar.f38119a;
            if (str2 == null) {
                str2 = "";
            }
            u uVarD = com.airbnb.lottie.compose.b.d(str, str2, new String[]{"**", "Header"}, i0Var2, 6);
            String str3 = dVar.b;
            if (str3 == null) {
                str3 = "";
            }
            u uVarD2 = com.airbnb.lottie.compose.b.d(str, str3, new String[]{"**", "Body"}, i0Var2, 6);
            String str4 = dVar.f38120c;
            if (str4 == null) {
                str4 = "";
            }
            u uVarD3 = com.airbnb.lottie.compose.b.d(str, str4, new String[]{"**", "USE CODE"}, i0Var2, 6);
            String str5 = dVar.f38121d;
            t tVarC = com.airbnb.lottie.compose.b.c(new u[]{uVarD, uVarD2, uVarD3, com.airbnb.lottie.compose.b.d(str, str5 != null ? str5 : "", new String[]{"**", "OFFER CODE"}, i0Var2, 6)}, i0Var2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVar);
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
            boolean zF = lVar.f();
            w0 w0Var = l.f6605a;
            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
            if (zF) {
                i0Var2.j0(697230732);
                k0 k0Var = n2.f3607c;
                com.airbnb.lottie.j value = lVar.getValue();
                boolean z2 = (i3 & 7168) == 2048;
                Object objU = i0Var2.U();
                if (z2 || objU == w0Var) {
                    objU = new com.swiggy.android.dw.renderer.compose.view.h(f2);
                    i0Var2.t0(objU);
                }
                z = true;
                com.airbnb.lottie.compose.c.c(value, (Function0) objU, k0Var, false, false, false, false, null, false, tVarC, null, nVar, false, false, null, null, false, i0Var2, 1073742208, 48, 128504);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                z = true;
                i0Var = i0Var2;
                if (lVar.d()) {
                    i0Var.j0(697618232);
                    k0 k0Var2 = n2.f3607c;
                    com.airbnb.lottie.j value2 = lVar2.getValue();
                    boolean z3 = (i3 & 458752) == 131072;
                    Object objU2 = i0Var.U();
                    if (z3 || objU2 == w0Var) {
                        objU2 = new com.swiggy.android.dw.renderer.compose.view.h(f3);
                        i0Var.t0(objU2);
                    }
                    com.airbnb.lottie.compose.c.c(value2, (Function0) objU2, k0Var2, false, false, false, false, null, false, tVarC, null, nVar, false, false, null, null, false, i0Var, 1073742208, 48, 128504);
                    i0Var = i0Var;
                } else {
                    i0Var.j0(688875302);
                }
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(dVar, lVar, f2, lVar2, f3, i2) { // from class: in.swiggy.android.composer.feature.onboarding.compose.giftreveal.e
                public final /* synthetic */ in.swiggy.android.composer.feature.onboarding.data.d b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.airbnb.lottie.compose.l f38034c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f38035d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ com.airbnb.lottie.compose.l f38036e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f38037f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(7);
                    g.c(this.f38033a, this.b, this.f38034c, this.f38035d, this.f38036e, this.f38037f, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(int i2, m mVar, q qVar, String str) {
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1895997717);
        int i3 = (i0Var.g(str) ? 32 : 16) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-385177888, new b(qVar, str), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar, str, i2, i4);
        }
    }

    public static final void e(final in.swiggy.android.composer.feature.onboarding.data.c cVar, final Function2 function2, final Function0 function0, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-506485974);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/gift_reveal.lottie"), null, i0Var, 6, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
            String str = cVar.f38117j;
            if (str == null) {
                str = "";
            }
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA2 = com.airbnb.lottie.compose.b.a(lVarG2.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
            c(n2.f3607c, cVar.f38113f, lVarG2, ((Number) fVarA2.getValue()).floatValue(), lVarG, ((Number) fVarA.getValue()).floatValue(), i0Var, 6);
            androidx.compose.animation.o.d(((Number) fVarA2.getValue()).floatValue() == 1.0f || ((Number) fVarA.getValue()).floatValue() == 1.0f, null, c0.e(null, 3), null, null, androidx.compose.runtime.internal.g.d(-1082333358, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.onboarding.compose.giftreveal.d
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ((p) obj).getClass();
                    k0 k0Var = n2.f3607c;
                    i0 i0Var2 = (i0) ((m) obj2);
                    in.swiggy.android.composer.feature.onboarding.data.c cVar2 = cVar;
                    boolean zG = i0Var2.g(cVar2);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.commonsui.ui.arch.c(cVar2, 15);
                        i0Var2.t0(objU);
                    }
                    q qVarB = androidx.compose.ui.semantics.r.b(k0Var, false, (Function1) objU);
                    i0Var2.j0(1043118094);
                    z2 z2Var = e0.f44707a;
                    d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var);
                    i0Var2.s(false);
                    d0Var.getClass();
                    q qVarN = k.n(qVarB, 16.0f, 65.0f, 16.0f, 16.0f);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = j.d(i0Var2, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                    n nVar = n.b;
                    g.h(wVar.a(nVar, gVar), cVar2, i0Var2, 0);
                    g.a(wVar.a(nVar, androidx.compose.ui.b.f6885h), cVar2, function2, function0, i0Var2, 0);
                    i0Var2.s(true);
                    Unit unit = Unit.f87273a;
                    boolean zG2 = i0Var2.g(cVar2);
                    Object objU2 = i0Var2.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new GiftRevealScreenComposeViewKt$ShowGiftRevealData$1$3$1(cVar2, null);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU2);
                    return unit;
                }
            }, i0Var), i0Var, 196992, 26);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(cVar, function2, function0, i2, 2);
        }
    }

    public static final void f(final long j2, final androidx.compose.runtime.internal.f fVar, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(135245041);
        int i3 = i2 | (i0Var.f(j2) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Long.valueOf(j2));
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            long jLongValue = ((Number) h1Var.getValue()).longValue() / 3600000;
            long jLongValue2 = (((Number) h1Var.getValue()).longValue() / 60000) % 60;
            long jLongValue3 = (((Number) h1Var.getValue()).longValue() / 1000) % 60;
            if (jLongValue > 0 || jLongValue2 > 0 || jLongValue3 > 0) {
                i0Var.j0(406289473);
                fVar.invoke(new h(jLongValue, jLongValue2, jLongValue3, false), i0Var, 48);
                i0Var.s(false);
                if (((Number) h1Var.getValue()).longValue() != 0) {
                    i0Var.j0(406404421);
                    Long lValueOf = Long.valueOf(((Number) h1Var.getValue()).longValue());
                    boolean zG = i0Var.g(h1Var);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new GiftRevealScreenComposeViewKt$Timer$2$1(h1Var, null);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.runtime.j.g(i0Var, lValueOf, (Function2) objU2);
                    Unit unit = Unit.f87273a;
                    boolean zG2 = i0Var.g(h1Var);
                    Object objU3 = i0Var.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new androidx.compose.foundation.text.n(22, h1Var);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.j.e(unit, (Function1) objU3, i0Var);
                } else {
                    i0Var.j0(389651153);
                }
                i0Var.s(false);
            } else {
                i0Var.j0(406164760);
                h1Var.setValue(0L);
                fVar.invoke(new h(jLongValue, jLongValue2, jLongValue3, true), i0Var, 48);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(j2, fVar, i2, i4) { // from class: in.swiggy.android.composer.feature.onboarding.compose.giftreveal.c

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f38029a;
                    public final /* synthetic */ long b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.runtime.internal.f f38030c;

                    {
                        this.f38029a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f38029a;
                        androidx.compose.runtime.internal.f fVar2 = this.f38030c;
                        long j3 = this.b;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                g.f(j3, fVar2, mVar2, androidx.compose.runtime.j.t(49));
                                break;
                            default:
                                g.f(j3, fVar2, mVar2, androidx.compose.runtime.j.t(49));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(j2, fVar, i2, i5) { // from class: in.swiggy.android.composer.feature.onboarding.compose.giftreveal.c

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f38029a;
                public final /* synthetic */ long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f38030c;

                {
                    this.f38029a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f38029a;
                    androidx.compose.runtime.internal.f fVar2 = this.f38030c;
                    long j3 = this.b;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            g.f(j3, fVar2, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                        default:
                            g.f(j3, fVar2, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void g(q qVar, h hVar, m mVar, int i2) {
        int i3;
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1834454660);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(hVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(66.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            qVar2 = qVar;
            f0.c(qVar2, fVarB, wVar.B(), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1318761889, new in.swiggy.android.commonsui.ui.view.quickfilter.d(hVar, 20), i0Var), i0Var, (i3 & 14) | 1572864, 56);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(qVar2, hVar, i2, 28);
        }
    }

    public static final void h(q qVar, in.swiggy.android.composer.feature.onboarding.data.c cVar, m mVar, int i2) {
        qVar.getClass();
        cVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-332719654);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(cVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            String str = cVar.f38110c;
            if (str == null) {
                str = "";
            }
            TextStyle textStyle = TextStyle.HEADER2;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            x.f(str, textStyle, textColor, qVarE, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 3504, 976);
            q qVarO = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            String str2 = cVar.f38111d;
            x.f(str2 == null ? "" : str2, TextStyle.SUBHEADER1_REGULAR, textColor, qVarO, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 3504, 976);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_gift_reveal_underline, i0Var, 0), null, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(qVar, cVar, i2, 12);
        }
    }
}
