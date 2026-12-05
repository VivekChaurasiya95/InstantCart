package in.swiggy.android.feature.landing.navigation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.feature.landing.utils.SlideDirection;
import in.swiggy.android.feature.landing.utils.SlideType;
import in.swiggy.android.mndutils.navigation.a2;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.d3;
import in.swiggy.android.mndutils.navigation.f1;
import in.swiggy.android.mndutils.navigation.k1;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.p0;
import in.swiggy.android.mndutils.navigation.q0;
import in.swiggy.android.mndutils.navigation.q1;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.s0;
import in.swiggy.android.mndutils.navigation.s1;
import in.swiggy.android.mndutils.navigation.u1;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.mndutils.navigation.w;
import in.swiggy.android.mndutils.navigation.w0;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.mndutils.navigation.y1;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49296a;
    public final /* synthetic */ io.ktor.client.plugins.api.c b;

    public /* synthetic */ v(io.ktor.client.plugins.api.c cVar, int i2) {
        this.f49296a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String duration;
        String priceComPerMonth;
        int i2 = this.f49296a;
        io.ktor.client.plugins.api.c cVar = this.b;
        final int i3 = 0;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.landing.service.g gVar = (in.swiggy.android.feature.landing.service.g) cVar.f85983c;
                u4 u4Var = (u4) obj;
                u4Var.getClass();
                if (u4Var instanceof in.swiggy.android.mndutils.navigation.i) {
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar = gVar.f49311c;
                    if (aVar != null) {
                        in.swiggy.android.commonapp_kit.feature.header.location.a.a(aVar, false, ((in.swiggy.android.mndutils.navigation.i) u4Var).b, 5);
                    }
                } else if (u4Var instanceof a2) {
                    Context f30397e = gVar.f49313e.getF30397e();
                    if (f30397e != null) {
                        int i4 = AccountContainerActivity.C;
                        in.swiggy.android.widget.instamart.grid.di.a.q(f30397e);
                    }
                } else if (u4Var instanceof w) {
                    w wVar = (w) u4Var;
                    ((in.swiggy.android.clusterwidget.masthead.k) gVar.u.getF87262a()).b(wVar.b, wVar.f57409a);
                } else if (u4Var instanceof m1) {
                    m1 m1Var = (m1) u4Var;
                    gVar.m(m1Var.f57327a, m1Var.b, m1Var.f57328c, m1Var.f57329d, m1Var.f57330e);
                } else if (u4Var instanceof w3) {
                    w3 w3Var = (w3) u4Var;
                    gVar.r(w3Var.f57414c, w3Var.f57413a, w3Var.b);
                } else if (u4Var instanceof w1) {
                    gVar.s(((w1) u4Var).f57411a);
                } else if (u4Var instanceof m2) {
                    gVar.p(((m2) u4Var).f57331a);
                } else if (u4Var instanceof q0) {
                    q0 q0Var = (q0) u4Var;
                    in.swiggy.android.discovery.services.a.b((in.swiggy.android.discovery.services.a) cVar.f85984d, q0Var.f57358a, q0Var.b);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.discovery.services.a aVar2 = (in.swiggy.android.discovery.services.a) cVar.f85984d;
                u4 u4Var2 = (u4) obj;
                u4Var2.getClass();
                if (u4Var2 instanceof r0) {
                    r0 r0Var = (r0) u4Var2;
                    aVar2.c(r0Var.f57366a, r0Var.f57367c, r0Var.b);
                } else if (u4Var2 instanceof p0) {
                    aVar2.a(((p0) u4Var2).f57352a);
                } else if (u4Var2 instanceof s0) {
                    aVar2.d();
                } else if (u4Var2 instanceof w0) {
                    aVar2.c("swiggy://dislike", null, null);
                } else if (u4Var2 instanceof f1) {
                    f1 f1Var = (f1) u4Var2;
                    aVar2.h(f1Var.f57264a, f1Var.b, f1Var.f57265c, f1Var.f57266d);
                } else if (u4Var2 instanceof k1) {
                    aVar2.i();
                } else if (u4Var2 instanceof s1) {
                    aVar2.j();
                } else if (u4Var2 instanceof u1) {
                    aVar2.k(((u1) u4Var2).f57396a);
                } else if (u4Var2 instanceof q1) {
                    aVar2.n(((q1) u4Var2).f57359a);
                } else if (u4Var2 instanceof y1) {
                    aVar2.m();
                } else if (u4Var2 instanceof c1) {
                    aVar2.e(((c1) u4Var2).f57239a, false);
                } else if (u4Var2 instanceof d3) {
                    aVar2.o(((d3) u4Var2).f57250a);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.feature.landing.service.g gVar2 = (in.swiggy.android.feature.landing.service.g) cVar.f85983c;
                u uVar = (u) obj;
                uVar.getClass();
                if (uVar instanceof d) {
                    String str = ((d) uVar).f49269a;
                    gVar2.getClass();
                    AppCompatActivity appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(gVar2.f49310a);
                    if (appCompatActivityO != null) {
                        gVar2.b.a(appCompatActivityO, str);
                    }
                } else if (uVar instanceof s) {
                    gVar2.q(((s) uVar).f49294a);
                } else if (uVar instanceof t) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.i0(gVar2.f49310a.getActivity(), ((t) uVar).f49295a);
                } else if (uVar instanceof p) {
                    FragmentActivity activity = gVar2.f49310a.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                } else if (uVar instanceof n) {
                    n nVar = (n) uVar;
                    gVar2.l(nVar.f49284a, nVar.b, 0L, nVar.f49285c);
                } else if (uVar instanceof m) {
                    m mVar = (m) uVar;
                    gVar2.k(null, mVar.f49282c, mVar.f49281a, mVar.b, mVar.f49283d);
                } else if (uVar instanceof c) {
                    gVar2.b(((c) uVar).f49268a);
                } else if (uVar instanceof e) {
                    in.swiggy.android.feature.landing.service.c cVar2 = gVar2.f49314f;
                    if (cVar2 != null) {
                        SwiggyRecyclerView swiggyRecyclerView = cVar2.a().p0.y;
                        swiggyRecyclerView.getClass();
                        ValueAnimator valueAnimatorF0 = h0.f0(swiggyRecyclerView, swiggyRecyclerView.getHeight(), 0);
                        valueAnimatorF0.addListener(new in.swiggy.android.clusterwidget.b(5, swiggyRecyclerView, cVar2));
                        valueAnimatorF0.start();
                        LinearLayout linearLayout = cVar2.a().p0.z;
                        in.swiggy.android.mvvm.services.k kVar = cVar2.b;
                        if (kVar == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        linearLayout.setBackground(kVar.f(in.swiggy.android.commonapp.g.default_bg_white));
                        cVar2.a().X.setVisibility(0);
                        View view = cVar2.a().D;
                        view.getClass();
                        h0.t(view);
                    }
                    in.swiggy.android.feature.collection.service.g gVar3 = gVar2.f49315g;
                    if (gVar3 != null) {
                        SwiggyRecyclerView swiggyRecyclerView2 = gVar3.a().h2.y;
                        swiggyRecyclerView2.getClass();
                        ValueAnimator valueAnimatorF1 = h0.f0(swiggyRecyclerView2, swiggyRecyclerView2.getHeight(), 0);
                        valueAnimatorF1.addListener(new in.swiggy.android.apputils.animation.a(swiggyRecyclerView2, 3));
                        valueAnimatorF1.start();
                        LinearLayout linearLayout2 = gVar3.a().h2.z;
                        in.swiggy.android.mvvm.services.k kVar2 = gVar3.f48182c;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        linearLayout2.setBackground(kVar2.f(in.swiggy.android.commonapp.g.default_bg_white));
                        gVar3.a().a2.setVisibility(0);
                        View view2 = gVar3.a().L;
                        view2.getClass();
                        h0.t(view2);
                    }
                } else if (uVar instanceof h) {
                    in.swiggy.android.feature.landing.service.c cVar3 = gVar2.f49314f;
                    if (cVar3 != null) {
                        SwiggyRecyclerView swiggyRecyclerView3 = cVar3.a().p0.y;
                        swiggyRecyclerView3.getClass();
                        h0.r(swiggyRecyclerView3, null, null, null, null);
                        LinearLayout linearLayout3 = cVar3.a().p0.z;
                        in.swiggy.android.mvvm.services.k kVar3 = cVar3.b;
                        if (kVar3 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        linearLayout3.setBackground(kVar3.f(in.swiggy.android.commonapp.g.rounded_corners_top_f0f0f5_16dp));
                        cVar3.a().X.setVisibility(8);
                        View view3 = cVar3.a().D;
                        view3.getClass();
                        h0.s(view3);
                    }
                    in.swiggy.android.feature.collection.service.g gVar4 = gVar2.f49315g;
                    if (gVar4 != null) {
                        SwiggyRecyclerView swiggyRecyclerView4 = gVar4.a().h2.y;
                        swiggyRecyclerView4.getClass();
                        h0.r(swiggyRecyclerView4, null, null, null, null);
                        LinearLayout linearLayout4 = gVar4.a().h2.z;
                        in.swiggy.android.mvvm.services.k kVar4 = gVar4.f48182c;
                        if (kVar4 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        linearLayout4.setBackground(kVar4.f(in.swiggy.android.commonapp.g.rounded_corners_top_f0f0f5_16dp));
                        gVar4.a().a2.setVisibility(8);
                        View view4 = gVar4.a().L;
                        view4.getClass();
                        h0.s(view4);
                    }
                } else if (uVar instanceof g) {
                    in.swiggy.android.feature.landing.service.c cVar4 = gVar2.f49314f;
                    if (cVar4 != null) {
                        ComposeView composeView = cVar4.a().z;
                        composeView.getClass();
                        in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView, SlideDirection.UP, SlideType.SHOW, 1000L);
                    }
                    in.swiggy.android.feature.collection.service.g gVar5 = gVar2.f49315g;
                    if (gVar5 != null) {
                        ComposeView composeView2 = gVar5.a().z;
                        composeView2.getClass();
                        in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView2, SlideDirection.UP, SlideType.SHOW, 1000L);
                    }
                } else {
                    final int i5 = 1;
                    if (uVar instanceof k) {
                        k kVar5 = (k) uVar;
                        final in.swiggy.android.tejas.feature.restaurant.model.a aVar3 = kVar5.f49279a;
                        final in.swiggy.android.feature.home.b bVar = kVar5.b;
                        gVar2.getClass();
                        aVar3.getClass();
                        in.swiggy.android.feature.landing.service.c cVar5 = gVar2.f49314f;
                        if (cVar5 != null) {
                            cVar5.a().z.setContent(new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.feature.collection.service.e
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    String str2;
                                    CtaMetaInfo meta;
                                    CtaMetaInfo meta2;
                                    CtaMetaInfo meta3;
                                    String str3;
                                    CtaMetaInfo meta4;
                                    CtaMetaInfo meta5;
                                    CtaMetaInfo meta6;
                                    int i6 = i5;
                                    String ctaTextColor = null;
                                    in.swiggy.android.tejas.feature.restaurant.model.a aVar4 = aVar3;
                                    switch (i6) {
                                        case 0:
                                            m mVar2 = (m) obj2;
                                            int iIntValue = ((Integer) obj3).intValue();
                                            i0 i0Var = (i0) mVar2;
                                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                String strD = aVar4.d();
                                                String strC = aVar4.c();
                                                if (strC != null) {
                                                    if (strC.length() == 0) {
                                                        strC = null;
                                                    }
                                                    str2 = strC;
                                                } else {
                                                    str2 = null;
                                                }
                                                CTA ctaB = aVar4.b();
                                                String ctaBgColor = (ctaB == null || (meta3 = ctaB.getMeta()) == null) ? null : meta3.getCtaBgColor();
                                                CTA ctaB2 = aVar4.b();
                                                String ctaSubTextColor = (ctaB2 == null || (meta2 = ctaB2.getMeta()) == null) ? null : meta2.getCtaSubTextColor();
                                                CTA ctaB3 = aVar4.b();
                                                if (ctaB3 != null && (meta = ctaB3.getMeta()) != null) {
                                                    ctaTextColor = meta.getCtaTextColor();
                                                }
                                                b0.c(strD, str2, ctaTextColor, ctaSubTextColor, ctaBgColor, bVar, i0Var, 0);
                                            } else {
                                                i0Var.c0();
                                            }
                                            break;
                                        default:
                                            m mVar3 = (m) obj2;
                                            int iIntValue2 = ((Integer) obj3).intValue();
                                            i0 i0Var2 = (i0) mVar3;
                                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                String strD2 = aVar4.d();
                                                String strC2 = aVar4.c();
                                                if (strC2 != null) {
                                                    if (strC2.length() == 0) {
                                                        strC2 = null;
                                                    }
                                                    str3 = strC2;
                                                } else {
                                                    str3 = null;
                                                }
                                                CTA ctaB4 = aVar4.b();
                                                String ctaBgColor2 = (ctaB4 == null || (meta6 = ctaB4.getMeta()) == null) ? null : meta6.getCtaBgColor();
                                                CTA ctaB5 = aVar4.b();
                                                String ctaSubTextColor2 = (ctaB5 == null || (meta5 = ctaB5.getMeta()) == null) ? null : meta5.getCtaSubTextColor();
                                                CTA ctaB6 = aVar4.b();
                                                if (ctaB6 != null && (meta4 = ctaB6.getMeta()) != null) {
                                                    ctaTextColor = meta4.getCtaTextColor();
                                                }
                                                b0.c(strD2, str3, ctaTextColor, ctaSubTextColor2, ctaBgColor2, bVar, i0Var2, 0);
                                            } else {
                                                i0Var2.c0();
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, true, -1842373151));
                        }
                        in.swiggy.android.feature.collection.service.g gVar6 = gVar2.f49315g;
                        if (gVar6 != null) {
                            gVar6.a().z.setContent(new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.feature.collection.service.e
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    String str2;
                                    CtaMetaInfo meta;
                                    CtaMetaInfo meta2;
                                    CtaMetaInfo meta3;
                                    String str3;
                                    CtaMetaInfo meta4;
                                    CtaMetaInfo meta5;
                                    CtaMetaInfo meta6;
                                    int i6 = i3;
                                    String ctaTextColor = null;
                                    in.swiggy.android.tejas.feature.restaurant.model.a aVar4 = aVar3;
                                    switch (i6) {
                                        case 0:
                                            m mVar2 = (m) obj2;
                                            int iIntValue = ((Integer) obj3).intValue();
                                            i0 i0Var = (i0) mVar2;
                                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                String strD = aVar4.d();
                                                String strC = aVar4.c();
                                                if (strC != null) {
                                                    if (strC.length() == 0) {
                                                        strC = null;
                                                    }
                                                    str2 = strC;
                                                } else {
                                                    str2 = null;
                                                }
                                                CTA ctaB = aVar4.b();
                                                String ctaBgColor = (ctaB == null || (meta3 = ctaB.getMeta()) == null) ? null : meta3.getCtaBgColor();
                                                CTA ctaB2 = aVar4.b();
                                                String ctaSubTextColor = (ctaB2 == null || (meta2 = ctaB2.getMeta()) == null) ? null : meta2.getCtaSubTextColor();
                                                CTA ctaB3 = aVar4.b();
                                                if (ctaB3 != null && (meta = ctaB3.getMeta()) != null) {
                                                    ctaTextColor = meta.getCtaTextColor();
                                                }
                                                b0.c(strD, str2, ctaTextColor, ctaSubTextColor, ctaBgColor, bVar, i0Var, 0);
                                            } else {
                                                i0Var.c0();
                                            }
                                            break;
                                        default:
                                            m mVar3 = (m) obj2;
                                            int iIntValue2 = ((Integer) obj3).intValue();
                                            i0 i0Var2 = (i0) mVar3;
                                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                String strD2 = aVar4.d();
                                                String strC2 = aVar4.c();
                                                if (strC2 != null) {
                                                    if (strC2.length() == 0) {
                                                        strC2 = null;
                                                    }
                                                    str3 = strC2;
                                                } else {
                                                    str3 = null;
                                                }
                                                CTA ctaB4 = aVar4.b();
                                                String ctaBgColor2 = (ctaB4 == null || (meta6 = ctaB4.getMeta()) == null) ? null : meta6.getCtaBgColor();
                                                CTA ctaB5 = aVar4.b();
                                                String ctaSubTextColor2 = (ctaB5 == null || (meta5 = ctaB5.getMeta()) == null) ? null : meta5.getCtaSubTextColor();
                                                CTA ctaB6 = aVar4.b();
                                                if (ctaB6 != null && (meta4 = ctaB6.getMeta()) != null) {
                                                    ctaTextColor = meta4.getCtaTextColor();
                                                }
                                                b0.c(strD2, str3, ctaTextColor, ctaSubTextColor2, ctaBgColor2, bVar, i0Var2, 0);
                                            } else {
                                                i0Var2.c0();
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, true, -1835040874));
                        }
                    } else if (uVar instanceof r) {
                        r rVar = (r) uVar;
                        in.swiggy.android.tejas.superV2.collection.g gVar7 = rVar.f49289a;
                        CTA cta = rVar.b;
                        String string = rVar.f49290c;
                        String str2 = rVar.f49291d;
                        in.swiggy.android.repositories.interfaces.a aVar4 = rVar.f49292e;
                        in.swiggy.android.analytics.impl.a aVar5 = rVar.f49293f;
                        Fragment fragment = gVar2.f49313e;
                        String str3 = "";
                        if (Intrinsics.e(cta.getType(), "BUY_SWIGGY_SUPER")) {
                            FragmentActivity activity2 = fragment.getActivity();
                            if (activity2 != null) {
                                new in.swiggy.android.commonapp.navigator.a(15).init(activity2);
                            }
                            in.swiggy.android.feature.payment.services.interfaces.a aVar6 = gVar2.f49321m;
                            if (aVar6 == null) {
                                Intrinsics.l("paymentCartObjectServiceImpl");
                                throw null;
                            }
                            SharedPreferences sharedPreferences = gVar2.f49312d;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            String strValueOf = String.valueOf(gVar7 != null ? gVar7.getId() : null);
                            if (string == null) {
                                SharedPreferences sharedPreferences2 = gVar2.f49312d;
                                if (sharedPreferences2 == null) {
                                    Intrinsics.l("sharedPreferences");
                                    throw null;
                                }
                                string = sharedPreferences2.getString("current_city_id", null);
                                if (string == null) {
                                    string = "";
                                }
                            }
                            LynxData lynxDataC = ((in.swiggy.android.feature.payment.services.a) aVar6).c(sharedPreferences, strValueOf, string, str2);
                            int requestCode = lynxDataC.getRequestCode();
                            Context f30397e2 = fragment.getF30397e();
                            Intent intent = f30397e2 != null ? new Intent(f30397e2, (Class<?>) LynxActivity.class) : null;
                            if (intent != null) {
                                intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxDataC, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    fragment.startActivity(intent, null);
                                } else {
                                    fragment.startActivityForResult(intent, requestCode);
                                }
                            }
                        } else if (Intrinsics.e(cta.getType(), "ADD_SWIGGY_SUPER")) {
                            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                            fragmentActivityRequireActivity.getClass();
                            Intent intent2 = new Intent();
                            intent2.putExtra("superV2SelectedPlanId", String.valueOf(gVar7 != null ? gVar7.getId() : null));
                            fragmentActivityRequireActivity.setResult(-1, intent2);
                            fragmentActivityRequireActivity.finish();
                            String strValueOf2 = String.valueOf(gVar7 != null ? gVar7.getId() : null);
                            String strN = ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).N();
                            if (strN == null) {
                                strN = "";
                            }
                            if (gVar7 == null || (duration = gVar7.getDuration()) == null) {
                                duration = "";
                            }
                            if (gVar7 != null && (priceComPerMonth = gVar7.getPriceComPerMonth()) != null) {
                                str3 = priceComPerMonth;
                            }
                            aVar5.m(strValueOf2, strN, duration, str3);
                        }
                    } else if (uVar instanceof l) {
                        ((l) uVar).f49280a.invoke(Boolean.valueOf(gVar2.i()));
                    } else if (uVar instanceof o) {
                        gVar2.getClass();
                        AtomicBoolean atomicBoolean = TnsApiWorker.o;
                        Context f30397e3 = gVar2.f49313e.getF30397e();
                        IFeatureFlags iFeatureFlags = gVar2.t;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        in.swiggy.android.analytics.gtm.b.e(f30397e3, iFeatureFlags, false);
                    } else if (uVar instanceof f) {
                        f fVar = (f) uVar;
                        boolean z = fVar.f49271a;
                        String str4 = fVar.b;
                        String str5 = fVar.f49272c;
                        String str6 = fVar.f49273d;
                        gVar2.getClass();
                        str4.getClass();
                        str5.getClass();
                        str6.getClass();
                        in.swiggy.android.feature.landing.service.c cVar6 = gVar2.f49314f;
                        if (cVar6 != null) {
                            if (z) {
                                cVar6.a().p0.x.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.feature.collection.service.d(str4, str6, str5, i5), true, -1162674315));
                                ComposeView composeView3 = cVar6.a().p0.x;
                                composeView3.getClass();
                                if (composeView3.getVisibility() != 0) {
                                    cVar6.a().p0.E.setVisibility(0);
                                    ComposeView composeView4 = cVar6.a().p0.x;
                                    composeView4.getClass();
                                    in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView4, SlideDirection.UP, SlideType.SHOW, 200L);
                                }
                            } else {
                                ComposeView composeView5 = cVar6.a().p0.x;
                                composeView5.getClass();
                                in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView5, SlideDirection.DOWN, SlideType.HIDE, 200L);
                                cVar6.a().p0.E.setVisibility(8);
                            }
                        }
                        in.swiggy.android.feature.collection.service.g gVar8 = gVar2.f49315g;
                        if (gVar8 != null) {
                            if (z) {
                                gVar8.a().h2.x.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.feature.collection.service.d(str4, str6, str5, i3), true, -962725246));
                                if (!gVar8.a().h2.x.isShown()) {
                                    gVar8.a().h2.E.setVisibility(0);
                                    ComposeView composeView6 = gVar8.a().h2.x;
                                    composeView6.getClass();
                                    in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView6, SlideDirection.UP, SlideType.SHOW, 200L);
                                }
                            } else {
                                ComposeView composeView7 = gVar8.a().h2.x;
                                composeView7.getClass();
                                in.swiggy.android.widget.griddishfirst.view.di.a.S(composeView7, SlideDirection.DOWN, SlideType.HIDE, 200L);
                                gVar8.a().h2.E.setVisibility(8);
                            }
                        }
                    } else if (uVar instanceof i) {
                        i iVar = (i) uVar;
                        gVar2.g(iVar.f49276a, iVar.b);
                    } else if (uVar instanceof j) {
                        j jVar = (j) uVar;
                        gVar2.h(jVar.f49277a, jVar.b, jVar.f49278c);
                    } else if (uVar instanceof q) {
                        in.swiggy.koordinates.core.e eVar = ((q) uVar).f49288a;
                        gVar2.getClass();
                        eVar.getClass();
                        HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(gVar2.f49313e);
                        if (homeActivityQ != null) {
                            homeActivityQ.H1(eVar);
                        }
                    } else {
                        if (!(uVar instanceof b)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        gVar2.a(((b) uVar).f49267a);
                    }
                }
                return Unit.f87273a;
        }
    }
}
