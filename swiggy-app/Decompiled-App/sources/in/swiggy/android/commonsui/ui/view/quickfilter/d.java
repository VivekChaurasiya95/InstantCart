package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.instamart.print.viewmodel.f0;
import in.swiggy.android.compose.search.result.b0;
import in.swiggy.android.compose.search.result.n0;
import in.swiggy.android.compose.search.result.y;
import in.swiggy.android.composer.feature.referral.data.v;
import in.swiggy.android.composer.feature.referral.data.v0;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.timeline.k;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.feature.restaurant.model.s;
import in.swiggy.dls.componentkit.basecrouton.models.s0;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32536a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(CouponLessOfferSuccessFragment couponLessOfferSuccessFragment, ComposeView composeView) {
        this.f32536a = 26;
        this.b = couponLessOfferSuccessFragment;
    }

    private final Object a(Object obj, Object obj2) {
        in.swiggy.android.dash.timeline.j jVar = (in.swiggy.android.dash.timeline.j) this.b;
        String str = (String) obj;
        ArrayList<String> arrayList = (ArrayList) obj2;
        str.getClass();
        arrayList.getClass();
        k kVar = jVar.z;
        kVar.getClass();
        FragmentActivity activity = kVar.f40971a.getActivity();
        if (activity != null) {
            q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            if (activity.getSupportFragmentManager().findFragmentByTag("BulletTextFragment") == null) {
                BulletTextFragment bulletTextFragment = new BulletTextFragment();
                Bundle bundle = new Bundle();
                bundle.putString("arg_title", str);
                bundle.putStringArrayList("arg_bullet_text_list", arrayList);
                bulletTextFragment.setArguments(bundle);
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, bulletTextFragment, "BulletTextFragment", 1);
                q1VarBeginTransaction.d("BulletTextFragment");
            } else {
                activity.getSupportFragmentManager().popBackStack("BulletTextFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
        return Unit.f87273a;
    }

    private final Object b(Object obj, Object obj2) {
        DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        in.swiggy.android.commonapp.navigator.a aVar = DineoutHalfCardDialogFragment.e2;
        str.getClass();
        str2.getClass();
        in.swiggy.android.dinersone.dineoutHalfCard.h hVar = (in.swiggy.android.dinersone.dineoutHalfCard.h) dineoutHalfCardDialogFragment.E1();
        hVar.getClass();
        AnalyticsDataModel analyticsDataModel = hVar.f41554i;
        String str3 = analyticsDataModel != null ? analyticsDataModel.f81592d : null;
        if (str3 != null && !StringsKt.T(str3)) {
            in.swiggy.android.analytics.interfaces.a aVarS3 = hVar.S3();
            String strR3 = hVar.R3();
            AnalyticsDataModel analyticsDataModel2 = hVar.f41554i;
            hVar.S3().d(aVarS3.f(9999, strR3, "location_details_direction", analyticsDataModel2 != null ? analyticsDataModel2.f81592d : null, str2));
        }
        in.swiggy.android.discovery.services.a aVar2 = dineoutHalfCardDialogFragment.Z1;
        if (aVar2 != null) {
            aVar2.g(str);
            return Unit.f87273a;
        }
        Intrinsics.l("clickNavigatorService");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v44 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r1;
        boolean z;
        boolean z2;
        in.swiggy.android.couponlessoffers.dataclass.a aVar;
        Unit unit;
        int i2 = this.f32536a;
        u0 u0Var = i0.b;
        androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        w0 w0Var = l.f6605a;
        String upperCase = "";
        n nVar = n.b;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj3;
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                in.swiggy.android.dls.filterchip.dropdown.g gVar = (in.swiggy.android.dls.filterchip.dropdown.g) hVar.f32540d;
                if (gVar == null) {
                    return Unit.f87273a;
                }
                ArrayList arrayList = new ArrayList(gVar.f45058c);
                arrayList.set(iIntValue, in.swiggy.android.dls.filterchip.dropdown.e.a((in.swiggy.android.dls.filterchip.dropdown.e) arrayList.get(iIntValue), zBooleanValue));
                hVar.f32540d = in.swiggy.android.dls.filterchip.dropdown.g.M(gVar, null, arrayList, 5);
                hVar.b();
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.h((s0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.i((in.swiggy.dls.componentkit.basecrouton.models.u0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.l((in.swiggy.dls.componentkit.basecrouton.models.i0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.instamart.print.b) obj3).a((m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.instamart.print.d) obj3).a((m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                f0 f0Var = (f0) obj3;
                m mVar = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    n nVar2 = n.b;
                    q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), 12.0f, 8.0f, 8.0f, 8.0f);
                    i2 i2VarA = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                    String str = f0Var.f33679e;
                    boolean z3 = f0Var.f33680f;
                    if (str.length() > 0) {
                        i0Var.j0(-671396285);
                        coil.compose.l.a(f0Var.f33679e, null, n2.o(nVar2, 31.0f), null, null, o.b, null, i0Var, 1573296, 952);
                        r1 = 0;
                    } else {
                        r1 = 0;
                        i0Var.j0(-702957819);
                    }
                    i0Var.s(r1);
                    q qVarO = androidx.compose.foundation.layout.k.o(nVar2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    a0 a0VarA = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var, r1);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    x.g(f0Var.f33677c, TextStyleV2.BODY2_NEUTRAL_MEDIUM, z3 ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
                    if (f0Var.f33678d.length() > 0) {
                        i0Var.j0(-1610400223);
                        x.g(f0Var.f33678d, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, z3 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var, 1600560, 0, 8096);
                        z = false;
                    } else {
                        z = false;
                        i0Var.j0(-1642798385);
                    }
                    i0Var.s(z);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.c((in.swiggy.android.compose.instamart.print.composable.common.f) obj3, (m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.viewmodelfactoryutils.f fVar2 = (in.swiggy.android.viewmodelfactoryutils.f) obj3;
                m mVar2 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String str2 = fVar2.f68434i;
                    if (str2 != null) {
                        upperCase = str2.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    }
                    x.g(upperCase, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.l(nVar, 23.0f, 14.0f), 0, null, 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8176);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 9:
                h1 h1Var = (h1) obj3;
                m mVar3 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    q qVarD3 = p.d(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.c(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36543k, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36543k, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36544l, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36544l)), u.i0(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36539g, i0Var3), u0Var);
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                    z0 z0VarD = r.d(gVar2, false);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarD3);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function6 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function6);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function7 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function8);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    Function2 function9 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf2, function9);
                    Function1 function10 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function10);
                    Function2 function11 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function11);
                    q qVarE = n2.e(nVar, 1.0f);
                    float f2 = ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).p;
                    ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).getClass();
                    float f3 = f2 + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).getClass();
                    q qVarThen = p.d(androidx.compose.ui.draw.n.a(n2.e(androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5), ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).n, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).o, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).q, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).r), 1.0f), androidx.compose.foundation.shape.g.b(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36545m)), u.i0(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36540h, i0Var3), u0Var).then(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36542j > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? p.f(nVar, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36542j, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36541i, androidx.compose.foundation.shape.g.b(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36545m)) : nVar);
                    boolean zG = i0Var3.g(h1Var);
                    Object objU = i0Var3.U();
                    if (zG || objU == w0Var) {
                        objU = new androidx.compose.foundation.lazy.o(14, h1Var);
                        i0Var3.t0(objU);
                    }
                    q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarThen, (Function0) objU);
                    z0 z0VarD2 = r.d(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).x ? gVar2 : androidx.compose.ui.b.f6881d, false);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarC);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function6);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD2, function7);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function8);
                    androidx.activity.a.u(iHashCode4, i0Var3, function9, i0Var3, function10);
                    androidx.compose.runtime.j.r(i0Var3, qVarD5, function11);
                    x.g(((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36536d, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36537e, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).f36538f, androidx.compose.foundation.layout.k.n(nVar, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).s, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).u, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).t, ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).v), ((in.swiggy.android.compose.search.result.a) h1Var.getValue()).w, null, 2, false, null, false, null, null, null, i0Var3, 1572864, 0, 8096);
                    i0Var3.s(true);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 10:
                n0 n0Var = (n0) obj3;
                b0 b0Var = (b0) obj;
                in.swiggy.android.compose.search.result.a0 a0Var = (in.swiggy.android.compose.search.result.a0) obj2;
                b0Var.getClass();
                a0Var.getClass();
                y yVar = n0Var.f36936j;
                if (yVar != null) {
                    n0Var.q.g(new in.swiggy.android.compose.search.result.c(yVar.f37212a, yVar.b, b0Var, a0Var));
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.compose.search.result.overlays.q qVar = (in.swiggy.android.compose.search.result.overlays.q) obj3;
                m mVar4 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD3 = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode5 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var4, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function12 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function12);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var4, kVarM5, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var4, qVarD6, androidx.compose.ui.node.f.f7794d);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var4, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(i0.b(qVar.f37117i), 5), i0Var4, 440, 56);
                    i0Var4.s(true);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.compose.search.result.veg.f fVar3 = (in.swiggy.android.compose.search.result.veg.f) obj3;
                m mVar5 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    x.g(fVar3.b, fVar3.f37204l, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var5, 12583296, 0, 8056);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.c((in.swiggy.android.composer.feature.egregiouscart.data.a) obj3, (m) obj, androidx.compose.runtime.j.t(9));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.landing.plan.benefittracker.d.b((in.swiggy.android.tejas.feature.restaurant.model.k) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                s sVar = (s) obj3;
                m mVar6 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
                    String strA = sVar.a();
                    androidx.compose.ui.graphics.a0 a0Var2 = (strA == null || strA.length() == 0 || !in.swiggy.android.composer.common.e.a(strA)) ? null : new androidx.compose.ui.graphics.a0(i0.b(Color.parseColor(strA)));
                    q qVarD7 = p.d(qVarW, a0Var2 != null ? a0Var2.f7017a : in.swiggy.android.composer.feature.deliveryInstructions.a.b, u0Var);
                    z0 z0VarD4 = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode6 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var6.m();
                    q qVarD8 = androidx.compose.ui.j.d(i0Var6, qVarD7);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function13 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function13);
                    } else {
                        i0Var6.w0();
                    }
                    Function2 function14 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var6, z0VarD4, function14);
                    Function2 function15 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var6, kVarM6, function15);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    Function2 function16 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var6, numValueOf3, function16);
                    Function1 function17 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var6, function17);
                    Function2 function18 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var6, qVarD8, function18);
                    q qVarE2 = n2.e(nVar, 1.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                    q qVarG = androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.n(qVarE2, 12.0f, 16.0f, 12.0f, 16.0f), "savings_break_up");
                    com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                    a0 a0VarA2 = z.a(new androidx.compose.foundation.layout.h(12.0f, false, new androidx.camera.core.b0(androidx.compose.ui.b.f6888k, 6)), eVar, i0Var6, 0);
                    int iHashCode7 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var6.m();
                    q qVarD9 = androidx.compose.ui.j.d(i0Var6, qVarG);
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function13);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, a0VarA2, function14);
                    androidx.compose.runtime.j.r(i0Var6, kVarM7, function15);
                    androidx.activity.a.u(iHashCode7, i0Var6, function16, i0Var6, function17);
                    androidx.compose.runtime.j.r(i0Var6, qVarD9, function18);
                    List<in.swiggy.android.tejas.feature.restaurant.model.r> listB = sVar.b();
                    if (listB == null) {
                        i0Var6.j0(1545480642);
                        i0Var6.s(false);
                        z2 = true;
                    } else {
                        i0Var6.j0(1545480643);
                        for (in.swiggy.android.tejas.feature.restaurant.model.r rVar : listB) {
                            q qVarE3 = n2.e(nVar, 1.0f);
                            i0Var6.j0(1043118094);
                            d0 d0Var = (d0) i0Var6.k(e0.f44707a);
                            i0Var6.s(false);
                            d0Var.getClass();
                            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.camera.core.b0(eVar, 5)), androidx.compose.ui.b.f6887j, i0Var6, 0);
                            int iHashCode8 = Long.hashCode(i0Var6.T);
                            androidx.compose.runtime.internal.k kVarM8 = i0Var6.m();
                            q qVarD10 = androidx.compose.ui.j.d(i0Var6, qVarE3);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function19 = androidx.compose.ui.node.f.b;
                            i0Var6.n0();
                            if (i0Var6.S) {
                                i0Var6.l(function19);
                            } else {
                                i0Var6.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var6, i2VarA2, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var6, kVarM8, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var6, qVarD10, androidx.compose.ui.node.f.f7794d);
                            q qVarG2 = androidx.compose.ui.layout.f0.g(nVar, "savings_break_up_title");
                            String strC = rVar.c();
                            i0Var6.j0(1076531830);
                            z2 z2Var = l0.f44793a;
                            g0 g0Var = (g0) i0Var6.k(z2Var);
                            i0Var6.s(false);
                            b1 b1Var = g0Var.p;
                            androidx.compose.ui.graphics.a0 a0VarI = in.swiggy.android.instamart_widgets.di.b.I(rVar.d());
                            in.swiggy.android.commons.utils.c.p(strC, qVarG2, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 1, 0, null, b1.b(b1Var, a0VarI != null ? a0VarI.f7017a : androidx.compose.ui.graphics.a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var6, 48, 3120, 185852);
                            q qVarG3 = androidx.compose.ui.layout.f0.g(nVar, "savings_break_up_sub_title");
                            String strA2 = rVar.a();
                            i0Var6.j0(1076531830);
                            g0 g0Var2 = (g0) i0Var6.k(z2Var);
                            i0Var6.s(false);
                            b1 b1Var2 = g0Var2.p;
                            androidx.compose.ui.graphics.a0 a0VarI2 = in.swiggy.android.instamart_widgets.di.b.I(rVar.b());
                            in.swiggy.android.commons.utils.c.p(strA2, qVarG3, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 2, false, 1, 0, null, b1.b(b1Var2, a0VarI2 != null ? a0VarI2.f7017a : androidx.compose.ui.graphics.a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var6, 48, 3120, 185852);
                            i0Var6.s(true);
                        }
                        z2 = true;
                        i0Var6.s(false);
                    }
                    i0Var6.s(z2);
                    i0Var6.s(z2);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.s.b((in.swiggy.android.composer.feature.manageAddress.state.a) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.manageAddress.ui.c.a((in.swiggy.android.composer.feature.manageAddress.state.b) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.b.f((in.swiggy.android.composer.feature.manageAddress.state.e) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.dovoucher.di.a.b((in.swiggy.android.composer.feature.menustuboneoffer.a) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.composer.feature.onboarding.compose.giftreveal.h hVar2 = (in.swiggy.android.composer.feature.onboarding.compose.giftreveal.h) obj3;
                m mVar7 = (m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var7.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    q qVarE4 = n2.e(nVar, 1.0f);
                    i2 i2VarA3 = g2.a(fVar, androidx.compose.ui.b.f6888k, i0Var7, 48);
                    int iHashCode9 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM9 = i0Var7.m();
                    q qVarD11 = androidx.compose.ui.j.d(i0Var7, qVarE4);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function20 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function20);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var7, kVarM9, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var7, Integer.valueOf(iHashCode9), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var7, qVarD11, androidx.compose.ui.node.f.f7794d);
                    q qVarS = n2.s(androidx.compose.foundation.layout.k.n(nVar, 25.0f, 18.0f, 20.0f, 18.0f), 35.0f);
                    String str3 = hVar2.f38040a + "h";
                    TextStyle textStyle = TextStyle.SUBHEADER1_REGULAR;
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    x.f(str3, textStyle, textColor, qVarS, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var7, 432, 976);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.timer_divider_line, i0Var7, 0), null, n2.s(n2.c(nVar, 1.0f), 2.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                    x.f(hVar2.b + "m", textStyle, textColor, n2.s(androidx.compose.foundation.layout.k.n(nVar, 20.0f, 18.0f, 18.0f, 18.0f), 40.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var7, 432, 976);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.timer_divider_line, i0Var7, 0), null, n2.s(n2.c(nVar, 1.0f), 2.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                    x.f(hVar2.f38041c + "s", textStyle, textColor, n2.s(androidx.compose.foundation.layout.k.n(nVar, 20.0f, 18.0f, 20.0f, 18.0f), 40.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var7, 432, 976);
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.egregiouscart.d.d((in.swiggy.android.composer.feature.pockethero.b) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.c.g((in.swiggy.android.composer.feature.referral.data.l) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                v vVar = (v) obj3;
                m mVar8 = (m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var8.Z(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    Context context = (Context) i0Var8.k(AndroidCompositionLocals_androidKt.b);
                    int dimensionPixelSize = context.getResources().getDisplayMetrics().widthPixels - context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_32dp);
                    int i3 = (dimensionPixelSize * 25) / 41;
                    vVar.f38289f = i3;
                    String strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, vVar.f38286c, dimensionPixelSize, i3, false, true, false, null, false, false, 1920);
                    float fN0 = ((androidx.compose.ui.unit.d) i0Var8.k(i1.f8066h)).n0(vVar.f38289f);
                    a0 a0VarA3 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var8, 0);
                    int iHashCode10 = Long.hashCode(i0Var8.T);
                    androidx.compose.runtime.internal.k kVarM10 = i0Var8.m();
                    n nVar3 = n.b;
                    q qVarD12 = androidx.compose.ui.j.d(i0Var8, nVar3);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function21 = androidx.compose.ui.node.f.b;
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function21);
                    } else {
                        i0Var8.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var8, a0VarA3, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var8, kVarM10, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode10), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var8, qVarD12, androidx.compose.ui.node.f.f7794d);
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = strJ;
                    iVar.d(true);
                    int iIntValue10 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                    Integer num = com.bumptech.glide.d.f14991h;
                    if (num != null) {
                        iIntValue10 = num.intValue();
                    }
                    iVar.g(iIntValue10);
                    coil.request.k kVarB = iVar.b();
                    q qVarE5 = n2.e(nVar3, 1.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var8).getClass();
                    coil.compose.l.a(kVarB, "", in.swiggy.android.composer.utils.a.d(n2.g(androidx.compose.foundation.layout.k.o(qVarE5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), fN0), "error_card_image"), null, null, o.f7684g, null, i0Var8, 1572912, 952);
                    String str4 = vVar.f38285a;
                    if (str4 == null) {
                        str4 = "";
                    }
                    com.swiggy.gandalf.widgets.v2.h.t(i0Var8, i0Var8, i0Var8);
                    x.f(str4, TextStyle.HEADER4, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.composer.utils.a.d(n2.e(androidx.compose.foundation.layout.k.o(nVar3, 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), "error_card_title"), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var8, 432, 976);
                    String str5 = vVar.b;
                    String str6 = str5 == null ? "" : str5;
                    com.google.android.gms.dynamite.f.p0(i0Var8).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var8).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var8).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var8).getClass();
                    x.f(str6, TextStyle.BODY1_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.composer.utils.a.d(n2.e(androidx.compose.foundation.layout.k.n(nVar3, 16.0f, 12.0f, 16.0f, 24.0f), 1.0f), "error_card_description"), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var8, 432, 976);
                    i0Var8.s(true);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.k((v0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj3;
                int iIntValue11 = ((Integer) obj).intValue();
                String str7 = (String) obj2;
                str7.getClass();
                if (StringsKt.T(str7)) {
                    snapshotStateList.remove(iIntValue11);
                } else {
                    if (snapshotStateList == null || !snapshotStateList.isEmpty()) {
                        Iterator it = snapshotStateList.iterator();
                        while (true) {
                            androidx.compose.runtime.snapshots.y yVar2 = (androidx.compose.runtime.snapshots.y) it;
                            if (yVar2.hasNext()) {
                                if (kotlin.text.x.q((String) ((Pair) yVar2.next()).f87263a, str7, true)) {
                                    snapshotStateList.remove(iIntValue11);
                                }
                            }
                        }
                    }
                    snapshotStateList.set(iIntValue11, new Pair(str7, ((Pair) snapshotStateList.get(iIntValue11)).b));
                }
                return Unit.f87273a;
            case 26:
                CouponLessOfferSuccessFragment couponLessOfferSuccessFragment = (CouponLessOfferSuccessFragment) obj3;
                m mVar9 = (m) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar9;
                if (i0Var9.Z(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    in.swiggy.android.couponlessoffers.viewmodel.a aVar2 = (in.swiggy.android.couponlessoffers.viewmodel.a) couponLessOfferSuccessFragment.P.getF87262a();
                    CouponLessCroutonData couponLessCroutonData = aVar2.f39114c;
                    if (couponLessCroutonData == null) {
                        aVar = null;
                    } else {
                        in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = aVar2.f39113a;
                        eVar2.getClass();
                        in.swiggy.android.instamart.repository.i iVar2 = (in.swiggy.android.instamart.repository.i) eVar2.b;
                        boolean z4 = iVar2.f54085e;
                        boolean z5 = !z4;
                        if (!z4) {
                            iVar2.f54085e = true;
                        }
                        String str8 = couponLessCroutonData.b;
                        String str9 = couponLessCroutonData.f39090c;
                        in.swiggy.android.dls.imageloading.h hVar3 = (in.swiggy.android.dls.imageloading.h) ((Lazy) eVar2.f29600e).getF87262a();
                        String str10 = couponLessCroutonData.f39091d;
                        aVar = new in.swiggy.android.couponlessoffers.dataclass.a(str8, str9, hVar3.b(((in.swiggy.android.mvvm.services.k) eVar2.f29599d).n(in.swiggy.android.commonsui.ui.g.dimen_140dp), -1, str10 != null ? str10 : ""), Boolean.valueOf(z5));
                    }
                    if (aVar == null) {
                        i0Var9.j0(-1929310777);
                        i0Var9.s(false);
                        unit = null;
                    } else {
                        i0Var9.j0(-1929310776);
                        boolean zI = i0Var9.i(couponLessOfferSuccessFragment);
                        Object objU2 = i0Var9.U();
                        if (zI || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.couponlessoffers.ui.a(couponLessOfferSuccessFragment, 1);
                            i0Var9.t0(objU2);
                        }
                        in.swiggy.android.couponlessoffers.ui.c.b(aVar, (Function0) objU2, i0Var9, 0);
                        i0Var9.s(false);
                        unit = Unit.f87273a;
                    }
                    if (unit == null) {
                        couponLessOfferSuccessFragment.dismiss();
                    }
                } else {
                    i0Var9.c0();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return a(obj, obj2);
            case 28:
                return b(obj, obj2);
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                String str11 = (String) obj;
                String str12 = (String) obj2;
                str11.getClass();
                str12.getClass();
                String str13 = (String) ref$ObjectRef.f87429a;
                String str14 = str11 + "=" + str12;
                str13.getClass();
                ref$ObjectRef.f87429a = str13.concat(StringsKt.K(str13, "?", false) ? "&" : "?").concat(str14);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f32536a = i2;
        this.b = obj;
    }

    public /* synthetic */ d(Object obj, int i2, int i3) {
        this.f32536a = i3;
        this.b = obj;
    }
}
