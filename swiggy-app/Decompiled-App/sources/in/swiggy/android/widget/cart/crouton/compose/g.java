package in.swiggy.android.widget.cart.crouton.compose;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.n0;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.f0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.e2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.h0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.airbnb.lottie.b0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static final void a(in.swiggy.android.widget.cart.crouton.compose.kit.h hVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        com.airbnb.lottie.compose.l lVarG;
        com.airbnb.lottie.compose.f fVar;
        boolean z;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(945257119);
        int i3 = i2 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = hVar.f69183c;
            if (str == null) {
                i0Var.j0(-1945536906);
                i0Var.s(false);
                lVarG = null;
            } else {
                i0Var.j0(-1945536905);
                lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                i0Var.s(false);
            }
            if (lVarG == null) {
                i0Var.j0(-1945417711);
                i0Var.s(false);
                fVar = null;
            } else {
                i0Var.j0(-1945417710);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
                i0Var.s(false);
                fVar = fVarA;
            }
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.m("offer_unlocked.lottie"), null, i0Var, 6, 62);
            com.airbnb.lottie.compose.f fVar2 = fVar;
            com.airbnb.lottie.compose.f fVarA2 = com.airbnb.lottie.compose.b.a(lVarG2.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
            boolean z2 = lVarG == null || lVarG.d();
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                Typeface typefaceA = androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_black);
                if (typefaceA == null) {
                    typefaceA = Typeface.DEFAULT;
                }
                Typeface typefaceA2 = androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_bold);
                if (typefaceA2 == null) {
                    typefaceA2 = Typeface.DEFAULT;
                }
                Typeface typefaceA3 = androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_medium);
                if (typefaceA3 == null) {
                    typefaceA3 = Typeface.DEFAULT;
                }
                Typeface typefaceA4 = androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_regular);
                if (typefaceA4 == null) {
                    typefaceA4 = Typeface.DEFAULT;
                }
                objU = p0.g(new Pair("Gilroy Black", typefaceA), new Pair("Gilroy Bold", typefaceA2), new Pair("Gilroy Medium", typefaceA3), new Pair("Gilroy Regular", typefaceA4), new Pair("Proxima Nova Condensed Black", typefaceA), new Pair("Proxima Nova Condensed Bold", typefaceA2), new Pair("Proxima Nova Condensed Extrabold", typefaceA), new Pair("Proxima Nova Condensed Medium", typefaceA3), new Pair("Proxima Nova Condensed SemiBold", typefaceA3), new Pair("Gilroy for Swiggy", typefaceA4), new Pair("GilroyforSwiggy-Medium", typefaceA3), new Pair("GilroyforSwiggy-Black", typefaceA));
                i0Var.t0(objU);
            }
            Map map = (Map) objU;
            String str2 = b0.M;
            com.airbnb.lottie.compose.t tVarC = com.airbnb.lottie.compose.b.c(new com.airbnb.lottie.compose.u[]{com.airbnb.lottie.compose.b.d(str2, hVar.f69182a, new String[]{"**", "Info", "**"}, i0Var, 6), com.airbnb.lottie.compose.b.d(str2, hVar.b, new String[]{"**", "Savings", "**"}, i0Var, 6)}, i0Var);
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zH = i0Var.h(z2) | i0Var.g(fVarA2) | i0Var.g(fVar2) | i0Var.i(function1);
            Object objU2 = i0Var.U();
            if (zH || objU2 == w0Var) {
                CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1 cartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1 = new CartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1(z2, function1, fVarA2, fVar2, null);
                i0Var.t0(cartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1);
                objU2 = cartCroutonPostNudgeLottieKt$CartCroutonPostNudgeLottie$1$1;
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
            if (z2 || lVarG == 0) {
                z = true;
                i0Var.j0(-1098696948);
                com.airbnb.lottie.j value = lVarG2.getValue();
                k0 k0Var = n2.f3607c;
                boolean zG2 = i0Var.g(fVarA2);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.address.ui.editaddressV2.a(fVarA2, 10);
                    i0Var.t0(objU3);
                }
                com.airbnb.lottie.compose.c.c(value, (Function0) objU3, k0Var, false, false, false, false, null, false, tVarC, null, nVar, false, false, map, null, false, i0Var, 1073742208, 432, 108024);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(-1099107543);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                k0 k0Var2 = n2.f3607c;
                boolean zG3 = i0Var.g(fVar2);
                Object objU4 = i0Var.U();
                if (zG3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.address.ui.editaddressV2.a(fVar2, 9);
                    i0Var.t0(objU4);
                }
                z = true;
                com.airbnb.lottie.compose.c.c(value2, (Function0) objU4, k0Var2, false, false, false, false, null, false, tVarC, null, nVar, false, false, map, null, false, i0Var, 1073742208, 432, 108024);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(i2, 1, qVar, hVar, function1);
        }
    }

    public static final void b(final in.swiggy.android.widget.cart.crouton.compose.kit.l lVar, Function0 function0, final Function1 function1, final Function1 function2, final Function1 function3, final Function0 function4, Function0 function5, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-428204603);
        int i3 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function5) ? 1048576 : 524288) | (i0Var.g(qVar) ? 8388608 : 4194304) | (i0Var.h(z) ? 67108864 : 33554432);
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            final int i4 = 0;
            androidx.compose.animation.o.f(lVar.f69200c != null, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-968933449, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.cart.crouton.compose.v
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i5 = i4;
                    Function1 function7 = function1;
                    in.swiggy.android.widget.cart.crouton.compose.kit.l lVar2 = lVar;
                    androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i5) {
                        case 0:
                            pVar.getClass();
                            in.swiggy.android.widget.cart.crouton.compose.kit.g gVar = lVar2.f69200c;
                            i0 i0Var2 = (i0) mVar2;
                            if (gVar == null) {
                                i0Var2.j0(978861867);
                            } else {
                                i0Var2.j0(978861868);
                                float f2 = d.n;
                                androidx.transition.h.l(gVar, function7, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, d.f69139m, 2), i0Var2, 384);
                            }
                            i0Var2.s(false);
                            break;
                        default:
                            pVar.getClass();
                            in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = lVar2.f69201d;
                            i0 i0Var3 = (i0) mVar2;
                            if (eVar == null) {
                                i0Var3.j0(2110299102);
                            } else {
                                i0Var3.j0(2110299103);
                                float f3 = d.n;
                                androidx.transition.h.h(eVar, function7, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, d.f69139m, 2), i0Var3, 384);
                            }
                            i0Var3.s(false);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1600518, 18);
            final int i5 = 1;
            androidx.compose.animation.o.f(lVar.f69201d != null, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(1424037536, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.cart.crouton.compose.v
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i6 = i5;
                    Function1 function7 = function2;
                    in.swiggy.android.widget.cart.crouton.compose.kit.l lVar2 = lVar;
                    androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i6) {
                        case 0:
                            pVar.getClass();
                            in.swiggy.android.widget.cart.crouton.compose.kit.g gVar = lVar2.f69200c;
                            i0 i0Var2 = (i0) mVar2;
                            if (gVar == null) {
                                i0Var2.j0(978861867);
                            } else {
                                i0Var2.j0(978861868);
                                float f2 = d.n;
                                androidx.transition.h.l(gVar, function7, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, d.f69139m, 2), i0Var2, 384);
                            }
                            i0Var2.s(false);
                            break;
                        default:
                            pVar.getClass();
                            in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = lVar2.f69201d;
                            i0 i0Var3 = (i0) mVar2;
                            if (eVar == null) {
                                i0Var3.j0(2110299102);
                            } else {
                                i0Var3.j0(2110299103);
                                float f3 = d.n;
                                androidx.transition.h.h(eVar, function7, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, d.f69139m, 2), i0Var3, 384);
                            }
                            i0Var3.s(false);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1600518, 18);
            androidx.compose.animation.o.f(lVar.f69202e != null, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(374665535, new in.swiggy.android.dogallery.ui.gallery.tab.a(lVar, 16), i0Var), i0Var, 1600518, 18);
            androidx.compose.animation.o.f(lVar.f69203f != null, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-674706466, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.cart.crouton.compose.w
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    ((androidx.compose.animation.p) obj).getClass();
                    in.swiggy.android.widget.cart.crouton.compose.kit.d dVar = lVar.f69203f;
                    if (dVar == null) {
                        i0 i0Var2 = (i0) mVar2;
                        i0Var2.j0(266668228);
                        i0Var2.s(false);
                    } else {
                        i0 i0Var3 = (i0) mVar2;
                        i0Var3.j0(266668229);
                        androidx.transition.h.e(dVar, function3, function4, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, d.u, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d.n, d.f69139m, 2), i0Var3, 3072);
                        i0Var3.s(false);
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1600518, 18);
            int i6 = i3 >> 9;
            u.b(lVar.f69199a, lVar.b, function0, function5, null, z, i0Var, ((i3 << 3) & 896) | (i6 & 7168) | (i6 & 458752));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.headerButton.c(lVar, function0, function1, function2, function3, function4, function5, qVar, z, i2);
        }
    }

    public static final void c(in.swiggy.android.widget.cart.crouton.compose.kit.f fVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        in.swiggy.android.dls.imageloading.h hVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(240110152);
        int i3 = (i0Var2.g(fVar) ? 4 : 2) | i2 | (i0Var2.g(qVar) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.foundation.shape.g.b(d.f69129c);
                i0Var2.t0(objU);
            }
            androidx.compose.foundation.shape.f fVar2 = (androidx.compose.foundation.shape.f) objU;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(qVar, 1.0f, fVar2, false, 0L, 0L, 28), fVar2), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), d.b, d.f69128a, fVar2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarF);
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
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.f3607c, androidx.compose.foundation.shape.g.b(d.f69130d));
            i0Var2.j0(-33721995);
            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(28.0f - d.f69131e);
            in.swiggy.android.dls.imageloading.a aVar = fVar.b;
            coil.compose.l.b((aVar == null || (hVar = aVar.f45171a) == null) ? null : hVar.b(iS, iS, fVar.f69178a), null, qVarA, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.instamart_placeholder, i0Var2, 0), null, null, null, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var2, 4144, 6, 15344);
            i0Var = i0Var2;
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(fVar, qVar, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.compose.animation.core.w] */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v14, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    public static final void d(List list, float f2, in.swiggy.android.widget.cart.crouton.compose.kit.c cVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        ?? r14;
        SnapshotStateList snapshotStateList;
        int i3;
        float f3;
        w0 w0Var;
        boolean zG;
        Object objU;
        float f4 = f2;
        list.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1577354726);
        int i4 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.d(f4) ? 32 : 16) | (i0Var.g(cVar) ? 256 : 128) | (i0Var.i(function1) ? 2048 : 1024) | 24576;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            Object objU2 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var2) {
                objU2 = new SnapshotStateList();
                i0Var.t0(objU2);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objU2;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var2) {
                objU3 = androidx.compose.runtime.t.p(p0.c());
                i0Var.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            boolean zI = ((i4 & 7168) == 2048) | ((i4 & 896) == 256) | i0Var.i(list);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var2) {
                StackedItemsStackKt$StackedItemsStack$1$1 stackedItemsStackKt$StackedItemsStack$1$1 = new StackedItemsStackKt$StackedItemsStack$1$1(list, cVar, snapshotStateList2, function1, h1Var, null);
                snapshotStateList = snapshotStateList2;
                i0Var.t0(stackedItemsStackKt$StackedItemsStack$1$1);
                objU4 = stackedItemsStackKt$StackedItemsStack$1$1;
            } else {
                snapshotStateList = snapshotStateList2;
            }
            androidx.compose.runtime.j.i(list, cVar, (Function2) objU4, i0Var);
            kotlin.coroutines.d dVar2 = null;
            if (snapshotStateList == null || !snapshotStateList.isEmpty()) {
                ListIterator listIterator = snapshotStateList.listIterator();
                int i6 = 0;
                while (true) {
                    androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                    if (!yVar.hasNext()) {
                        i3 = i6;
                        break;
                    } else if (((Boolean) ((w2) ((z) yVar.next()).b.f2600d).getValue()).booleanValue() && (i6 = i6 + 1) < 0) {
                        kotlin.collections.a0.o();
                        throw null;
                    }
                }
            } else {
                i3 = 0;
            }
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            i0Var.j0(-573090000);
            Iterator it = g0.H(snapshotStateList).iterator();
            ?? r15 = i0Var;
            while (true) {
                ListIterator listIterator2 = (ListIterator) ((h0) it).b;
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                z zVar = (z) listIterator2.previous();
                in.swiggy.android.widget.cart.crouton.compose.kit.j jVar = zVar.f69232a;
                n0 n0Var = zVar.b;
                r15.g0(-1785113058, jVar.f69190a);
                Object value = ((w2) n0Var.f2600d).getValue();
                boolean zI2 = r15.i(zVar);
                Object objU5 = r15.U();
                if (zI2 || objU5 == w0Var2) {
                    objU5 = new StackedItemsStackKt$StackedItemsStack$2$1$1$1(zVar, snapshotStateList, dVar2);
                    r15.t0(objU5);
                }
                androidx.compose.runtime.j.g(r15, value, (Function2) objU5);
                int i7 = zVar.f69233c;
                int i8 = (i3 - 1) - i7;
                if (i8 < 0) {
                    i8 = 0;
                }
                if (i7 != 0) {
                    f3 = i7 != i5 ? 0.85f : 0.92f;
                } else {
                    f3 = 1.0f;
                }
                ?? r19 = dVar2;
                SnapshotStateList snapshotStateList3 = snapshotStateList;
                androidx.compose.ui.n nVar2 = nVar;
                ?? r4 = r15;
                y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, null, null, r4, 0, 30);
                y2 y2VarA = androidx.compose.animation.core.e.a(-(i8 * f4), null, null, r4, 0, 14);
                f0 f0VarA = c0.e(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, r19, 6), 2).a(c0.h(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, new x(), 2), 0L, 6));
                w1 w1Var = new w1(500, 100, new x(1.0f));
                boolean zG2 = r4.g(dVar);
                Object objU6 = r4.U();
                if (zG2 || objU6 == w0Var2) {
                    objU6 = new e2(dVar, 1);
                    r4.t0(objU6);
                }
                f0 f0VarA2 = f0VarA.a(c0.p(w1Var, (Function1) objU6));
                w0 w0Var3 = w0Var2;
                androidx.compose.animation.g0 g0VarA = c0.f(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 2).a(c0.j(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 0L, 6));
                w1 w1VarI = androidx.compose.animation.core.c.i(700, 0, new x(1.2f), 2);
                boolean zG3 = r4.g(dVar);
                Object objU7 = r4.U();
                if (zG3) {
                    w0Var = w0Var3;
                } else {
                    w0Var = w0Var3;
                    if (objU7 == w0Var) {
                    }
                    androidx.compose.animation.g0 g0VarA2 = g0VarA.a(c0.s(w1VarI, (Function1) objU7));
                    androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.f6881d);
                    zG = r4.g(dVar) | r4.g(y2VarA);
                    objU = r4.U();
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.compose.screen.host.composable.e(dVar, y2VarA);
                        r4.t0(objU);
                    }
                    ?? r16 = r4;
                    androidx.compose.animation.o.b(n0Var, n1.f(qVarA, (Function1) objU), f0VarA2, g0VarA2, null, androidx.compose.runtime.internal.g.d(1314115206, new androidx.compose.foundation.contextmenu.i(26, y2VarB, zVar), r4), r16, 196608, 16);
                    r16.s(false);
                    f4 = f2;
                    w0Var2 = w0Var;
                    i5 = 1;
                    nVar = nVar2;
                    snapshotStateList = snapshotStateList3;
                    dVar = dVar;
                    dVar2 = null;
                    r15 = r16;
                }
                objU7 = new e2(dVar, 2);
                r4.t0(objU7);
                androidx.compose.animation.g0 g0VarA3 = g0VarA.a(c0.s(w1VarI, (Function1) objU7));
                androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.f6881d);
                zG = r4.g(dVar) | r4.g(y2VarA);
                objU = r4.U();
                if (zG) {
                    objU = new in.swiggy.android.compose.screen.host.composable.e(dVar, y2VarA);
                    r4.t0(objU);
                } else {
                    objU = new in.swiggy.android.compose.screen.host.composable.e(dVar, y2VarA);
                    r4.t0(objU);
                }
                ?? r17 = r4;
                androidx.compose.animation.o.b(n0Var, n1.f(qVarA2, (Function1) objU), f0VarA2, g0VarA3, null, androidx.compose.runtime.internal.g.d(1314115206, new androidx.compose.foundation.contextmenu.i(26, y2VarB, zVar), r4), r17, 196608, 16);
                r17.s(false);
                f4 = f2;
                w0Var2 = w0Var;
                i5 = 1;
                nVar = nVar2;
                snapshotStateList = snapshotStateList3;
                dVar = dVar;
                dVar2 = null;
                r15 = r17;
            }
            r15.s(false);
            r15.s(i5);
            qVar2 = nVar;
            r14 = r15;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            r14 = i0Var;
        }
        y1 y1VarW = r14.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.r(list, f2, cVar, function1, qVar2, i2, 2);
        }
    }
}
