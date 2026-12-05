package in.swiggy.android.couponlessoffers.ui;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import com.airbnb.lottie.compose.f;
import com.bumptech.glide.d;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.j0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final void a(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-186516199);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.TRUE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.m("menu_progress_bar_confetti_webp.lottie"), null, i0Var, 6, 62);
            f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), ((Boolean) h1Var.getValue()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 956);
            Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
            boolean zG = i0Var.g(fVarA);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new CouponlessOfferSuccessPopupKt$ConfettiLottie$1$1(fVarA, h1Var, null);
                i0Var.t0(objU2);
            }
            j.g(i0Var, fValueOf, (Function2) objU2);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(1184077768);
                com.airbnb.lottie.compose.c.a(lVarG.getValue(), ((Number) fVarA.getValue()).floatValue(), k.o(n2.w(n2.e(n.b, 1.0f), null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 180.0f, 7), i0Var, 384);
            } else {
                i0Var.j0(1176105033);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 21);
        }
    }

    public static final void b(in.swiggy.android.couponlessoffers.dataclass.a aVar, Function0 function0, m mVar, int i2) {
        Function0 function1;
        in.swiggy.android.couponlessoffers.dataclass.a aVar2 = aVar;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1166073420);
        int i3 = i2 | (i0Var.g(aVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarD = p.d(n2.f3607c, a0.f7014j, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD2, function7);
            if (aVar2.f39100d.equals(Boolean.TRUE)) {
                i0Var.j0(1158162624);
                a(i0Var, 0);
            } else {
                i0Var.j0(1155536552);
            }
            i0Var.s(false);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            float f2 = com.facebook.appevents.c.E(context) ? 0.6f : 1.0f;
            n nVar = n.b;
            q qVarD3 = p.d(k.k(n2.w(n2.e(nVar, f2), null, 3), 24.0f), a0.f7009e, androidx.compose.foundation.shape.g.b(20.0f));
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD2, function3);
            j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD4, function7);
            q qVarO = n2.o(nVar, 60.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
            w wVar = w.f3660a;
            q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -30.0f, 1, wVar.a(qVarO, gVar));
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.couponlessoffers.b.couponless_branded_nudge_success_icon_24dp, i0Var, 0);
            androidx.compose.ui.layout.n nVar2 = o.b;
            p.a(cVarA0, null, qVarH, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            q qVarO2 = n2.o(k.o(wVar.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 24.0f);
            int i4 = i3 & 112;
            boolean z = i4 == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(2, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(qVarO2, false, null, null, null, (Function0) objU, 15);
            qVarK.getClass();
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.couponlessoffers.b.couponless_close_icon, i0Var, 0), null, h2.g(androidx.compose.ui.semantics.r.b(qVarK, false, new in.swiggy.android.composer.feature.remindNudge.c(25)), "couponless_success_card_close_button"), null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarO3 = k.o(qVarE, 32.0f, 40.0f, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, function3);
            j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD5, function7);
            in.swiggy.android.commons.utils.c.p("Offer auto-applied", n2.w(n2.z(nVar, null, 3), null, 3), com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.r0(i0Var).r, false, i0Var, 54, 0, 196088);
            q qVarW = n2.w(n2.z(nVar, null, 3), null, 3);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarO4 = k.o(qVarW, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            String str = aVar.f39098a;
            if (str == null) {
                str = "";
            }
            aVar2 = aVar;
            in.swiggy.android.commons.utils.c.q(c(str, com.google.android.gms.dynamite.f.r0(i0Var).f44758c, com.google.android.gms.dynamite.f.r0(i0Var).f44758c), qVarO4, com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, null, null, false, i0Var, 0, 0, 523768);
            q qVarG = n2.g(nVar, 80.0f);
            String str2 = aVar2.f39099c;
            int iIntValue = h.green_placeholder;
            Integer num = d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            p.a(coil.compose.b.i(str2, com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0), i0Var), null, qVarG, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            q qVarW2 = n2.w(n2.z(nVar, null, 3), null, 3);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO5 = k.o(qVarW2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            String str3 = aVar2.b;
            if (str3 == null) {
                str3 = "";
            }
            in.swiggy.android.commons.utils.c.q(c(str3, com.google.android.gms.dynamite.f.r0(i0Var).r, com.google.android.gms.dynamite.f.r0(i0Var).q), qVarO5, com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, null, null, false, i0Var, 0, 0, 523768);
            q qVarW3 = n2.w(n2.e(nVar, 1.0f), null, 3);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarO6 = k.o(qVarW3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            boolean z2 = i4 == 32;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                function1 = function0;
                objU2 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(3, function1);
                i0Var.t0(objU2);
            } else {
                function1 = function0;
            }
            q qVarK2 = p.k(qVarO6, false, null, null, null, (Function0) objU2, 15);
            qVarK2.getClass();
            in.swiggy.android.commons.utils.c.p("YAY!", h2.g(androidx.compose.ui.semantics.r.b(qVarK2, false, new in.swiggy.android.composer.feature.remindNudge.c(25)), "couponless_success_card_yay_button"), com.google.android.gms.dynamite.f.b0(i0Var).I(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.q0(i0Var).w, false, i0Var, 6, 0, 196088);
            i0Var = i0Var;
            a1.x(i0Var, true, true, true);
        } else {
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(aVar2, function1, i2, 28);
        }
    }

    public static final androidx.compose.ui.text.h c(String str, b1 b1Var, b1 b1Var2) {
        ArrayList arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "<b>", "</b>");
        int iA = o0.a(b0.q(arrayListC, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : arrayListC) {
            linkedHashMap.put(obj, ((in.swiggy.android.tejas.feature.listing.removefilter.model.h) obj) instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a ? b1Var2 : b1Var);
        }
        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) entry.getKey();
            s0 s0Var = ((b1) entry.getValue()).f8379a;
            int i2 = dVar.i(new s0(0L, s0Var.b, s0Var.f8634c, null, null, s0Var.f8637f, null, s0Var.f8639h, null, null, null, 0L, null, null, 65369));
            try {
                dVar.c(hVar.a());
                dVar.f(i2);
            } catch (Throwable th) {
                dVar.f(i2);
                throw th;
            }
        }
        return dVar.j();
    }
}
