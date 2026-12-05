package in.swiggy.android.widget.searchsuggestion.nudge.compose;

import android.content.Context;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.s0;
import coil.request.CachePolicy;
import coil.request.i;
import coil.request.k;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f78285a = androidx.compose.foundation.shape.g.b(12.0f);

    public static final void a(String str, Integer num, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1992886936);
        int i4 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(num) ? 32 : 16);
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.graphics.painter.c cVarA0 = null;
            Integer num2 = (num == null || num.intValue() == 0) ? null : num;
            if (num2 == null) {
                i0Var.j0(761976014);
            } else {
                i0Var.j0(761976015);
                cVarA0 = com.google.android.play.core.appupdate.b.A0(num2.intValue(), i0Var, 0);
            }
            i0Var.s(false);
            boolean zG = ((i4 & 14) == 4) | i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                i iVar = new i(context);
                iVar.f13340c = str;
                iVar.n = Boolean.TRUE;
                CachePolicy cachePolicy = CachePolicy.ENABLED;
                iVar.q = cachePolicy;
                iVar.p = cachePolicy;
                objU = iVar.b();
                i0Var.t0(objU);
            }
            k kVar = (k) objU;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.o(n.b, 65.0f), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
            androidx.compose.foundation.shape.f fVar = f78285a;
            q qVarA = androidx.compose.ui.draw.n.a(qVarJ, fVar);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarK = androidx.compose.foundation.layout.k.k(p.f(p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 0.7f, in.swiggy.android.dls.compose.theme.a.r0, fVar), 0.5f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarK);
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
            q qVarA2 = androidx.compose.ui.draw.n.a(n2.f3607c, fVar);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new e(i5);
                i0Var.t0(objU2);
            }
            i3 = 1;
            coil.compose.l.b(kVar, null, androidx.compose.ui.semantics.r.a(qVarA2, (Function1) objU2), cVarA0, cVarA0, cVarA0, null, null, null, o.f7679a, null, i0Var, 299056, 6, 15296);
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.track.v4.ui.orderinfo.widgets.j(i2, i3, num, str);
        }
    }

    public static final void b(int i2, m mVar, q qVar, String str) {
        boolean z;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1415543920);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new e(i4);
                i0Var.t0(objU);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVar, (Function1) objU), "animation_view");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarJ);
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
            i0Var.j0(385705519);
            if (StringsKt.T(str)) {
                i0Var.s(false);
                z2 = true;
            } else {
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, i0Var, 958);
                com.airbnb.lottie.j value = lVarG.getValue();
                if (value == null) {
                    i0Var.j0(386180251);
                    i0Var.s(false);
                    z = false;
                } else {
                    i0Var.j0(386180252);
                    boolean zG = i0Var.g(fVarA);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 22);
                        i0Var.t0(objU2);
                    }
                    z = false;
                    com.airbnb.lottie.compose.c.c(value, (Function0) objU2, n2.f3607c, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                i0Var.s(z);
                z2 = true;
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 18);
        }
    }

    public static final void c(b bVar, Function0 function0, q qVar, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-375363018);
        int i3 = (i0Var.g(bVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1472311021, new d(bVar, function0), i0Var), i0Var, 54, 0);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(bVar, function0, qVar2, i2, 23);
        }
    }

    public static final void d(b bVar, Function0 function0, m mVar, int i2) {
        String strZ;
        androidx.compose.ui.text.h hVar;
        b bVar2 = bVar;
        String str = bVar2.f78266e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-314433371);
        int i3 = i2 | (i0Var.g(bVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        n nVar = n.b;
        int i4 = i3 | (i0Var.g(nVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            boolean zG = i0Var.g(bVar2.f78264c);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            int i5 = f.f78277a[bVar2.f78267f.ordinal()];
            if (i5 == 1) {
                i0Var.j0(1839997869);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(a.search_suggestion_nudge_category_dineout, new Object[]{str}, i0Var);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(1839995193, i0Var, false);
                }
                i0Var.j0(1840003375);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(a.search_suggestion_nudge_category_instamart, new Object[]{str}, i0Var);
                i0Var.s(false);
            }
            String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(a.search_suggestion_nudge_accessibility_description, new Object[]{bVar2.f78265d, strZ}, i0Var);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, a.search_suggestion_nudge_action_select);
            String str2 = strZ;
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarJ);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarI = p.i(n2.e(nVar, 1.0f), lVar, null, false, null, null, function0, 28);
            boolean zG2 = i0Var.g(strZ2) | i0Var.g(strA) | ((i4 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.search.navigation.tabs.compose.h(4, strZ2, strA, function0);
                i0Var.t0(objU2);
            }
            q qVarJ2 = com.swiggy.gandalf.widgets.v2.h.j(i0Var, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU2), "container"), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            bVar2 = bVar;
            Integer num = bVar2.f78269h;
            if (num == null) {
                i0Var.j0(-655451872);
            } else {
                i0Var.j0(-655451871);
                r.a(p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 65.0f), "gradient_view"), androidx.compose.ui.graphics.i0.b(num.intValue()), f78285a), i0Var, 0);
            }
            i0Var.s(false);
            q qVarG = n2.g(n2.e(nVar, 1.0f), 65.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            a(bVar2.f78270i, bVar2.f78271j, i0Var, 0);
            q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(new r1(1.0f, true), "layout_suggestion_data");
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarJ3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            x.g(bVar2.f78265d, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), 1, null, 2, true, null, false, null, null, null, i0Var, 14180784, 0, 7968);
            i0Var.j0(-621843901);
            int iR = StringsKt.R(str2, str, 0, false, 6);
            if (str.length() != 0 && iR >= 0) {
                float fS0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).s0();
                s0 s0Var = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY3_NEUTRAL_BOLD, i0Var).f8379a;
                long j2 = s0Var.b;
                com.google.android.gms.dynamite.f.M(j2);
                long jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
                long j3 = s0Var.f8639h;
                com.google.android.gms.dynamite.f.M(j3);
                s0 s0VarA = s0.a(s0Var, 0L, jB, null, null, com.google.android.gms.internal.ads.a.b(fS0, j3, j3 & 1095216660480L), null, 65405);
                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                dVar.c(str2.substring(0, iR));
                int i6 = dVar.i(s0VarA);
                try {
                    dVar.c(str);
                    dVar.f(i6);
                    dVar.c(str2.substring(str.length() + iR));
                    hVar = dVar.j();
                    i0Var.s(false);
                } catch (Throwable th) {
                    dVar.f(i6);
                    throw th;
                }
            } else {
                hVar = new androidx.compose.ui.text.h(str2);
                i0Var.s(false);
            }
            x.d(in.swiggy.android.widget.compose.kit.e.j(nVar, "subtitle"), hVar, TextStyleV2.BODY2_NEUTRAL_REGULAR, bVar2.f78268g, 1, null, 2, true, null, null, false, i0Var, 14180736, 1824);
            i0Var = i0Var;
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(n2.o(androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 2.0f, 2), 34.0f), "layout_category_data");
            z0 z0VarD3 = r.d(gVar, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            q qVarD5 = j.d(i0Var, qVarJ4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
            b(48, i0Var, n2.f3607c, bVar2.f78272k);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(bVar2, function0, i2);
        }
    }
}
