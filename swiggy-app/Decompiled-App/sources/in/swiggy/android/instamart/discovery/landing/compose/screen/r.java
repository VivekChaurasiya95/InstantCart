package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.l4;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f53863a = androidx.compose.ui.graphics.i0.c(4289119487L);
    public static final long b = androidx.compose.ui.graphics.i0.b(1151780095);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f53864c = androidx.compose.ui.graphics.i0.c(4293850879L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f53865d = androidx.compose.ui.graphics.i0.c(4293850879L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f53866e = androidx.compose.foundation.shape.g.b(12.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f53867f = androidx.compose.foundation.shape.g.b(11.0f);

    public static final void a(e eVar, boolean z, boolean z2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        boolean z3;
        e eVar2;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        androidx.compose.ui.n nVar;
        boolean z6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2094027568);
        int i3 = i2 | (i0Var.g(eVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_40dp);
            float fJ3 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_56dp);
            if (z) {
                fJ2 = fJ3;
            }
            y2 y2VarA = androidx.compose.animation.core.e.a(fJ2, androidx.compose.animation.core.c.i(200, 0, null, 6), "navImageSize", i0Var, 432, 8);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.e(nVar2, 1.0f), null, null, false, null, null, function0, 28);
            if (z2) {
                i0Var.j0(-1979139342);
                i0Var.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var.j0(-1979139042);
                float fJ4 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small);
                i0Var.s(false);
                f2 = fJ4;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarO, jQ1, u0Var);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.a(n2.o(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_small), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_56dp)), androidx.compose.foundation.shape.g.b(fJ)).then(z ? androidx.compose.foundation.p.d(nVar2, f53865d, u0Var) : nVar2), "image_container");
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6885h, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            if (z) {
                i0Var.j0(-1262890114);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(k0Var, f53866e), com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(f53863a)), new Pair(Float.valueOf(0.5f), new androidx.compose.ui.graphics.a0(b)), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j))}), null, 6);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarC);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
                f3 = 1.0f;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.k(k0Var, 1.0f), f53867f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(f53864c), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7009e)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 6);
                z5 = true;
                i0Var.s(true);
                z4 = false;
            } else {
                z4 = false;
                f3 = 1.0f;
                z5 = true;
                i0Var.j0(-1270260240);
            }
            i0Var.s(z4);
            eVar2 = eVar;
            if (StringsKt.T(eVar2.b)) {
                nVar = nVar2;
                z6 = false;
                i0Var.j0(-1270260240);
            } else {
                i0Var.j0(-1261746927);
                nVar = nVar2;
                coil.compose.l.a(eVar2.b, null, in.swiggy.android.widget.compose.kit.e.j(n2.o(nVar2, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                z6 = false;
            }
            i0Var.s(z6);
            i0Var.s(z5);
            z3 = z;
            b(i3 & 112, i0Var, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(n2.e(nVar, f3), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), EntityTileTextContainer.TITLE), eVar2.f53655a, z3);
            i0Var.s(z5);
            i0Var.s(z5);
        } else {
            z3 = z;
            eVar2 = eVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.d0(eVar2, z3, z2, function0, i2);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, boolean z) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1463273845);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(111716811, new n(z, str, qVar), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n(i2, 1, qVar, str, z);
        }
    }

    public static final void c(ArrayList arrayList, int i2, Function1 function1, androidx.compose.ui.q qVar, float f2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.ui.q qVar2;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1952249803);
        int i4 = i3 | (i0Var.i(arrayList) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | 3072 | (i0Var.d(f2) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var, 3);
            Integer numValueOf = Integer.valueOf(i2);
            int i5 = i4 & 112;
            boolean zG = (i5 == 32) | i0Var.g(d0VarA);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new CategoryListingSideNavKt$CategoryListingSideNav$1$1(i2, d0VarA, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, numValueOf, (Function2) objU);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = n2.c(n2.s(nVar, 76.0f), 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarC, wVar.Q1(), androidx.compose.ui.graphics.i0.b), "tab_rv");
            androidx.compose.foundation.layout.c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_large) + f2, 7);
            boolean zI = (i5 == 32) | i0Var.i(arrayList) | ((i4 & 896) == 256);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.g2(arrayList, i2, function1, 10);
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.lazy.s.a(qVarJ, d0VarA, c2VarC, null, null, null, false, null, (Function1) objU2, i0Var, 0, 504);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l4(arrayList, i2, function1, qVar2, f2, i3);
        }
    }
}
