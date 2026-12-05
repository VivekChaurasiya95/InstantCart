package in.swiggy.android.widget.rating.item.compose;

import androidx.compose.animation.o1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.material.r0;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.x4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import com.google.android.gms.dynamite.f;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.page.section.navigator.compose.c;
import in.swiggy.android.widget.rating.item.compose.kit.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f76569a = f.o0(10);
    public static final float b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f76570c = i0.b(1795162112);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f76571d = i0.c(2566914048L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f76572e = f.o0(19);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f76573f = i0.c(2582704373L);

    public static final void a(d dVar, Function1 function1, q qVar, m mVar, int i2) {
        q qVar2;
        Function2 function2;
        Function1 function3;
        Function2 function4;
        Function0 function0;
        boolean z;
        boolean z2;
        boolean z3;
        int i3 = dVar.f76582h;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(885290940);
        int i4 = i2 | (i0Var.g(dVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            qVar2 = n.b;
            q qVarE = n2.e(qVar2, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            int i5 = dVar.f76586l;
            boolean z4 = dVar.f76585k;
            float f2 = i5;
            q qVarO = k.o(k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(qVarE, jQ1, g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f2, 3))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.f76587m, 5);
            e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = k.f3587c;
            a0 a0VarA = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            int i6 = i4 & 14;
            int i7 = i4 & 112;
            b(dVar, function1, i0Var, i4 & 126);
            if (i3 > 0) {
                i0Var.j0(-1455192356);
                function2 = function7;
                function4 = function8;
                function0 = function5;
                function3 = function9;
                c(dVar, function1, k.o(qVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i6 | 384 | i7);
                z = false;
            } else {
                function2 = function7;
                function3 = function9;
                function4 = function8;
                function0 = function5;
                z = false;
                i0Var.j0(-1461341392);
            }
            i0Var.s(z);
            if (z4 != 0) {
                i0Var.j0(-1454984997);
                a.a(k.o(qVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 6);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-1461341392);
            }
            i0Var.s(z2);
            if (i3 <= 0 && !z4) {
                i0Var.j0(-1454704354);
                q qVarG = n2.g(qVar2, 12.0f);
                a0 a0VarA2 = z.a(dVar2, eVar, i0Var, z2 ? 1 : 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = j.d(i0Var, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function6);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function3);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
                z3 = true;
                i0Var.s(true);
                z2 = false;
            } else {
                z3 = true;
                i0Var.j0(-1461341392);
            }
            i0Var.s(z2);
            i0Var.s(z3);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(dVar, function1, qVar2, i2, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0230  */
    /* JADX WARN: Code duplicated, block: B:58:0x0238  */
    /* JADX WARN: Code duplicated, block: B:61:0x026d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0271  */
    /* JADX WARN: Code duplicated, block: B:65:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x02db  */
    /* JADX WARN: Code duplicated, block: B:69:0x02df  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:77:0x02f4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    public static final void b(d dVar, Function1 function1, m mVar, int i2) {
        int i3;
        Function1 function2;
        int i4;
        int i5;
        Function2 function3;
        q qVar;
        float f2;
        boolean z;
        ?? r2;
        Function0 function0;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objU;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(762540112);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(dVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            Object objU2 = i0Var.U();
            Function2 function10 = function9;
            Function2 function11 = function6;
            w0 w0Var = l.f6605a;
            if (objU2 == w0Var) {
                objU2 = t.p(new androidx.compose.ui.unit.m(0L));
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Function2 function12 = function7;
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            q qVarD2 = p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, 66.0f), g.b(12.0f)), f76573f, i0.b);
            int i6 = i3 & 112;
            int i7 = i3 & 14;
            boolean z5 = (i6 == 32) | (i7 == 4);
            Object objU3 = i0Var2.U();
            int i8 = 6;
            if (z5 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i8, function1, dVar);
                i0Var2.t0(objU3);
            }
            q qVarK = p.k(qVarD2, false, null, null, null, (Function0) objU3, 15);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(4, h1Var);
                i0Var2.t0(objU4);
            }
            q qVarH = f0.h(qVarK, (Function1) objU4);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.instamart_placeholder, i0Var2, 0);
            in.swiggy.android.dls.imageloading.a aVar = dVar.f76581g;
            if (aVar != null) {
                if (androidx.compose.ui.unit.m.b(((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a, 0L)) {
                    function3 = function5;
                    i5 = i6;
                    i4 = i7;
                    qVar = qVarH;
                    f2 = 66.0f;
                    z = false;
                } else {
                    i0Var2.j0(1957023931);
                    i0Var2 = i0Var2;
                    function4 = function4;
                    function10 = function10;
                    function11 = function11;
                    function12 = function12;
                    function3 = function5;
                    w0Var = w0Var;
                    i5 = i6;
                    i4 = i7;
                    function8 = function8;
                    r2 = 0;
                    f2 = 66.0f;
                    nVar = nVar;
                    coil.compose.l.b(in.swiggy.android.utils.toolargetool.d.C(aVar.f45171a.b((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a & 4294967295L), (int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a >> 32), dVar.f76580f), ImageBucket.MODERATE_HIGH, i0Var2, 48), dVar.f76578d, qVarH, cVarA0, cVarA0, null, null, null, null, o.f7679a, null, i0Var2, 36864, 6, 15328);
                    i0Var2.s(false);
                }
                n nVar2 = nVar;
                q qVarG = n2.g(k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2);
                e eVar = androidx.compose.ui.b.f6890m;
                a0 a0VarA = z.a(k.f3591g, eVar, i0Var2, 6);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD3 = j.d(i0Var2, qVarG);
                i0Var2.n0();
                if (i0Var2.S) {
                    function0 = function4;
                    i0Var2.l(function0);
                } else {
                    function0 = function4;
                    i0Var2.w0();
                }
                Function2 function13 = function3;
                androidx.compose.runtime.j.r(i0Var2, a0VarA, function13);
                Function2 function14 = function11;
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function14);
                Function2 function15 = function12;
                Function1 function16 = function8;
                androidx.activity.a.u(iHashCode2, i0Var2, function15, i0Var2, function16);
                Function2 function17 = function10;
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function17);
                a0 a0VarA2 = z.a(k.f3587c, eVar, i0Var2, r2);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD4 = j.d(i0Var2, nVar2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, function13);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function14);
                androidx.activity.a.u(iHashCode3, i0Var2, function15, i0Var2, function16);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function17);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                x.g(dVar.f76578d, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar2, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                x.g(dVar.f76579e, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                i0Var = i0Var3;
                i0Var.s(true);
                int i9 = dVar.f76582h;
                if (i5 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objU = i0Var.U();
                if (!z4 || objU == w0Var) {
                    function2 = function1;
                    objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(25, function2, dVar);
                    i0Var.t0(objU);
                } else {
                    function2 = function1;
                }
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.f(i9, (Function1) objU, null, 0, i0Var, 0, 12);
                i0Var.s(true);
                i0Var.s(true);
            } else {
                i4 = i7;
                i5 = i6;
                function3 = function5;
                qVar = qVarH;
                f2 = 66.0f;
                z = false;
            }
            i0Var2.j0(1956829096);
            p.a(cVarA0, dVar.f76578d, qVar, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
            i0Var2.s(z);
            r2 = z;
            n nVar3 = nVar;
            q qVarG2 = n2.g(k.o(nVar3, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2);
            e eVar2 = androidx.compose.ui.b.f6890m;
            a0 a0VarA3 = z.a(k.f3591g, eVar2, i0Var2, 6);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            q qVarD5 = j.d(i0Var2, qVarG2);
            i0Var2.n0();
            if (i0Var2.S) {
                function0 = function4;
                i0Var2.l(function0);
            } else {
                function0 = function4;
                i0Var2.w0();
            }
            Function2 function18 = function3;
            androidx.compose.runtime.j.r(i0Var2, a0VarA3, function18);
            Function2 function19 = function11;
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function19);
            Function2 function110 = function12;
            Function1 function111 = function8;
            androidx.activity.a.u(iHashCode4, i0Var2, function110, i0Var2, function111);
            Function2 function112 = function10;
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function112);
            a0 a0VarA4 = z.a(k.f3587c, eVar2, i0Var2, r2);
            int iHashCode5 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
            q qVarD6 = j.d(i0Var2, nVar3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA4, function18);
            androidx.compose.runtime.j.r(i0Var2, kVarM5, function19);
            androidx.activity.a.u(iHashCode5, i0Var2, function110, i0Var2, function111);
            androidx.compose.runtime.j.r(i0Var2, qVarD6, function112);
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            x.g(dVar.f76578d, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar3, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var4, 1600944, 0, 8096);
            x.g(dVar.f76579e, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var4, 1600944, 0, 8096);
            i0Var = i0Var4;
            i0Var.s(true);
            int i10 = dVar.f76582h;
            if (i5 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objU = i0Var.U();
            if (z4) {
                function2 = function1;
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(25, function2, dVar);
                i0Var.t0(objU);
            } else {
                function2 = function1;
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(25, function2, dVar);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.f(i10, (Function1) objU, null, 0, i0Var, 0, 12);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            function2 = function1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(dVar, function2, i2, 8);
        }
    }

    public static final void c(d dVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1575446554);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zG = i0Var.g(dVar.f76577c);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = t.p(dVar.f76583i);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            r0 r0VarE = x4.e(f.b0(i0Var).j(), f.b0(i0Var).I(), f.b0(i0Var).I(), f76570c, f.b0(i0Var).I(), f76571d, i0Var, 1998742);
            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_MEDIUM, i0Var), 0L, 0L, null, null, 0L, 0, f76572e, null, null, 16646143);
            b1 b1VarF = b1.f(b1VarB, ((androidx.compose.ui.graphics.a0) r0VarE.c(true, i0Var).getValue()).f7017a, 0L, null, null, 0L, null, 0, 0L, 16777214);
            androidx.compose.foundation.shape.f fVarB = g.b(12.0f);
            r5 r5Var = (r5) i0Var.k(s5.b);
            androidx.compose.material.f0.i(null, new r5(r5Var.f5925a, r5Var.b, r5Var.f5926c, r5Var.f5927d, r5Var.f5928e, r5Var.f5929f, b1VarB, r5Var.f5931h, r5Var.f5932i, r5Var.f5933j, r5Var.f5934k, b1.b(b1VarB, 0L, f76569a, androidx.compose.ui.text.font.t.f8453g, null, 0L, 0, androidx.compose.ui.unit.o.f8739c, null, null, 16646137), r5Var.f5936m), null, androidx.compose.runtime.internal.g.d(469104274, new in.swiggy.android.compose.instamart.giftcard.orders.ui.f(qVar, r0VarE, h1Var, function1, dVar, b1VarF, lVar, fVarB, o1.a(((androidx.compose.ui.graphics.a0) r0VarE.b(true, false, lVar, i0Var, 438).getValue()).f7017a, null, "review_hint_color", i0Var, 384, 10)), i0Var), i0Var, 3072, 5);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(dVar, function1, qVar, i2, 16);
        }
    }
}
