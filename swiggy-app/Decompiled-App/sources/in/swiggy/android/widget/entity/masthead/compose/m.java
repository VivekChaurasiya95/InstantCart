package in.swiggy.android.widget.entity.masthead.compose;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.s;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.pager.f0;
import androidx.compose.foundation.pager.k0;
import androidx.compose.material.y;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.entity.masthead.compose.kit.MastheadBadgeShape;
import in.swiggy.android.widget.entity.masthead.compose.kit.MastheadVariant;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f71356a = new s(0.47f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.23f, 1.38f);

    public static final void a(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, int i2, boolean z, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i3) {
        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1366269884);
        int i4 = i3 | (i0Var.g(iVar) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            in.swiggy.android.widget.entity.masthead.compose.kit.n nVar = iVar.o;
            List list = iVar.f71315e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            if (nVar != null) {
                i0Var.j0(859257842);
                q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f, 2);
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                Function2 function4 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
                Function2 function5 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function5);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function6 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
                Function1 function7 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function7);
                Function2 function8 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function8);
                q(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_expand, i0Var, 0), 12.0f, function1, i0Var, 56 | ((i4 >> 6) & 896));
                n1.a(i0Var, n2.s(nVar2, 8.0f));
                q(com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.dls.i.dls_ic_mute_20dp : in.swiggy.android.dls.i.dls_ic_unmute_20dp, i0Var, 0), 16.0f, function2, i0Var, 56 | ((i4 >> 9) & 896));
                n1.a(i0Var, new r1(1.0f, true));
                q qVarN = androidx.compose.foundation.layout.k.n(p.k(p.d(androidx.compose.ui.draw.n.a(nVar2, androidx.compose.foundation.shape.g.b(33.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slateAlpha75), u0Var), false, null, null, null, function0, 15), 12.0f, 6.0f, 12.0f, 6.0f);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
                String string = context.getString(in.swiggy.dls.componentkit.l.dls_ck_view_gallery);
                string.getClass();
                x.g(string, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                a1.x(i0Var, true, true, false);
                iVar2 = iVar;
            } else {
                iVar2 = iVar;
                if (!iVar2.f71322l || list.size() <= 1) {
                    i0Var.j0(836741054);
                } else {
                    i0Var.j0(861030701);
                    q qVarK = androidx.compose.foundation.layout.k.k(p.f(p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 8.0f, 3), androidx.compose.foundation.shape.g.b(6.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_white_83_percent), u0Var), 1.5f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_white_13_percent), androidx.compose.foundation.shape.g.b(6.0f)), 6.0f);
                    i2 i2VarA3 = g2.a(fVar2, fVar, i0Var, 48);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function9 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function9);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.image_counter_size_24px, i0Var, 0), null, n2.o(nVar2, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    x.g(((i2 % list.size()) + 1) + RemoteSettings.FORWARD_SLASH_STRING + list.size(), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
                    i0Var = i0Var;
                    i0Var.s(true);
                }
                i0Var.s(false);
            }
        } else {
            iVar2 = iVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(iVar2, i2, z, function0, function1, function2, i3, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    public static final void b(in.swiggy.android.widget.entity.masthead.compose.kit.j jVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r5;
        i0 i0Var;
        long jA;
        boolean z;
        i0 i0Var2;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1189687566);
        int i3 = (i0Var3.i(jVar) ? 4 : 2) | i2 | (i0Var3.g(qVar) ? 32 : 16);
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = jVar.f71325c;
            String str2 = jVar.f71324a;
            List list = jVar.f71326d;
            boolean zG = i0Var3.g(str);
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = v(jVar.f71325c);
                i0Var3.t0(objU);
            }
            a0 a0Var = (a0) objU;
            if (a0Var == null) {
                i0Var3.j0(-828442941);
                i0Var3.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var3, false, (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var3.j0(-828446909);
                i0Var3.s(false);
                jA = a0Var.f7017a;
            }
            boolean zG2 = i0Var3.g(list);
            Object objU2 = i0Var3.U();
            Object obj = objU2;
            if (zG2 || objU2 == w0Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a0 a0VarV = v((String) it.next());
                    if (a0VarV != null) {
                        arrayList.add(a0VarV);
                    }
                }
                i0Var3.t0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            boolean z2 = jVar.b == MastheadBadgeShape.CIRCLE;
            Object objU3 = i0Var3.U();
            if (objU3 == w0Var) {
                objU3 = t.p(Float.valueOf(jVar.f71331i ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f));
                i0Var3.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            long j2 = jA;
            boolean z3 = z2;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Number) h1Var.getValue()).floatValue(), androidx.compose.animation.core.c.i(800, 0, f71356a, 2), "badge_scale", null, i0Var3, 3120, 20);
            Unit unit = Unit.f87273a;
            Object objU4 = i0Var3.U();
            if (objU4 == w0Var) {
                objU4 = new EntityMastheadRendererKt$CalloutBadge$1$1(h1Var, null);
                i0Var3.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var3, unit, (Function2) objU4);
            q qVarO = n2.o(qVar, 72.0f);
            boolean zG3 = ((i3 & 14) == 4 || i0Var3.i(jVar)) | i0Var3.g(y2VarB);
            Object objU5 = i0Var3.U();
            if (zG3 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(6, jVar, y2VarB);
                i0Var3.t0(objU5);
            }
            q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU5);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarB = wVar.b(nVar);
            boolean zH = i0Var3.h(z3) | i0Var3.f(j2) | i0Var3.i(list2);
            Object objU6 = i0Var3.U();
            if (zH || objU6 == w0Var) {
                objU6 = new androidx.compose.foundation.text.selection.i(j2, list2, z3);
                i0Var3.t0(objU6);
            }
            f2.c(qVarB, (Function1) objU6, i0Var3, 0);
            if (str2 == null || StringsKt.T(str2)) {
                z = false;
                i0Var3.j0(-984170634);
                i0Var2 = i0Var3;
            } else {
                i0Var3.j0(-926028212);
                coil.compose.l.a(u(str2, 44.0f, 44.0f, i0Var3), null, n2.o(nVar, 44.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var3, 1573296, 952);
                i0Var2 = i0Var3;
                z = false;
            }
            i0Var2.s(z);
            i0Var2.s(true);
            r5 = z;
            i0Var = i0Var2;
        } else {
            r5 = 0;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(jVar, qVar, i2, r5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(in.swiggy.android.widget.entity.masthead.compose.kit.j jVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        long jA;
        int i3;
        String str = jVar.f71329g;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1435239928);
        int i4 = i2 | (i0Var2.i(jVar) ? 4 : 2);
        if (i0Var2.Z(i4 & 1, (i4 & 3) != 2)) {
            boolean zG = i0Var2.g(str);
            Object objU = i0Var2.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = v(str);
                i0Var2.t0(objU);
            }
            a0 a0Var = (a0) objU;
            if (a0Var == null) {
                i0Var2.j0(581075113);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(581071083);
                i0Var2.s(false);
                jA = a0Var.f7017a;
            }
            Object objU2 = i0Var2.U();
            if (objU2 == obj) {
                objU2 = com.airbnb.lottie.compose.a.c(!jVar.f71330h, i0Var2);
            }
            h1 h1Var = (h1) objU2;
            float f2 = ((Boolean) h1Var.getValue()).booleanValue() ? 0.0f : -400.0f;
            s sVar = f71356a;
            long j2 = jA;
            Object objB = androidx.compose.animation.core.e.b(f2, androidx.compose.animation.core.c.i(800, 0, sVar, 2), "callout_text", null, i0Var2, 3120, 20);
            Object objB2 = androidx.compose.animation.core.e.b(((Boolean) h1Var.getValue()).booleanValue() ? 1.0f : 0.0f, androidx.compose.animation.core.c.i(800, 0, sVar, 2), "callout_alpha", null, i0Var2, 3120, 20);
            Unit unit = Unit.f87273a;
            Object objU3 = i0Var2.U();
            if (objU3 == obj) {
                objU3 = new EntityMastheadRendererKt$CalloutBanner$1$1(h1Var, null);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU3);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarF = p.f(p.d(androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), 32.0f), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), j2, androidx.compose.ui.graphics.i0.b), 2.0f, a0.f7009e, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6881d, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarF);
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
            String str2 = jVar.f71327e;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = jVar.f71328f;
            q qVarN = androidx.compose.foundation.layout.k.n(nVar, 70.0f, 8.0f, 8.0f, 8.0f);
            boolean zG2 = i0Var2.g(objB) | ((i4 & 14) == 4 || i0Var2.i(jVar)) | i0Var2.g(objB2);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == obj) {
                i3 = 1;
                objU4 = new in.swiggy.android.widget.dish.compose.factory.j(i3, jVar, objB, objB2);
                i0Var2.t0(objU4);
            } else {
                i3 = 1;
            }
            x.g(str2, textStyleV2, textColor, androidx.compose.ui.graphics.i0.h(qVarN, (Function1) objU4), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
            i0 i0Var3 = i0Var2;
            i0Var3.s(i3);
            i0Var = i0Var3;
        } else {
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(jVar, i2, 28);
        }
    }

    public static final void d(q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1047392578);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slate45);
            q qVarG = n2.g(qVar, 2.0f);
            boolean zF = i0Var.f(jN);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(jN, 26);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 13);
        }
    }

    public static final void e(q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-711443260);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            r.a(p.d(n2.g(n2.e(qVar, 1.0f), 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_card_stroke_color), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 12);
        }
    }

    public static final void f(final in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2104377209);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = i2 & 384;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? 256 : 128;
        }
        int i5 = i3;
        final int i6 = 1;
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            in.swiggy.android.widget.entity.masthead.compose.kit.l lVar = iVar.I;
            String str = iVar.p;
            if (lVar == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.entity.masthead.compose.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            int i8 = i2;
                            Function1 function3 = function1;
                            in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2 = iVar;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i7) {
                                case 0:
                                    m.f(iVar2, function3, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                default:
                                    m.f(iVar2, function3, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                final int i7 = context.getResources().getDisplayMetrics().widthPixels;
                boolean zG = i0Var.g(str);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = v(str);
                    i0Var.t0(objU);
                }
                a0 a0Var = (a0) objU;
                if (a0Var == null) {
                    i0Var.j0(-623080758);
                    i0Var.j0(468356887);
                    jA = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i0Var.j0(-623084602);
                    i0Var.s(false);
                    jA = a0Var.f7017a;
                }
                q qVarD = p.d(n2.e(nVar, 1.0f), jA, androidx.compose.ui.graphics.i0.b);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                z2.a(n2.e(nVar, 1.0f), null, false, androidx.compose.runtime.internal.g.d(227532589, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.entity.masthead.compose.c
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        String str2;
                        androidx.compose.ui.g gVar;
                        Context context2;
                        Function1 function3;
                        Function2 function4;
                        boolean z;
                        androidx.compose.foundation.layout.w wVar;
                        i0 i0Var2;
                        Function1 function5;
                        w0 w0Var;
                        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2;
                        i0 i0Var3;
                        boolean z2;
                        boolean z3;
                        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar3 = iVar;
                        List list = iVar3.f71315e;
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        i0 i0Var4 = (i0) mVar2;
                        if (i0Var4.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float fD = yVar.d() - 32.0f;
                            float f2 = fD / 0.75f;
                            float f3 = 90.0f + f2;
                            int iS = ((androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h)).S(f3);
                            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                            q qVarG = n2.g(n2.e(nVar2, 1.0f), f3);
                            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                            z0 z0VarD = r.d(gVar2, false);
                            int iHashCode2 = Long.hashCode(i0Var4.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                            q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarG);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function6 = androidx.compose.ui.node.f.b;
                            i0Var4.n0();
                            if (i0Var4.S) {
                                i0Var4.l(function6);
                            } else {
                                i0Var4.w0();
                            }
                            Function2 function7 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var4, z0VarD, function7);
                            Function2 function8 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var4, kVarM2, function8);
                            Integer numValueOf = Integer.valueOf(iHashCode2);
                            Function2 function9 = androidx.compose.ui.node.f.f7800j;
                            androidx.compose.runtime.j.r(i0Var4, numValueOf, function9);
                            Function1 function10 = androidx.compose.ui.node.f.f7801k;
                            androidx.compose.runtime.j.q(i0Var4, function10);
                            Function2 function11 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var4, qVarD3, function11);
                            in.swiggy.android.widget.entity.masthead.compose.kit.n nVar3 = iVar3.o;
                            String str3 = (String) CollectionsKt.firstOrNull(list);
                            if (str3 == null) {
                                str2 = nVar3 != null ? nVar3.b : null;
                            } else {
                                str2 = str3;
                            }
                            Context context3 = context;
                            if (str2 == null || StringsKt.T(str2)) {
                                gVar = gVar2;
                                context2 = context3;
                                function3 = function10;
                                function4 = function9;
                                z = false;
                                i0Var4.j0(501112379);
                            } else {
                                i0Var4.j0(515497340);
                                coil.request.i iVar4 = new coil.request.i(context3);
                                iVar4.f13340c = in.swiggy.android.widget.compose.kit.r.a(i7, iS, 240, BusinessLine.Dineout, str2, false, false, false, false);
                                iVar4.d(true);
                                gVar = gVar2;
                                function4 = function9;
                                function3 = function10;
                                context2 = context3;
                                coil.compose.l.a(iVar4.b(), null, androidx.compose.ui.draw.a.a(com.google.android.gms.ads.y.j(n2.f3607c, 0.5f), 24.0f), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var4, 1573296, 952);
                                i0Var4 = i0Var4;
                                z = false;
                            }
                            i0Var4.s(z);
                            q qVarG2 = n2.g(n2.e(nVar2, 1.0f), 120.0f);
                            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.b;
                            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                            q qVarA = wVar2.a(qVarG2, gVar3);
                            long j2 = a0.b;
                            r.a(p.c(qVarA, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new a0(a0.c(0.4f, j2, 14)), new a0(a0.c(0.2f, j2, 14)), new a0(a0.f7014j)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var4, 0);
                            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                            q qVarF = p.f(androidx.compose.ui.draw.n.a(n2.g(n2.s(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar2.a(nVar2, androidx.compose.ui.b.f6885h)), fD), f2), fVarB), 2.0f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, in.swiggy.dls.componentkit.d.dls_ck_card_stroke_color), fVarB);
                            z0 z0VarD2 = r.d(gVar, false);
                            int iHashCode3 = Long.hashCode(i0Var4.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                            q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarF);
                            i0Var4.n0();
                            if (i0Var4.S) {
                                i0Var4.l(function6);
                            } else {
                                i0Var4.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var4, z0VarD2, function7);
                            androidx.compose.runtime.j.r(i0Var4, kVarM3, function8);
                            androidx.activity.a.u(iHashCode3, i0Var4, function4, i0Var4, function3);
                            androidx.compose.runtime.j.r(i0Var4, qVarD4, function11);
                            androidx.compose.foundation.pager.c cVarT = m.t(list.size(), i0Var4);
                            Function1 function12 = function1;
                            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                            if (nVar3 != 0) {
                                i0Var4.j0(1247010239);
                                boolean z4 = nVar3.f71353d;
                                boolean zG2 = i0Var4.g(function12);
                                Object objU2 = i0Var4.U();
                                if (zG2 || objU2 == w0Var2) {
                                    objU2 = new in.swiggy.address.formV2.ui.common.d(27, function12);
                                    i0Var4.t0(objU2);
                                }
                                o.a(nVar3, z4, (Function0) objU2, n2.f3607c, i0Var4, 3072);
                                i0Var4.s(false);
                                wVar = wVar2;
                                w0Var = w0Var2;
                                i0Var2 = i0Var4;
                                function5 = function3;
                                iVar2 = iVar3;
                            } else {
                                wVar = wVar2;
                                i0Var4.j0(1247361810);
                                boolean zG3 = i0Var4.g(function12);
                                Object objU3 = i0Var4.U();
                                if (zG3 || objU3 == w0Var2) {
                                    objU3 = new in.swiggy.address.formV2.ui.common.d(28, function12);
                                    i0Var4.t0(objU3);
                                }
                                i0Var2 = i0Var4;
                                function5 = function3;
                                w0Var = w0Var2;
                                iVar2 = iVar3;
                                m.l(iVar2, cVarT, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Function0) objU3, n2.f3607c, i0Var2, 199680);
                                i0Var2.s(false);
                            }
                            String str4 = iVar2.f71323m;
                            if (str4 == null || StringsKt.T(str4)) {
                                i0Var3 = i0Var2;
                                z2 = true;
                                z3 = false;
                                i0Var3.j0(1230789272);
                            } else {
                                i0Var2.j0(1247894514);
                                q qVarD5 = p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.k(wVar.a(nVar2, androidx.compose.ui.b.f6886i), 12.0f), androidx.compose.foundation.shape.g.b(33.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.dls.g.slateAlpha75), androidx.compose.ui.graphics.i0.b);
                                boolean zG4 = i0Var2.g(function12);
                                Object objU4 = i0Var2.U();
                                if (zG4 || objU4 == w0Var) {
                                    objU4 = new in.swiggy.android.widget.menu.filter.badge.compose.a(1, function12);
                                    i0Var2.t0(objU4);
                                }
                                q qVarL = androidx.compose.foundation.layout.k.l(p.k(qVarD5, false, null, null, null, (Function0) objU4, 15), 12.0f, 6.0f);
                                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                                int iHashCode4 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                                q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarL);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function6);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA, function7);
                                androidx.compose.runtime.j.r(i0Var2, kVarM4, function8);
                                androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function5);
                                androidx.compose.runtime.j.r(i0Var2, qVarD6, function11);
                                String string = context2.getString(in.swiggy.dls.componentkit.l.dls_ck_gallery);
                                string.getClass();
                                i0 i0Var5 = i0Var2;
                                x.g(string, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var5, 432, 0, 8184);
                                i0Var3 = i0Var5;
                                z2 = true;
                                i0Var3.s(true);
                                z3 = false;
                            }
                            i0Var3.s(z3);
                            i0Var3.s(z2);
                            i0Var3.s(z2);
                        } else {
                            i0Var4.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 3078, 6);
                i(lVar, function1, i0Var, i5 & 112);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 0;
            function2 = new Function2() { // from class: in.swiggy.android.widget.entity.masthead.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i8;
                    int i10 = i2;
                    Function1 function3 = function1;
                    in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2 = iVar;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            m.f(iVar2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                        default:
                            m.f(iVar2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void g(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, in.swiggy.android.widget.compose.kit.y yVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-919233266);
        int i3 = (i0Var.g(iVar) ? 4 : 2) | i2 | (i0Var.g(yVar) ? 32 : 16) | 384;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.dish.compose.a(yVar, 1);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            if (iVar.f71314d == MastheadVariant.EVENT_V3 && iVar.I != null) {
                i0Var.j0(-166358779);
                f(iVar, function1, i0Var, i3 & 910);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b(iVar, yVar, i2);
                    return;
                }
                return;
            }
            i0Var.j0(-176035212);
            i0Var.s(false);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            z2.a(n2.e(nVar, 1.0f), null, false, androidx.compose.runtime.internal.g.d(-850582664, new i(i4, iVar, function1), i0Var), i0Var, 3072, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.feature.landing.service.b(iVar, yVar, qVar2, i2, 16);
        }
    }

    public static final void h(int i2, int i3, androidx.compose.runtime.m mVar, String str, Function0 function0) {
        Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-870662912);
        int i4 = (i0Var.g(str) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            q qVarK = p.k(n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 32.0f), false, null, null, null, function0, 15);
            function1 = function0;
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(-610809018);
                p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i4 >> 3) & 14), null, qVarK, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                i0Var.s(false);
            } else {
                i0Var.j0(-611041983);
                coil.compose.l.a(u(str, 32.0f, 32.0f, i0Var), null, qVarK, null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
        } else {
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str, i2, function1, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0342  */
    /* JADX WARN: Code duplicated, block: B:105:0x0348  */
    /* JADX WARN: Code duplicated, block: B:108:0x0397  */
    /* JADX WARN: Code duplicated, block: B:114:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:129:0x0414  */
    /* JADX WARN: Code duplicated, block: B:131:0x0417  */
    /* JADX WARN: Code duplicated, block: B:133:0x041f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0422  */
    /* JADX WARN: Code duplicated, block: B:137:0x0428  */
    /* JADX WARN: Code duplicated, block: B:138:0x042b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0430  */
    /* JADX WARN: Code duplicated, block: B:144:0x0454  */
    /* JADX WARN: Code duplicated, block: B:69:0x0258  */
    /* JADX WARN: Code duplicated, block: B:71:0x0266  */
    /* JADX WARN: Code duplicated, block: B:73:0x026a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0292  */
    /* JADX WARN: Code duplicated, block: B:77:0x0296  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x030a  */
    /* JADX WARN: Code duplicated, block: B:85:0x030e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0328  */
    /* JADX WARN: Code duplicated, block: B:95:0x032e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0336  */
    /* JADX WARN: Code duplicated, block: B:99:0x033b  */
    public static final void i(in.swiggy.android.widget.entity.masthead.compose.kit.l lVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function2;
        Function2 function3;
        Function2 function4;
        String str;
        androidx.compose.ui.n nVar;
        float f2;
        Function2 function5;
        androidx.compose.ui.e eVar;
        boolean z;
        androidx.compose.foundation.layout.f fVar;
        androidx.compose.ui.f fVar2;
        int i4;
        Function2 function6;
        Function2 function7;
        Function1 function8;
        androidx.compose.foundation.layout.d dVar;
        boolean z2;
        boolean z3;
        androidx.compose.ui.n nVar2;
        boolean z4;
        boolean z5;
        boolean z6;
        String str2;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        TextColor textColor;
        String str3;
        String str4;
        TextStyleV2 textStyleV4;
        TextColor textColor2;
        int i5;
        w0 w0Var;
        int i6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        lVar = lVar;
        androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(393151010);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? i0Var.g(lVar) : i0Var.i(lVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i7 = i3;
        if (i0Var.Z(i7 & 1, (i7 & 19) != 18)) {
            boolean z14 = lVar.o;
            String str5 = lVar.f71341h;
            String str6 = lVar.f71342i;
            String str7 = lVar.f71340g;
            boolean z15 = lVar.f71345l;
            boolean z16 = lVar.f71344k;
            boolean z17 = lVar.f71343j;
            String str8 = lVar.f71338e;
            TextColor textColor3 = lVar.q;
            TextStyleV2 textStyleV5 = lVar.p;
            String str9 = lVar.f71335a;
            TextStyleV2 textStyleV6 = textStyleV5;
            String str10 = lVar.f71337d;
            String str11 = lVar.f71336c;
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var2) {
                objU = com.facebook.appevents.c.I0(TextStyle.HEADER5);
                i0Var.t0(objU);
            }
            TextStyleV2 textStyleV7 = (TextStyleV2) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var2) {
                objU2 = com.facebook.appevents.c.I0(TextStyle.HEADER2);
                i0Var.t0(objU2);
            }
            TextStyleV2 textStyleV8 = (TextStyleV2) objU2;
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar3, 1.0f), 16.0f, 16.0f);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            TextColor textColor4 = textColor3;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar2, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function10);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function13);
            if (z14) {
                i0Var.j0(1909212525);
                String upperCase = str9.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                if (textStyleV6 == null) {
                    textStyleV6 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                }
                if (textColor4 == null) {
                    textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                str = str10;
                function3 = function13;
                function4 = function10;
                x.g(upperCase, textStyleV6, textColor4, androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 3, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8064);
                i0Var = i0Var;
                e(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 6);
                i0Var.s(false);
                nVar = nVar3;
            } else {
                function3 = function13;
                function4 = function10;
                str = str10;
                i0Var.j0(1909856333);
                nVar = nVar3;
                x.g(str9, textStyleV6 == null ? TextStyleV2.HEADER2_NEUTRAL_BLACK : textStyleV6, textColor4 == null ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : textColor4, androidx.compose.foundation.layout.k.o(nVar3, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 3, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            }
            boolean z18 = r22 == 0 || StringsKt.T(str11);
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            if (z18) {
                if (str == null || StringsKt.T(str)) {
                    i0Var.j0(1871791402);
                    i0Var.s(false);
                    function4 = function4;
                    fVar = fVar4;
                    z6 = false;
                    fVar2 = fVar3;
                    function6 = function11;
                    eVar = eVar2;
                    function8 = function12;
                    function7 = function3;
                    dVar = dVar2;
                    function9 = function9;
                    nVar2 = nVar;
                    lVar = lVar;
                } else {
                    i0Var.j0(1910404351);
                    q qVarE = n2.e(nVar, 1.0f);
                    if (r20 != 0) {
                        f2 = 24.0f;
                    } else {
                        f2 = 12.0f;
                    }
                    q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    i2 i2VarA = g2.a(fVar4, androidx.compose.ui.b.f6887j, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r33);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function9);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function11, i0Var, r34);
                    function5 = function3;
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    j(lVar.b, i0Var, 0);
                    r1 r1Var = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA2 = z.a(r32, r30, i0Var, 0);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, r1Var);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r33);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function9);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                    androidx.activity.a.u(iHashCode3, i0Var, function11, i0Var, r34);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                    i2 i2VarA2 = g2.a(fVar4, fVar3, i0Var, 48);
                    eVar = r30;
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r33);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, function9);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
                    androidx.activity.a.u(iHashCode4, i0Var, function11, i0Var, r34);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                    if (r22 != 0) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (z) {
                        fVar = fVar4;
                        fVar2 = fVar3;
                        i4 = -1227897926;
                        function6 = function11;
                        function7 = function5;
                        function8 = r34;
                        dVar = r32;
                        z2 = false;
                        i0Var.j0(-1227897926);
                    } else {
                        i0Var.j0(-1188887712);
                        if (r22 == 0) {
                            str4 = "";
                        } else {
                            str4 = r22;
                        }
                        textStyleV4 = lVar.r;
                        if (textStyleV4 == null) {
                            textStyleV4 = textStyleV7;
                        }
                        textColor2 = lVar.s;
                        if (textColor2 == null) {
                            textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        i0 i0Var2 = i0Var;
                        fVar = fVar4;
                        dVar = r32;
                        function6 = function11;
                        function8 = r34;
                        function7 = function5;
                        fVar2 = fVar3;
                        i4 = -1227897926;
                        x.g(str4, textStyleV4, textColor2, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8104);
                        i0Var = i0Var2;
                        z2 = false;
                    }
                    i0Var.s(z2);
                    if (str8 != 0) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        nVar2 = nVar;
                        z4 = false;
                        i0Var.j0(i4);
                    } else {
                        i0Var.j0(-1188322117);
                        if (str8 == 0) {
                            str3 = "";
                        } else {
                            str3 = str8;
                        }
                        nVar2 = nVar;
                        i0 i0Var3 = i0Var;
                        x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var3, 28080, 0, 8160);
                        i0Var = i0Var3;
                        z4 = false;
                    }
                    i0Var.s(z4);
                    i0Var.s(true);
                    if (str != null) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        z6 = false;
                        i0Var.j0(-1548960930);
                    } else {
                        i0Var.j0(-1508894329);
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        textStyleV2 = lVar.t;
                        if (textStyleV2 == null) {
                            textStyleV3 = textStyleV8;
                        } else {
                            textStyleV3 = textStyleV2;
                        }
                        textColor = lVar.u;
                        if (textColor == null) {
                            textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        }
                        i0 i0Var4 = i0Var;
                        x.g(str2, textStyleV3, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var4, 0, 0, 8184);
                        i0Var = i0Var4;
                        z6 = false;
                    }
                    i0Var.s(z6);
                    a1.x(i0Var, true, true, z6);
                }
            } else {
                i0Var.j0(1910404351);
                q qVarE2 = n2.e(nVar, 1.0f);
                if (r20 != 0) {
                    f2 = 24.0f;
                } else {
                    f2 = 12.0f;
                }
                q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA3 = g2.a(fVar4, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(r33);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA3, function9);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function4);
                androidx.activity.a.u(iHashCode5, i0Var, function11, i0Var, r34);
                function5 = function3;
                androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
                j(lVar.b, i0Var, 0);
                r1 r1Var2 = new r1(1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA3 = z.a(r32, r30, i0Var, 0);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var, r1Var2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(r33);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, function9);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function4);
                androidx.activity.a.u(iHashCode6, i0Var, function11, i0Var, r34);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function5);
                i2 i2VarA4 = g2.a(fVar4, fVar3, i0Var, 48);
                eVar = r30;
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                q qVarD7 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(r33);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA4, function9);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function4);
                androidx.activity.a.u(iHashCode7, i0Var, function11, i0Var, r34);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function5);
                if (r22 != 0 || StringsKt.T(r22)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i0Var.j0(-1188887712);
                    if (r22 == 0) {
                        str4 = "";
                    } else {
                        str4 = r22;
                    }
                    textStyleV4 = lVar.r;
                    if (textStyleV4 == null) {
                        textStyleV4 = textStyleV7;
                    }
                    textColor2 = lVar.s;
                    if (textColor2 == null) {
                        textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    i0 i0Var5 = i0Var;
                    fVar = fVar4;
                    dVar = r32;
                    function6 = function11;
                    function8 = r34;
                    function7 = function5;
                    fVar2 = fVar3;
                    i4 = -1227897926;
                    x.g(str4, textStyleV4, textColor2, null, 1, null, 2, false, null, false, null, null, null, i0Var5, 1597440, 0, 8104);
                    i0Var = i0Var5;
                    z2 = false;
                } else {
                    fVar = fVar4;
                    fVar2 = fVar3;
                    i4 = -1227897926;
                    function6 = function11;
                    function7 = function5;
                    function8 = r34;
                    dVar = r32;
                    z2 = false;
                    i0Var.j0(-1227897926);
                }
                i0Var.s(z2);
                if (str8 != 0 || StringsKt.T(str8)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i0Var.j0(-1188322117);
                    if (str8 == 0) {
                        str3 = "";
                    } else {
                        str3 = str8;
                    }
                    nVar2 = nVar;
                    i0 i0Var6 = i0Var;
                    x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var6, 28080, 0, 8160);
                    i0Var = i0Var6;
                    z4 = false;
                } else {
                    nVar2 = nVar;
                    z4 = false;
                    i0Var.j0(i4);
                }
                i0Var.s(z4);
                i0Var.s(true);
                if (str != null || StringsKt.T(str)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    i0Var.j0(-1508894329);
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    textStyleV2 = lVar.t;
                    if (textStyleV2 == null) {
                        textStyleV3 = textStyleV8;
                    } else {
                        textStyleV3 = textStyleV2;
                    }
                    textColor = lVar.u;
                    if (textColor == null) {
                        textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    i0 i0Var7 = i0Var;
                    x.g(str2, textStyleV3, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var7, 0, 0, 8184);
                    i0Var = i0Var7;
                    z6 = false;
                } else {
                    z6 = false;
                    i0Var.j0(-1548960930);
                }
                i0Var.s(z6);
                a1.x(i0Var, true, true, z6);
            }
            if (z17 != 0 || z16 || z15) {
                i0Var.j0(1912470005);
                q qVarO3 = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.f fVar5 = fVar;
                i2 i2VarA5 = g2.a(fVar5, fVar2, i0Var, 48);
                int iHashCode8 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarO3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function14 = function9;
                androidx.compose.runtime.j.r(i0Var, i2VarA5, function14);
                Function2 function15 = function4;
                androidx.compose.runtime.j.r(i0Var, kVarM8, function15);
                Function2 function16 = function6;
                Function1 function17 = function8;
                androidx.activity.a.u(iHashCode8, i0Var, function16, i0Var, function17);
                Function2 function18 = function7;
                androidx.compose.runtime.j.r(i0Var, qVarD8, function18);
                if (z17) {
                    i0Var.j0(280831018);
                    j(lVar.f71339f, i0Var, 0);
                    q qVarA = j2.a(nVar2, 1.0f);
                    androidx.compose.foundation.layout.a0 a0VarA4 = z.a(dVar, eVar, i0Var, 0);
                    int iHashCode9 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM9 = i0Var.m();
                    q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarA);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r33);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA4, function14);
                    androidx.compose.runtime.j.r(i0Var, kVarM9, function15);
                    androidx.activity.a.u(iHashCode9, i0Var, function16, i0Var, function17);
                    androidx.compose.runtime.j.r(i0Var, qVarD9, function18);
                    i2 i2VarA6 = g2.a(fVar5, fVar2, i0Var, 48);
                    int iHashCode10 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM10 = i0Var.m();
                    q qVarD10 = androidx.compose.ui.j.d(i0Var, nVar2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r33);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA6, function14);
                    androidx.compose.runtime.j.r(i0Var, kVarM10, function15);
                    androidx.activity.a.u(iHashCode10, i0Var, function16, i0Var, function17);
                    androidx.compose.runtime.j.r(i0Var, qVarD10, function18);
                    if (r17 == 0 || StringsKt.T(str7)) {
                        i5 = 1871791402;
                        z10 = false;
                        i0Var.j0(-923307554);
                    } else {
                        i0Var.j0(-882174615);
                        String str12 = r17 == 0 ? "" : r17;
                        TextStyleV2 textStyleV9 = lVar.v;
                        TextStyleV2 textStyleV10 = textStyleV9 == null ? textStyleV7 : textStyleV9;
                        TextColor textColor5 = lVar.w;
                        if (textColor5 == null) {
                            textColor5 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        i0 i0Var8 = i0Var;
                        i5 = 1871791402;
                        x.g(str12, textStyleV10, textColor5, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 180.0f, 1, nVar2), 2, null, 2, false, null, false, null, null, null, i0Var8, 1600512, 0, 8096);
                        i0Var = i0Var8;
                        z10 = false;
                    }
                    i0Var.s(z10);
                    if (r28 == 0 || StringsKt.T(str6)) {
                        z11 = false;
                        i0Var.j0(-923307554);
                    } else {
                        i0Var.j0(-881509789);
                        i0 i0Var9 = i0Var;
                        x.g(r28 == 0 ? "" : r28, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var9, 28080, 0, 8160);
                        i0Var = i0Var9;
                        z11 = false;
                    }
                    i0Var.s(z11);
                    i0Var.s(true);
                    if (r26 == 0 || StringsKt.T(str5)) {
                        z12 = false;
                        i0Var.j0(848669698);
                    } else {
                        i0Var.j0(891005623);
                        String str13 = r26 == 0 ? "" : r26;
                        TextStyleV2 textStyleV11 = lVar.x;
                        TextStyleV2 textStyleV12 = textStyleV11 == null ? textStyleV7 : textStyleV11;
                        TextColor textColor6 = lVar.y;
                        if (textColor6 == null) {
                            textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        }
                        i0 i0Var10 = i0Var;
                        x.g(str13, textStyleV12, textColor6, null, 1, null, 2, false, null, false, null, null, null, i0Var10, 1597440, 0, 8104);
                        i0Var = i0Var10;
                        z12 = false;
                    }
                    i0Var.s(z12);
                    i0Var.s(true);
                    i0Var.s(z12);
                } else {
                    i5 = 1871791402;
                    i0Var.j0(282816165);
                    n1.a(i0Var, j2.a(nVar2, 1.0f));
                    i0Var.s(false);
                }
                if (z15 != 0) {
                    i0Var.j0(282944443);
                    String str14 = lVar.n;
                    int i8 = in.swiggy.dls.componentkit.f.call_icon;
                    i6 = 32;
                    boolean z19 = (i7 & 112) == 32;
                    Object objU3 = i0Var.U();
                    if (z19) {
                        w0Var = r25;
                    } else {
                        w0Var = w0Var2;
                        if (objU3 != w0Var) {
                            function2 = function1;
                            z7 = false;
                        }
                        h(i8, z7 ? 1 : 0, i0Var, str14, (Function0) objU3);
                    }
                    function2 = function1;
                    z7 = false;
                    objU3 = new e(0, function2);
                    i0Var.t0(objU3);
                    h(i8, z7 ? 1 : 0, i0Var, str14, (Function0) objU3);
                } else {
                    function2 = function1;
                    w0Var = r25;
                    i6 = 32;
                    z7 = false;
                    i0Var.j0(239960339);
                }
                i0Var.s(z7);
                if (z16 != 0) {
                    i0Var.j0(283272299);
                    String str15 = lVar.f71346m;
                    int i9 = in.swiggy.dls.componentkit.f.direction_icon;
                    boolean z20 = (i7 & 112) == i6;
                    Object objU4 = i0Var.U();
                    if (z20 || objU4 == w0Var) {
                        z9 = true;
                        objU4 = new e(1, function2);
                        i0Var.t0(objU4);
                    } else {
                        z9 = true;
                    }
                    z8 = false;
                    h(i9, 0, i0Var, str15, (Function0) objU4);
                } else {
                    z8 = false;
                    z9 = true;
                    i0Var.j0(239960339);
                }
                i0Var.s(z8);
                i0Var.s(z9);
                i0Var.s(z8);
            } else {
                i0Var.j0(1871791402);
                i0Var.s(z6);
                function2 = function1;
                i5 = 1871791402;
            }
            if (z14) {
                i0Var.j0(1915438472);
                e(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 6);
                z13 = false;
            } else {
                z13 = false;
                i0Var.j0(i5);
            }
            i0Var.s(z13);
            i0Var.s(true);
        } else {
            function2 = function1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(lVar, function2, i2, 20);
        }
    }

    public static final void j(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(205326663);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(853263292);
                n1.a(i0Var, n2.o(nVar, 24.0f));
                i0Var.s(false);
            } else {
                i0Var.j0(853346930);
                coil.compose.l.a(u(str, 24.0f, 24.0f, i0Var), null, n2.o(nVar, 24.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                i0Var.s(false);
            }
            n1.a(i0Var, n2.s(nVar, 12.0f));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 14);
        }
    }

    public static final void k(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        long jA;
        boolean z;
        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2 = iVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-596324379);
        int i3 = i2 | (i0Var.g(iVar2) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.entity.masthead.compose.kit.k kVar = iVar2.q;
            in.swiggy.android.widget.entity.masthead.compose.kit.l lVar = iVar2.I;
            in.swiggy.android.widget.entity.masthead.compose.kit.j jVar = iVar2.H;
            String str = iVar2.p;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(kVar.f71332a, kVar.b, kVar.f71333c, kVar.f71334d);
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = v(str);
                i0Var.t0(objU);
            }
            a0 a0Var = (a0) objU;
            if (a0Var == null) {
                i0Var.j0(-1837061194);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-1837065038);
                i0Var.s(false);
                jA = a0Var.f7017a;
            }
            boolean z2 = iVar2.f71314d == MastheadVariant.VOUCHER;
            boolean z3 = (jVar == null || z2) ? false : true;
            float f2 = z2 ? 30.0f : 16.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarK = androidx.compose.foundation.layout.k.k(n2.e(nVar, 1.0f), 12.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            boolean z4 = z3;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            boolean z5 = z2;
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            float f3 = f2;
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarD2 = p.d(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), fVarC), jA, androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            if (lVar != null) {
                i0Var.j0(-69107235);
                i(lVar, function1, i0Var, i3 & 112);
                z = false;
                i0Var.s(false);
                iVar2 = iVar;
            } else {
                i0Var.j0(-69008314);
                iVar2 = iVar;
                p(iVar2, z4, f3, function1, i0Var, (i3 & 14) | ((i3 << 6) & 7168));
                z = false;
                i0Var.s(false);
            }
            i0Var.s(true);
            if (jVar == null) {
                i0Var.j0(-2130690324);
            } else {
                i0Var.j0(-2130690323);
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                if (z5) {
                    i0Var.j0(-21848123);
                    r(jVar, n1.g(wVar.a(nVar, gVar), 16.0f, -22.0f), i0Var, 8);
                    z = false;
                    i0Var.s(false);
                } else {
                    z = false;
                    if (lVar == null) {
                        i0Var.j0(-21582887);
                        b(jVar, n1.g(wVar.a(nVar, gVar), -7.0f, -20.0f), i0Var, 8);
                    } else {
                        i0Var.j0(-49817811);
                    }
                    i0Var.s(false);
                }
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(iVar2, function1, i2, 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    public static final void l(final in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, f0 f0Var, final float f2, final float f3, final Function0 function0, final q qVar, androidx.compose.runtime.m mVar, final int i2) {
        float f4;
        f0 f0Var2;
        i0 i0Var;
        ?? r14;
        boolean z;
        boolean z2;
        Object objN0;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1130565857);
        int i3 = (i0Var2.g(iVar) ? 4 : 2) | i2 | (i0Var2.g(f0Var) ? 32 : 16) | (i0Var2.d(f2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.d(f3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | (i0Var2.i(function0) ? 16384 : 8192);
        if ((196608 & i2) == 0) {
            i4 |= i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i5 = i4;
        if (i0Var2.Z(i5 & 1, (74899 & i5) != 74898)) {
            androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
            final Context context = (Context) i0Var2.k(z2Var);
            final int i6 = context.getResources().getDisplayMetrics().widthPixels;
            final int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
            final List list = iVar.f71315e;
            int i7 = iVar.f71316f;
            boolean z3 = list.size() > 1;
            Context context2 = (Context) i0Var2.k(z2Var);
            Object objU = i0Var2.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.colorOverlayGradientRegularStart, in.swiggy.android.dls.f.colorOverlayGradientRegularCentre, in.swiggy.android.dls.f.colorOverlayGradientEnd});
                typedArrayObtainStyledAttributes.getClass();
                ArrayList arrayList = new ArrayList(3);
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    if (typedArrayObtainStyledAttributes.getValue(i8, new TypedValue())) {
                        arrayList.add(new a0(androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(i8, 0))));
                    }
                    i8++;
                    typedArrayObtainStyledAttributes = typedArrayObtainStyledAttributes;
                }
                typedArrayObtainStyledAttributes.recycle();
                if (arrayList.isEmpty()) {
                    long j2 = a0.f7014j;
                    objN0 = kotlin.collections.a0.j(new a0(j2), new a0(j2));
                } else {
                    objN0 = CollectionsKt.n0(arrayList);
                }
                objU = objN0;
                i0Var2.t0(objU);
            }
            List list2 = (List) objU;
            if (!z3 || i7 <= 0) {
                r14 = 0;
                i0Var2.j0(427365347);
            } else {
                i0Var2.j0(446800394);
                Integer numValueOf = Integer.valueOf(i7);
                boolean z4 = ((i5 & 14) == 4) | ((i5 & 112) == 32);
                Object objU2 = i0Var2.U();
                if (z4 || objU2 == obj) {
                    objU2 = new EntityMastheadRendererKt$MediaCarousel$1$1(iVar, f0Var, null);
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.j.i(f0Var, numValueOf, (Function2) objU2, i0Var2);
                r14 = 0;
            }
            i0Var2.s(r14);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, r14);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf2, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.pager.g.a(f0Var, n2.g(n2.e(nVar, 1.0f), f2), null, null, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(-1474632746, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.entity.masthead.compose.f
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                    ((Integer) obj5).getClass();
                    ((androidx.compose.foundation.pager.a0) obj2).getClass();
                    List list3 = list;
                    String str = (String) CollectionsKt.W(list3.isEmpty() ? 0 : iIntValue % list3.size(), list3);
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    q qVarE = n2.e(nVar2, 1.0f);
                    float f5 = f2;
                    q qVarK = p.k(n2.g(qVarE, f5), false, null, null, null, function0, 15);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    i0 i0Var3 = (i0) mVar2;
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    q qVarD2 = androidx.compose.ui.j.d(mVar2, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function7 = androidx.compose.ui.node.f.b;
                    i0 i0Var4 = (i0) mVar2;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function7);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(mVar2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(mVar2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(mVar2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(mVar2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(mVar2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    coil.request.i iVar2 = new coil.request.i(context);
                    iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(i6, iS, 240, BusinessLine.Dineout, str2, false, false, false, false);
                    iVar2.d(true);
                    coil.compose.l.a(iVar2.b(), null, n2.g(n2.e(nVar2, 1.0f), f5), null, null, androidx.compose.ui.layout.o.f7679a, null, mVar2, 1572912, 952);
                    i0Var4.s(true);
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, ((i5 >> 3) & 14) | 24576, 16364);
            f0Var2 = f0Var;
            i0 i0Var3 = i0Var2;
            if (androidx.compose.ui.unit.g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                i0Var3.j0(1613117919);
                String str = (String) CollectionsKt.W(list.isEmpty() ? 0 : f0Var2.f4370d.d() % list.size(), list);
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), f3), androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarA);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function1);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function6);
                coil.request.i iVar2 = new coil.request.i(context);
                iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(i6, iS, 240, BusinessLine.Dineout, str2, false, false, false, false);
                coil.request.k kVarB = iVar2.b();
                f4 = f2;
                q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(n2.g(n2.e(nVar, 1.0f), f4), androidx.compose.ui.b.b);
                Object objU3 = i0Var3.U();
                if (objU3 == obj) {
                    objU3 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(18);
                    i0Var3.t0(objU3);
                }
                coil.compose.l.a(kVarB, null, androidx.compose.ui.graphics.i0.h(qVarA2, (Function1) objU3), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var3, 1572912, 952);
                z2 = false;
                r.a(p.c(n2.c(n2.e(nVar, 1.0f), 1.0f), com.moengage.pushbase.a.W(list2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var3, 0);
                z = true;
                i0Var3.s(true);
            } else {
                f4 = f2;
                z = true;
                z2 = false;
                i0Var3.j0(1592090061);
            }
            i0Var3.s(z2);
            i0Var3.s(z);
            i0Var = i0Var3;
        } else {
            f4 = f2;
            i0 i0Var4 = i0Var2;
            f0Var2 = f0Var;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final f0 f0Var3 = f0Var2;
            final float f5 = f4;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.entity.masthead.compose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    m.l(iVar, f0Var3, f5, f3, function0, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void m(in.swiggy.android.widget.entity.masthead.compose.kit.m mVar, q qVar, androidx.compose.runtime.m mVar2, int i2) {
        Object failure;
        String str = mVar.f71349d;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(908957719);
        int i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = RatingAssetBracket.valueOf(str);
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                RatingAssetBracket ratingAssetBracket = RatingAssetBracket.GREEN;
                if (failure instanceof Result.Failure) {
                    failure = ratingAssetBracket;
                }
                objU = (RatingAssetBracket) failure;
                i0Var.t0(objU);
            }
            RatingAssetBracket ratingAssetBracket2 = (RatingAssetBracket) objU;
            if (mVar.f71350e) {
                i0Var.j0(-1009126988);
                o(mVar, ratingAssetBracket2, qVar, i0Var, (i3 & 14) | 384);
                i0Var.s(false);
            } else {
                i0Var.j0(-1009034732);
                n(mVar, ratingAssetBracket2, qVar, i0Var, (i3 & 14) | 384);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(mVar, qVar, i2, 23);
        }
    }

    public static final void n(in.swiggy.android.widget.entity.masthead.compose.kit.m mVar, RatingAssetBracket ratingAssetBracket, q qVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        String str;
        String str2;
        boolean z;
        int i4;
        String str3 = mVar.f71347a;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(1991778969);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(mVar) : i0Var.i(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(ratingAssetBracket.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            String str4 = mVar.f71348c;
            String str5 = mVar.b;
            boolean z2 = str3 == null || StringsKt.T(str3);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z2) {
                nVar = nVar2;
                str = str5;
                str2 = str4;
                z = false;
                i0Var.j0(-1454841505);
            } else {
                i0Var.j0(-1407608293);
                q qVarA = androidx.compose.ui.draw.n.a(nVar2, androidx.compose.foundation.shape.g.b(6.0f));
                ratingAssetBracket.getClass();
                switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket.ordinal()]) {
                    case 1:
                        i4 = in.swiggy.android.dls.g.slate45;
                        break;
                    case 2:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_yellow;
                        break;
                    case 3:
                        i4 = in.swiggy.android.dls.g.green1;
                        break;
                    case 4:
                        i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_green2;
                        break;
                    case 5:
                        i4 = in.swiggy.android.dls.g.green1;
                        break;
                    case 6:
                        i4 = in.swiggy.android.dls.g.green1;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                q qVarL = androidx.compose.foundation.layout.k.l(p.d(qVarA, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i4), androidx.compose.ui.graphics.i0.b), 8.0f, 3.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                nVar = nVar2;
                str = str5;
                str2 = str4;
                z = false;
                x.g("★", textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                x.g(str3 == null ? "" : str3, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                i0Var.s(true);
            }
            i0Var.s(z);
            if ((str == null || StringsKt.T(str)) ? true : z) {
                i0Var.j0(-1454841505);
            } else {
                i0Var.j0(-1406671287);
                String str6 = str == null ? "" : str;
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_SUBHEADER1);
                    i0Var.t0(objU);
                }
                i0 i0Var2 = i0Var;
                x.g(str6, (TextStyleV2) objU, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8160);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            if ((str2 == null || StringsKt.T(str2)) ? true : z) {
                i0Var.j0(-1454841505);
            } else {
                i0Var.j0(-1406263203);
                coil.compose.l.a(u(str2, 34.0f, 12.0f, i0Var), null, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 34.0f, 12.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(mVar, ratingAssetBracket, qVar, i2, 1);
        }
    }

    public static final void o(in.swiggy.android.widget.entity.masthead.compose.kit.m mVar, RatingAssetBracket ratingAssetBracket, q qVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        androidx.compose.foundation.layout.d dVar;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function2 function5;
        androidx.compose.ui.n nVar;
        Function0 function0;
        String str;
        boolean z;
        int i4;
        String str2 = mVar.f71347a;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(543772122);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(mVar) : i0Var.i(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(ratingAssetBracket.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            String str3 = mVar.b;
            String str4 = mVar.f71348c;
            boolean z2 = str2 == null || StringsKt.T(str2);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z2) {
                dVar = dVar2;
                function2 = function11;
                function3 = function7;
                function4 = function8;
                function1 = function10;
                function5 = function9;
                nVar = nVar2;
                function0 = function6;
                str = str4;
                z = false;
                i0Var.j0(-377595938);
            } else {
                i0Var.j0(-328065564);
                q qVarA = androidx.compose.ui.draw.n.a(nVar2, androidx.compose.foundation.shape.g.b(6.0f));
                int i6 = l.f71355a[ratingAssetBracket.ordinal()];
                if (i6 == 1) {
                    i4 = in.swiggy.android.dls.g.slate30;
                } else if (i6 != 2) {
                    i4 = i6 != 3 ? in.swiggy.dls.componentkit.d.dls_ck_rating_green_v2 : in.swiggy.dls.componentkit.d.dls_ck_rating_green2_v2;
                } else {
                    i4 = in.swiggy.dls.componentkit.d.dls_ck_rating_yellow_v2;
                }
                q qVarN = androidx.compose.foundation.layout.k.n(p.d(qVarA, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i4), androidx.compose.ui.graphics.i0.b), 8.0f, 3.0f, 8.0f, 6.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function8);
                androidx.activity.a.u(iHashCode2, i0Var, function9, i0Var, function10);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
                dVar = dVar2;
                function2 = function11;
                function3 = function7;
                function4 = function8;
                function1 = function10;
                function5 = function9;
                function0 = function6;
                str = str4;
                z = false;
                String str5 = str2 == null ? "" : str2;
                nVar = nVar2;
                x.g(str5, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                n1.a(i0Var, n2.s(nVar, 4.0f));
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_white, i0Var, 0), null, n2.o(nVar, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i5 = 1;
                i0Var.s(true);
            }
            i0Var.s(z);
            q qVarI = n1.i(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -6.0f, i5, nVar), IntrinsicSize.Max);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarI);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function2);
            String str6 = str;
            if ((str6 == null || StringsKt.T(str6)) ? true : z) {
                i0Var.j0(376821908);
            } else {
                i0Var.j0(427530158);
                coil.compose.l.a(u(str6, 34.0f, 12.0f, i0Var), null, n2.p(nVar, 34.0f, 12.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
            }
            i0Var.s(z);
            if ((r17 == 0 || StringsKt.T(str3)) ? true : z) {
                i0Var.j0(376821908);
            } else {
                i0Var.j0(427936413);
                i0 i0Var2 = i0Var;
                x.g(r17 == 0 ? "" : r17, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8160);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            d(androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 2.0f, 2.0f), i0Var, 6);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(mVar, ratingAssetBracket, qVar, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0561  */
    /* JADX WARN: Code duplicated, block: B:143:0x0565  */
    /* JADX WARN: Code duplicated, block: B:146:0x057f  */
    /* JADX WARN: Code duplicated, block: B:148:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:151:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:153:0x0613  */
    /* JADX WARN: Code duplicated, block: B:156:0x061c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0657  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean, int] */
    public static final void p(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, boolean z, float f2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar2;
        i0 i0Var;
        ?? r10;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.f fVar;
        boolean z2;
        boolean z3;
        i0 i0Var2;
        int i3;
        androidx.compose.ui.n nVar2;
        int i4;
        boolean z4;
        androidx.compose.foundation.layout.f fVar2;
        i0 i0Var3;
        i0 i0Var4;
        i0 i0Var5;
        Object obj;
        androidx.compose.ui.n nVar3;
        float f3;
        int i5;
        int i6;
        int i7;
        boolean z5;
        i0 i0Var6;
        i0 i0Var7;
        i0 i0Var8;
        Object obj2;
        Object obj3;
        androidx.compose.ui.n nVar4;
        boolean z6;
        i0 i0Var9;
        i0 i0Var10;
        i0 i0Var11;
        Object obj4;
        i0 i0Var12;
        Function1 function2 = function1;
        String str = iVar.v;
        String str2 = iVar.u;
        String str3 = iVar.t;
        String str4 = iVar.s;
        androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
        i0 i0Var13 = (i0) mVar;
        i0Var13.l0(-1006005109);
        int i8 = (i0Var13.g(iVar) ? 4 : 2) | i2 | (i0Var13.h(z) ? 32 : 16) | (i0Var13.d(f2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i8 |= i0Var13.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var13.Z(i8 & 1, (i8 & 1171) != 1170)) {
            androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar5, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var13, 0);
            int iHashCode = Long.hashCode(i0Var13.T);
            androidx.compose.runtime.internal.k kVarM = i0Var13.m();
            q qVarD = androidx.compose.ui.j.d(i0Var13, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var13.n0();
            if (i0Var13.S) {
                i0Var13.l(function0);
            } else {
                i0Var13.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var13, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var13, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            String str5 = str4;
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var13, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var13, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var13, qVarD, function7);
            if (z) {
                i0Var13.j0(541803832);
                in.swiggy.android.widget.entity.masthead.compose.kit.j jVar = iVar.H;
                if (jVar == null) {
                    i0Var13.j0(-383950391);
                    i0Var13.s(false);
                    r10 = 0;
                } else {
                    i0Var13.j0(-383950390);
                    c(jVar, i0Var13, 8);
                    r10 = 0;
                    i0Var13.s(false);
                }
            } else {
                r10 = 0;
                i0Var13.j0(-412694675);
            }
            i0Var13.s(r10);
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var13, r10);
            int iHashCode2 = Long.hashCode(i0Var13.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var13.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var13, qVarO);
            i0Var13.n0();
            if (i0Var13.S) {
                i0Var13.l(function0);
            } else {
                i0Var13.w0();
            }
            androidx.compose.runtime.j.r(i0Var13, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var13, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var13, function5, i0Var13, function6);
            androidx.compose.runtime.j.r(i0Var13, qVarD2, function7);
            q qVarE2 = n2.e(nVar5, 1.0f);
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar5 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar5, fVar4, i0Var13, 0);
            int iHashCode3 = Long.hashCode(i0Var13.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var13.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var13, qVarE2);
            i0Var13.n0();
            if (i0Var13.S) {
                i0Var13.l(function0);
            } else {
                i0Var13.w0();
            }
            androidx.compose.runtime.j.r(i0Var13, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var13, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var13, function5, i0Var13, function6);
            q qVarO2 = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var13, qVarD3, function7, 1.0f, true), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA3 = z.a(dVar, eVar, i0Var13, 0);
            int iHashCode4 = Long.hashCode(i0Var13.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var13.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var13, qVarO2);
            i0Var13.n0();
            if (i0Var13.S) {
                i0Var13.l(function0);
            } else {
                i0Var13.w0();
            }
            androidx.compose.runtime.j.r(i0Var13, a0VarA3, function3);
            androidx.compose.runtime.j.r(i0Var13, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var13, function5, i0Var13, function6);
            androidx.compose.runtime.j.r(i0Var13, qVarD4, function7);
            String str6 = iVar.r;
            Object objU = i0Var13.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj5 = objU;
            if (objU == w0Var) {
                TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER3);
                i0Var13.t0(textStyleV2I0);
                obj5 = textStyleV2I0;
            }
            TextStyleV2 textStyleV2 = (TextStyleV2) obj5;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            int i9 = i8;
            x.g(str6, textStyleV2, textColor, null, 3, null, 2, false, null, false, null, null, null, i0Var13, 1597872, 0, 8104);
            i0 i0Var14 = i0Var13;
            if (str5 == null || StringsKt.T(str5)) {
                nVar = nVar5;
                fVar = fVar5;
                z2 = false;
                z3 = true;
                i0Var14.j0(160755837);
                i0Var2 = i0Var14;
            } else {
                i0Var14.j0(190606388);
                q qVarO3 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z7 = (i9 & 7168) == 2048;
                Object objU2 = i0Var14.U();
                if (z7 || objU2 == w0Var) {
                    Object eVar2 = new e(2, function1);
                    i0Var14.t0(eVar2);
                    obj4 = eVar2;
                } else {
                    obj4 = objU2;
                }
                q qVarK = p.k(qVarO3, false, null, null, null, (Function0) obj4, 15);
                i2 i2VarA2 = g2.a(fVar5, fVar3, i0Var14, 48);
                int iHashCode5 = Long.hashCode(i0Var14.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var14.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var14, qVarK);
                i0Var14.n0();
                if (i0Var14.S) {
                    i0Var14.l(function0);
                } else {
                    i0Var14.w0();
                }
                androidx.compose.runtime.j.r(i0Var14, i2VarA2, function3);
                androidx.compose.runtime.j.r(i0Var14, kVarM5, function4);
                androidx.activity.a.u(iHashCode5, i0Var14, function5, i0Var14, function6);
                androidx.compose.runtime.j.r(i0Var14, qVarD5, function7);
                if (str5 == null) {
                    str5 = "";
                }
                fVar = fVar5;
                x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, null, 2, null, 2, false, null, false, null, null, null, i0Var14, 1597872, 0, 8104);
                i0 i0Var15 = i0Var14;
                if (str3 == null || StringsKt.T(str3)) {
                    nVar = nVar5;
                    z2 = false;
                    i0Var15.j0(545965948);
                    i0Var12 = i0Var15;
                } else {
                    i0Var15.j0(576685429);
                    nVar = nVar5;
                    coil.compose.l.a(u(str3, 12.0f, 12.0f, i0Var15), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f), null, null, null, null, i0Var15, 432, 1016);
                    i0Var12 = i0Var15;
                    z2 = false;
                }
                i0Var12.s(z2);
                z3 = true;
                i0Var12.s(true);
                i0Var2 = i0Var12;
            }
            i0Var2.s(z2);
            i0Var2.s(z3);
            in.swiggy.android.widget.entity.masthead.compose.kit.m mVar2 = iVar.C;
            if (mVar2 != null) {
                i0Var2.j0(-314058354);
                i3 = 48;
                m(mVar2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var2, 48);
            } else {
                i3 = 48;
                i0Var2.j0(-345324985);
            }
            i0Var2.s(z2);
            i0Var2.s(true);
            if (str2 == null && StringsKt.T(str)) {
                i0Var2.j0(-157095517);
                i0Var2.s(z2);
                function7 = function7;
                i9 = i9;
                function5 = function5;
                z4 = z2;
                iVar2 = iVar;
                nVar2 = nVar;
                fVar2 = fVar;
                i0Var5 = i0Var2;
            } else {
                i0Var2.j0(-125423871);
                q qVarO4 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 12.0f, 5.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                androidx.compose.foundation.layout.f fVar6 = fVar;
                i2 i2VarA3 = g2.a(fVar6, r31, i0Var2, i3);
                nVar2 = nVar;
                int iHashCode6 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarO4);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA3, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM6, function4);
                androidx.activity.a.u(iHashCode6, i0Var2, function5, i0Var2, function6);
                androidx.compose.runtime.j.r(i0Var2, qVarD6, function7);
                if (str2 == null) {
                    i0Var2.j0(1576755318);
                    i0Var2.s(false);
                    iVar2 = iVar;
                    fVar2 = fVar6;
                    z4 = false;
                    i0Var3 = i0Var2;
                } else {
                    i0Var2.j0(1576755319);
                    if (str2.equals(MenuItem.NON_VEG)) {
                        i4 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
                    } else {
                        i4 = str2.equals(MenuItem.EGG) ? in.swiggy.android.dls.i.dls_ic_egg_16dp : in.swiggy.android.dls.i.dls_ic_veg_16dp;
                    }
                    i0 i0Var16 = i0Var2;
                    z4 = false;
                    fVar2 = fVar6;
                    iVar2 = iVar;
                    p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var2, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var16, 440, 120);
                    i0 i0Var17 = i0Var16;
                    i0Var17.s(false);
                    i0Var3 = i0Var17;
                }
                if (StringsKt.T(str)) {
                    i0Var3.j0(1544760994);
                    i0Var4 = i0Var3;
                } else {
                    i0Var3.j0(1577206121);
                    i0 i0Var18 = i0Var3;
                    x.g(iVar2.v, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 180.0f, 1, nVar2), 2, null, 2, false, null, false, null, null, null, i0Var18, 1600944, 0, 8096);
                    i0Var4 = i0Var18;
                }
                i0Var4.s(z4);
                i0Var4.s(true);
                i0Var4.s(z4);
                i0Var5 = i0Var4;
            }
            q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), 12.0f, 13.0f, 12.0f, 16.0f);
            i2 i2VarA4 = g2.a(fVar2, r31, i0Var5, 48);
            int iHashCode7 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var5.m();
            q qVarD7 = androidx.compose.ui.j.d(i0Var5, qVarN);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA4, function3);
            androidx.compose.runtime.j.r(i0Var5, kVarM7, function4);
            Function2 function8 = function5;
            androidx.activity.a.u(iHashCode7, i0Var5, function8, i0Var5, function6);
            Function2 function9 = function7;
            androidx.compose.runtime.j.r(i0Var5, qVarD7, function9);
            if (iVar2.D) {
                i0Var5.j0(670896849);
                q qVarD8 = p.d(androidx.compose.ui.draw.n.a(n2.g(nVar2, 32.0f), androidx.compose.foundation.shape.g.b(6.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.dls.componentkit.d.dls_ck_card_stroke_color), androidx.compose.ui.graphics.i0.b);
                int i10 = i9;
                boolean z8 = (i10 & 7168) == 2048 ? true : z4;
                Object objU3 = i0Var5.U();
                if (z8) {
                    obj2 = w0Var;
                } else {
                    obj2 = w0Var;
                    if (objU3 != obj2) {
                        function2 = function1;
                        obj3 = objU3;
                    }
                    nVar4 = nVar2;
                    i5 = i10;
                    q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.k(qVarD8, false, null, null, null, (Function0) obj3, 15));
                    i2 i2VarA5 = g2.a(fVar2, fVar3, i0Var5, 48);
                    int iHashCode8 = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var5.m();
                    q qVarD9 = androidx.compose.ui.j.d(i0Var5, qVarM);
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function0);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, i2VarA5, function3);
                    androidx.compose.runtime.j.r(i0Var5, kVarM8, function4);
                    androidx.activity.a.u(iHashCode8, i0Var5, function8, i0Var5, function6);
                    androidx.compose.runtime.j.r(i0Var5, qVarD9, function9);
                    if (StringsKt.T(iVar2.w)) {
                        obj = obj2;
                        i6 = Barcode.FORMAT_PDF417;
                        i7 = 637391646;
                        f3 = 32.0f;
                        z6 = false;
                        i0Var5.j0(1033748349);
                        i0Var9 = i0Var5;
                    } else {
                        i0Var5.j0(1067835546);
                        i0 i0Var19 = i0Var5;
                        String str7 = iVar2.w;
                        TextStyleV2 textStyleV3 = iVar2.y;
                        TextColor textColor2 = iVar2.x;
                        q qVarO5 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        i7 = 637391646;
                        f3 = 32.0f;
                        obj = obj2;
                        i6 = Barcode.FORMAT_PDF417;
                        x.g(str7, textStyleV3, textColor2, qVarO5, 1, null, 2, false, null, false, null, null, null, i0Var19, 1600512, 0, 8096);
                        i0Var9 = i0Var19;
                        z6 = false;
                    }
                    i0Var9.s(z6);
                    if (StringsKt.T(iVar2.z)) {
                        z5 = false;
                        i0Var9.j0(1033748349);
                        i0Var10 = i0Var9;
                    } else {
                        i0Var9.j0(1068337808);
                        i0 i0Var20 = i0Var9;
                        x.g(iVar2.z, iVar2.B, iVar2.A, null, 1, null, 2, false, null, false, null, null, null, i0Var20, 1597440, 0, 8104);
                        i0Var10 = i0Var20;
                        z5 = false;
                    }
                    i0Var10.s(z5);
                    if (iVar2.E) {
                        i0Var10.j0(1068790749);
                        nVar3 = nVar4;
                        i0 i0Var21 = i0Var10;
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_down_arrow, i0Var10, z5 ? 1 : 0), null, n2.p(androidx.compose.foundation.layout.k.o(nVar3, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 7.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var21, 440, 120);
                        i0Var11 = i0Var21;
                        z5 = false;
                    } else {
                        nVar3 = nVar4;
                        i0Var10.j0(1033748349);
                        i0Var11 = i0Var10;
                    }
                    i0Var11.s(z5);
                    i0Var11.s(true);
                    i0Var6 = i0Var11;
                }
                function2 = function1;
                Object eVar3 = new e(3, function2);
                i0Var5.t0(eVar3);
                obj3 = eVar3;
                nVar4 = nVar2;
                i5 = i10;
                q qVarM2 = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.k(qVarD8, false, null, null, null, (Function0) obj3, 15));
                i2 i2VarA6 = g2.a(fVar2, fVar3, i0Var5, 48);
                int iHashCode9 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var5.m();
                q qVarD10 = androidx.compose.ui.j.d(i0Var5, qVarM2);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, i2VarA6, function3);
                androidx.compose.runtime.j.r(i0Var5, kVarM9, function4);
                androidx.activity.a.u(iHashCode9, i0Var5, function8, i0Var5, function6);
                androidx.compose.runtime.j.r(i0Var5, qVarD10, function9);
                if (StringsKt.T(iVar2.w)) {
                    i0Var5.j0(1067835546);
                    i0 i0Var110 = i0Var5;
                    String str8 = iVar2.w;
                    TextStyleV2 textStyleV4 = iVar2.y;
                    TextColor textColor3 = iVar2.x;
                    q qVarO6 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    i7 = 637391646;
                    f3 = 32.0f;
                    obj = obj2;
                    i6 = Barcode.FORMAT_PDF417;
                    x.g(str8, textStyleV4, textColor3, qVarO6, 1, null, 2, false, null, false, null, null, null, i0Var110, 1600512, 0, 8096);
                    i0Var9 = i0Var110;
                    z6 = false;
                } else {
                    obj = obj2;
                    i6 = Barcode.FORMAT_PDF417;
                    i7 = 637391646;
                    f3 = 32.0f;
                    z6 = false;
                    i0Var5.j0(1033748349);
                    i0Var9 = i0Var5;
                }
                i0Var9.s(z6);
                if (StringsKt.T(iVar2.z)) {
                    i0Var9.j0(1068337808);
                    i0 i0Var22 = i0Var9;
                    x.g(iVar2.z, iVar2.B, iVar2.A, null, 1, null, 2, false, null, false, null, null, null, i0Var22, 1597440, 0, 8104);
                    i0Var10 = i0Var22;
                    z5 = false;
                } else {
                    z5 = false;
                    i0Var9.j0(1033748349);
                    i0Var10 = i0Var9;
                }
                i0Var10.s(z5);
                if (iVar2.E) {
                    i0Var10.j0(1068790749);
                    nVar3 = nVar4;
                    i0 i0Var23 = i0Var10;
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_down_arrow, i0Var10, z5 ? 1 : 0), null, n2.p(androidx.compose.foundation.layout.k.o(nVar3, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 7.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var23, 440, 120);
                    i0Var11 = i0Var23;
                    z5 = false;
                } else {
                    nVar3 = nVar4;
                    i0Var10.j0(1033748349);
                    i0Var11 = i0Var10;
                }
                i0Var11.s(z5);
                i0Var11.s(true);
                i0Var6 = i0Var11;
            } else {
                obj = w0Var;
                nVar3 = nVar2;
                f3 = 32.0f;
                i5 = i9;
                i6 = Barcode.FORMAT_PDF417;
                i7 = 637391646;
                z5 = z4;
                function2 = function1;
                i0Var5.j0(637391646);
                i0Var6 = i0Var5;
            }
            i0Var6.s(z5);
            if (iVar2.F) {
                i0Var6.j0(672881531);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.direction_icon, i0Var6, z5 ? 1 : 0);
                q qVarO7 = n2.o(androidx.compose.foundation.layout.k.o(nVar3, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f3);
                boolean z9 = (i5 & 7168) == i6;
                Object objU4 = i0Var6.U();
                Object obj6 = objU4;
                if (z9 || objU4 == obj) {
                    Object eVar4 = new e(4, function2);
                    i0Var6.t0(eVar4);
                    obj6 = eVar4;
                }
                i0 i0Var24 = i0Var6;
                p.a(cVarA0, null, p.k(qVarO7, false, null, null, null, (Function0) obj6, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var24, 56, 120);
                i0Var7 = i0Var24;
                z5 = false;
            } else {
                i0Var6.j0(i7);
                i0Var7 = i0Var6;
            }
            i0Var7.s(z5);
            if (iVar2.G) {
                i0Var7.j0(673405958);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.call_icon, i0Var7, z5 ? 1 : 0);
                q qVarO8 = n2.o(androidx.compose.foundation.layout.k.o(nVar3, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f3);
                boolean z10 = (i5 & 7168) == i6;
                Object objU5 = i0Var7.U();
                Object obj7 = objU5;
                if (z10 || objU5 == obj) {
                    Object eVar5 = new e(5, function2);
                    i0Var7.t0(eVar5);
                    obj7 = eVar5;
                }
                i0 i0Var25 = i0Var7;
                p.a(cVarA1, null, p.k(qVarO8, false, null, null, null, (Function0) obj7, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var25, 56, 120);
                i0Var8 = i0Var25;
                z5 = false;
            } else {
                i0Var7.j0(i7);
                i0Var8 = i0Var7;
            }
            i0Var8.s(z5);
            a1.x(i0Var8, true, true, true);
            i0Var = i0Var8;
        } else {
            iVar2 = iVar;
            i0Var13.c0();
            i0Var = i0Var13;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(iVar2, z, f2, function2, i2);
        }
    }

    public static final void q(androidx.compose.ui.graphics.painter.c cVar, float f2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1010322891);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarK = p.k(p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, 24.0f), androidx.compose.foundation.shape.g.b(33.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slateAlpha75), androidx.compose.ui.graphics.i0.b), false, null, null, null, function0, 15);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            p.a(cVar, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(a0.f7009e, 5), i0Var, 1572920 | (i3 & 14), 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(cVar, f2, function0, i2, 4);
        }
    }

    public static final void r(in.swiggy.android.widget.entity.masthead.compose.kit.j jVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        h hVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-791693500);
        int i3 = (i0Var.i(jVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = jVar.f71324a;
            if (str == null || StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    hVar = new h(jVar, qVar, i2, 1);
                }
            } else {
                q qVarO = n2.o(qVar, 44.0f);
                androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
                q qVarF = p.f(androidx.compose.ui.draw.n.a(qVarO, fVar), 2.0f, a0.f7009e, fVar);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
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
                coil.compose.l.a(u(jVar.f71324a, 44.0f, 44.0f, i0Var), null, androidx.compose.ui.draw.n.a(n2.f3607c, fVar), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
                i0Var.s(true);
            }
            y1VarW.f6839d = hVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            hVar = new h(jVar, qVar, i2, 2);
            y1VarW.f6839d = hVar;
        }
    }

    public static final androidx.compose.ui.graphics.l s(androidx.compose.ui.geometry.b[] bVarArr, float f2) {
        androidx.compose.ui.geometry.b[] bVarArr2 = new androidx.compose.ui.geometry.b[12];
        for (int i2 = 0; i2 < 12; i2++) {
            bVarArr2[i2] = new androidx.compose.ui.geometry.b(0L);
        }
        int i3 = 0;
        while (i3 < 6) {
            long j2 = bVarArr[i3].f6991a;
            long j3 = bVarArr[(i3 + 5) % 6].f6991a;
            int i4 = i3 + 1;
            long j4 = bVarArr[i4 % 6].f6991a;
            int i5 = (int) (j2 >> 32);
            int i6 = (int) (j3 >> 32);
            int i7 = (int) (j2 & 4294967295L);
            int i8 = (int) (j3 & 4294967295L);
            float fHypot = (float) Math.hypot(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6), Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
            int i9 = (int) (j4 >> 32);
            int i10 = (int) (j4 & 4294967295L);
            float fHypot2 = (float) Math.hypot(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i5), Float.intBitsToFloat(i10) - Float.intBitsToFloat(i7));
            int i11 = i3 * 2;
            bVarArr2[i11] = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5) - (((Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6)) / fHypot) * f2))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i7) - (((Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8)) / fHypot) * f2))) & 4294967295L));
            bVarArr2[i11 + 1] = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits((((Float.intBitsToFloat(i9) - Float.intBitsToFloat(i5)) / fHypot2) * f2) + Float.intBitsToFloat(i5))) << 32) | (((long) Float.floatToRawIntBits((((Float.intBitsToFloat(i10) - Float.intBitsToFloat(i7)) / fHypot2) * f2) + Float.intBitsToFloat(i7))) & 4294967295L));
            i3 = i4;
        }
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        lVarA.i(Float.intBitsToFloat((int) (bVarArr2[0].f6991a >> 32)), Float.intBitsToFloat((int) (bVarArr2[0].f6991a & 4294967295L)));
        int i12 = 0;
        while (i12 < 6) {
            long j5 = bVarArr[i12].f6991a;
            long j6 = bVarArr2[(i12 * 2) + 1].f6991a;
            i12++;
            long j7 = bVarArr2[(i12 % 6) * 2].f6991a;
            lVarA.f7125a.quadTo(Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)), Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)));
            lVarA.h(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
        }
        lVarA.e();
        return lVarA;
    }

    public static final androidx.compose.foundation.pager.c t(int i2, i0 i0Var) {
        boolean z = i2 > 1;
        int i3 = z ? 1073741823 - (1073741823 % i2) : 0;
        boolean zH = i0Var.h(z);
        Object objU = i0Var.U();
        if (zH || objU == androidx.compose.runtime.l.f6605a) {
            objU = new com.moengage.core.internal.data.reports.q(z, 6);
            i0Var.t0(objU);
        }
        return k0.b(i3, (Function0) objU, i0Var, 0, 2);
    }

    public static final String u(String str, float f2, float f3, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1229400254);
        if (str == null || StringsKt.T(str)) {
            i0Var.s(false);
            return null;
        }
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        boolean zG = i0Var.g(str);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = in.swiggy.android.widget.compose.kit.r.a(dVar.S(f2), dVar.S(f3), 240, BusinessLine.Dineout, str, false, false, false, false);
            i0Var.t0(objU);
        }
        String str2 = (String) objU;
        i0Var.s(false);
        return str2;
    }

    public static final a0 v(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (a0) (failure instanceof Result.Failure ? null : failure);
    }
}
