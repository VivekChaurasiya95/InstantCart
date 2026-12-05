package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f35503a = new androidx.compose.animation.core.s(0.67f, 0.9f, 0.2f, 1.0f);
    public static final androidx.compose.animation.core.s b = new androidx.compose.animation.core.s(0.61f, 0.61f, 0.8f, 0.8f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f35504c = 68.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f35505d = 54.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f35506e = 30.8f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f35507f = 28.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f35508g = 16.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f35509h = 56.8f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f35510i = 9.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f35511j = 12.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f35512k = 16.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f35513l = 16.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f35514m = 12.0f;
    public static final float n = 30.0f;
    public static final float o = 15.5f;
    public static final float p = 28.0f;
    public static final float q = 16.0f;
    public static final float r = 54.0f;
    public static final float s = 24.0f;

    public static final void a(in.swiggy.android.contextualtriggerkit.models.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1247371889);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(null) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.n2.z(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f35513l, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), f35505d), null, 3), function0);
            boolean zI = i0Var.i(aVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n5(aVar, 1);
                i0Var.t0(objU);
            }
            h(aVar, androidx.compose.ui.semantics.r.b(qVarC, true, (Function1) objU), androidx.compose.runtime.internal.g.d(909534644, new q5(aVar, 0), i0Var), i0Var, (i3 & 14) | 384);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o5(aVar, function0, i2, 1);
        }
    }

    public static final void b(in.swiggy.android.contextualtriggerkit.models.a aVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        long j2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1884429189);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            long jI0 = kotlin.jvm.internal.u.i0(CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE, i0Var);
            String str = aVar.f39068h;
            try {
                kotlin.k kVar = Result.b;
                if (StringsKt.T(str)) {
                    str = null;
                }
                failure = str != null ? new androidx.compose.ui.graphics.a0(in.swiggy.android.listingkit.e.O(str)) : null;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
            if (a0Var == null) {
                i0Var.j0(-1539738507);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                j2 = wVar.j();
                i0Var.s(false);
            } else {
                i0Var.j0(-1539740522);
                i0Var.s(false);
                j2 = a0Var.f7017a;
            }
            long j3 = j2;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), s);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarO, fVar), jI0, androidx.compose.ui.graphics.i0.b), 1.0f, jI0, fVar), function0);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.close), androidx.compose.foundation.layout.n2.o(androidx.compose.ui.n.b, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j3, 5), i0Var, 392, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(aVar, function0, qVar, i2, 26);
        }
    }

    public static final void c(in.swiggy.android.contextualtriggerkit.models.a aVar, boolean z, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1279039848);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(null) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), f35504c);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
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
            if (aVar.w) {
                i0Var.j0(-227146416);
                g(aVar, function0, i0Var, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 >> 6) & 896));
                i0Var.s(false);
            } else if (z) {
                i0Var.j0(-226954216);
                e(aVar, function0, i0Var, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 >> 6) & 896));
                i0Var.s(false);
            } else {
                i0Var.j0(-226845065);
                a(aVar, function0, i0Var, (i3 & 14) | ((i3 >> 3) & 112) | ((i3 >> 6) & 896));
                i0Var.s(false);
            }
            if (!aVar.w || aVar.x) {
                i0Var.j0(-232457088);
            } else {
                i0Var.j0(-226662692);
                b(aVar, function1, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), i0Var, ((i3 >> 6) & 112) | (i3 & 14));
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(aVar, z, function0, function1, i2, 8);
        }
    }

    public static final void d(in.swiggy.android.contextualtriggerkit.models.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1548691110);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(null) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(-517984824);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = Integer.valueOf(com.bumptech.glide.d.Q());
                i0Var.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            i0Var.s(false);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0);
            boolean z2 = aVar.f39070j;
            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.b;
            if (z2) {
                i0Var.j0(-517794918);
                String str = aVar.f39069i;
                str.getClass();
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 958);
                com.airbnb.lottie.j value = lVarG.getValue();
                if (value == null) {
                    i0Var.j0(-517487739);
                    androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.draw.n.b(qVar), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var.s(false);
                    z = false;
                } else {
                    i0Var.j0(-517238685);
                    float fWidth = value.f14299k.width();
                    int iHeight = value.f14299k.height();
                    androidx.compose.ui.q qVarA = aVar.w ? androidx.compose.foundation.layout.c.a(fWidth / (iHeight >= 1 ? iHeight : 1), qVar, false) : qVar;
                    boolean zG = i0Var.g(fVarA);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new p5(fVarA, 0);
                        i0Var.t0(objU2);
                    }
                    z = false;
                    com.airbnb.lottie.compose.c.c(value, (Function0) objU2, androidx.compose.ui.draw.n.b(qVarA), false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var, 0, 48, 129016);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                i0Var.s(z);
            } else {
                i0Var.j0(-516435227);
                coil.compose.l.b(aVar.f39069i, null, androidx.compose.ui.draw.n.b(qVar), cVarA0, cVarA0, null, null, null, null, nVar, null, i0Var, 36912, 6, 15328);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(aVar, qVar, i2, 19);
        }
    }

    public static final void e(in.swiggy.android.contextualtriggerkit.models.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1055582639);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(null) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f)), f35505d), function0);
            boolean zI = i0Var.i(aVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n5(aVar, 2);
                i0Var.t0(objU);
            }
            h(aVar, androidx.compose.ui.semantics.r.b(qVarC, true, (Function1) objU), androidx.compose.runtime.internal.g.d(-16173684, new q5(aVar, 1), i0Var), i0Var, (i3 & 14) | 384);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o5(aVar, function0, i2, 2);
        }
    }

    public static final void f(s5 s5Var, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        LandingCollectionContextualTriggerPresentation landingCollectionContextualTriggerPresentation;
        s5Var.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-483373549);
        int i3 = (i0Var.i(s5Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024) | 24576;
        boolean z = false;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            in.swiggy.android.contextualtriggerkit.models.a aVar = s5Var.f35554a;
            if (aVar != null && (landingCollectionContextualTriggerPresentation = s5Var.b) != LandingCollectionContextualTriggerPresentation.Hidden && landingCollectionContextualTriggerPresentation != LandingCollectionContextualTriggerPresentation.Dismissing) {
                z = true;
            }
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(2036420296, new in.swiggy.android.accounts.components.ui.screen.a(z, qVar, aVar, s5Var, function0, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new oa(s5Var, function0, function1, qVar, i2, 2);
        }
    }

    public static final void g(in.swiggy.android.contextualtriggerkit.models.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6883f;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1545434849);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(null) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            float f2 = q;
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.n2.z(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), f35505d), null, 3), function0);
            boolean zI = i0Var.i(aVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n5(aVar, 0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarC, true, (Function1) objU);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zT = StringsKt.T(aVar.f39069i);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (zT) {
                i0Var.j0(1962225737);
            } else {
                i0Var.j0(1972190191);
                d(aVar, androidx.compose.foundation.layout.n2.g(wVar.a(nVar, gVar), r), i0Var, i3 & 910);
            }
            i0Var.s(false);
            com.facebook.internal.x.g(aVar.f39062a, TextStyleV2.BODY2_NEUTRAL_BOLD, aVar.f39066f, androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60.0f, 1, androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, p - f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11)), 2, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o5(aVar, function0, i2, 0);
        }
    }

    public static final void h(in.swiggy.android.contextualtriggerkit.models.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        Pair pair;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-925116601);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            in.swiggy.android.dls.cardcontainer.p pVar = aVar.f39067g;
            if (pVar.equals(in.swiggy.android.dls.cardcontainer.m.b)) {
                i0Var.j0(-972981990);
                pair = new Pair(new androidx.compose.ui.unit.g(1.0f), new androidx.compose.ui.graphics.a0(kotlin.jvm.internal.u.i0(CardThemeColor.COLOR_BORDER_PRIMARY, i0Var)));
                i0Var.s(false);
            } else if (pVar.equals(in.swiggy.android.dls.cardcontainer.n.b)) {
                i0Var.j0(-972979044);
                pair = new Pair(new androidx.compose.ui.unit.g(1.0f), new androidx.compose.ui.graphics.a0(kotlin.jvm.internal.u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var)));
                i0Var.s(false);
            } else if (pVar.equals(in.swiggy.android.dls.cardcontainer.o.b)) {
                i0Var.j0(-972976069);
                pair = new Pair(new androidx.compose.ui.unit.g(1.0f), new androidx.compose.ui.graphics.a0(kotlin.jvm.internal.u.i0(CardThemeColor.COLOR_BORDER_TERTIARY, i0Var)));
                i0Var.s(false);
            } else if (pVar.equals(in.swiggy.android.dls.cardcontainer.l.b)) {
                i0Var.j0(-972973290);
                i0Var.s(false);
                pair = new Pair(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j));
            } else {
                if (!(pVar instanceof in.swiggy.android.dls.cardcontainer.k)) {
                    throw defpackage.w.y(-972982987, i0Var, false);
                }
                i0Var.j0(-972971488);
                in.swiggy.android.dls.cardcontainer.k kVar = (in.swiggy.android.dls.cardcontainer.k) pVar;
                Pair pair2 = new Pair(new androidx.compose.ui.unit.g(kVar.f44056c), new androidx.compose.ui.graphics.a0(kotlin.jvm.internal.u.i0(kVar.b, i0Var)));
                i0Var.s(false);
                pair = pair2;
            }
            float f2 = ((androidx.compose.ui.unit.g) pair.f87263a).f8729a;
            long j2 = ((androidx.compose.ui.graphics.a0) pair.b).f7017a;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVar, fVarB), kotlin.jvm.internal.u.i0(aVar.r, i0Var), androidx.compose.ui.graphics.i0.b);
            int iB = androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            androidx.compose.ui.q qVarF = androidx.compose.ui.n.b;
            if (iB > 0) {
                qVarF = androidx.compose.foundation.p.f(qVarF, f2, j2, fVarB);
            }
            androidx.compose.ui.q qVarThen = qVarD.then(qVarF);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ja(aVar, qVar, fVar, i2, 1);
        }
    }
}
