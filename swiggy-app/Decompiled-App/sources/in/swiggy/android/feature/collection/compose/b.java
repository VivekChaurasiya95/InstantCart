package in.swiggy.android.feature.collection.compose;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.internal.r;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.home.bookinghud.h;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.vegmode.j;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.header_widget.analytics.PmmHeaderAnalyticsEvent$Interaction;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.imPdp.viewmodels.v;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.interfaces.m;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.a0;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.nux.viewmodels.loginsignup.n;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.OutLetTimingData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.TimingsInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ItemData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.android.widget.rxcards.kit.contracts.g;
import in.swiggy.android.widget.rxcards.viewmodels.p;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48014a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48016d;

    public /* synthetic */ b(int i2, Object obj, Object obj2, Object obj3) {
        this.f48014a = i2;
        this.b = obj;
        this.f48015c = obj2;
        this.f48016d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c4  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA ctaA;
        Analytics analytics;
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        long j2;
        TimingsInfoData timingsInfo;
        OutLetTimingData outletTiming;
        String title;
        List<TextInfo> infoList;
        Activity activity;
        int i2 = 22;
        Object obj = null;
        link = null;
        String link = null;
        switch (this.f48014a) {
            case 0:
                c cVar = (c) this.b;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f48015c;
                Function0 function0 = (Function0) this.f48016d;
                if (cVar.a()) {
                    ref$BooleanRef.f87424a = true;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar = (in.swiggy.android.tejas.feature.menu.explicitsignals.d) this.b;
                in.swiggy.android.feature.explicitSignals.helpers.d dVar2 = (in.swiggy.android.feature.explicitSignals.helpers.d) this.f48015c;
                g gVar = (g) this.f48016d;
                if (dVar.getMarkDislike()) {
                    dVar2.e(gVar);
                } else {
                    k kVar = dVar2.f48668f;
                    gVar.getClass();
                    Restaurant data = ((p) gVar).f77997a.getData();
                    dVar2.f48675m.put(data.mId, gVar);
                    ObservableArrayList observableArrayList = dVar2.f48665c;
                    int iIndexOf = observableArrayList.indexOf(gVar);
                    if (iIndexOf > -1) {
                        observableArrayList.remove(iIndexOf);
                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar2 = new in.swiggy.dls.componentkit.snackbar.datamodels.g(w.m(data.mName, " ", kVar.getString(i.unhide_notify_message)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.a(kVar.getString(i.undo_text), new r(dVar2, iIndexOf, gVar, 12)), ((in.swiggy.android.commons.utils.contextservice.b) dVar2.f48669g).H() ? 10000L : 4000L, false, new in.swiggy.android.dls.a(l.o(data.mName, kVar.getString(i.unhide_notify_message)), kVar.getString(i.undo_unhide_text_a11y)), 82);
                        in.swiggy.android.mndutils.explicitSignals.helpers.a aVar = dVar2.f48672j;
                        if (aVar != null) {
                            aVar.t3(gVar2);
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                h hVar = (h) this.b;
                AnalyticsData analyticsData = (AnalyticsData) this.f48015c;
                CTA cta = (CTA) this.f48016d;
                hVar.f(analyticsData);
                in.swiggy.android.mndutils.interfaces.p.d(hVar.f49003d, cta.getLink(), null, 6);
                return Unit.f87273a;
            case 3:
                h hVar2 = (h) this.b;
                NBAWidgetV2ItemData nBAWidgetV2ItemData = (NBAWidgetV2ItemData) this.f48015c;
                String str = (String) this.f48016d;
                CTA cta2 = nBAWidgetV2ItemData.getCta();
                hVar2.f(cta2 != null ? cta2.getAnalytics() : null);
                in.swiggy.android.mndutils.interfaces.p.d(hVar2.f49003d, str, null, 6);
                return Unit.f87273a;
            case 4:
                h hVar3 = (h) this.b;
                AnalyticsData analyticsData2 = (AnalyticsData) this.f48015c;
                String str2 = (String) this.f48016d;
                if (analyticsData2 != null && hVar3.q.add(str2)) {
                    ((in.swiggy.android.overlays.trackCrouton.analytics.a) hVar3.r.getF87262a()).c(analyticsData2);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.feature.home.grid.nativemn.b bVar = (in.swiggy.android.feature.home.grid.nativemn.b) this.b;
                return new in.swiggy.android.mxn.menu.d(bVar.G, (in.swiggy.android.commons.utils.contextservice.c) this.f48015c, bVar.v3, 0, (in.swiggy.android.differentialapps.b) this.f48016d, null, null);
            case 6:
                return new in.swiggy.android.mxn.feature.home.offer.e(((in.swiggy.android.feature.home.grid.nativemn.b) this.b).G, (in.swiggy.android.commons.utils.contextservice.c) this.f48015c, (k) this.f48016d);
            case 7:
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) this.b;
                k kVar2 = (k) this.f48015c;
                AppType appType = (AppType) this.f48016d;
                kVar2.getClass();
                appType.getClass();
                return com.bumptech.glide.d.h0(appType) ? in.swiggy.android.commons.utils.contextservice.c.l(cVar2, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_215dp), 0, "Toing/filters.png", null, 56) : in.swiggy.android.commons.utils.contextservice.c.l(cVar2, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_215dp), 0, "discovery/discovery-empty-state.png", null, 56);
            case 8:
                in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) this.b;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) this.f48015c;
                Map map = (Map) this.f48016d;
                fVar.D = eVar.j();
                in.swiggy.android.facets.a aVar2 = fVar.d2;
                if (aVar2 != null) {
                    aVar2.B2(eVar, fVar.c0, fVar.e1, map);
                }
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.feature.search.facets.f) this.b).z1((in.swiggy.android.tejas.feature.listing.facets.model.e) this.f48015c, (Facet) this.f48016d, null);
                return Unit.f87273a;
            case 10:
                View view = (View) this.b;
                in.swiggy.android.feature.vegmode.l lVar = (in.swiggy.android.feature.vegmode.l) this.f48015c;
                j jVar = (j) this.f48016d;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                lVar.f50602i.invoke(jVar);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c cVar3 = (in.swiggy.android.discovery.dynamicbottombar.mapper.l1Mapper.c) this.b;
                t tVar = (t) this.f48015c;
                String str3 = (String) this.f48016d;
                in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("", "food-page");
                ((in.swiggy.android.blpathways.b) ((dagger.a) cVar3.b).get()).f30530i = true;
                int i3 = FoodDiscoveryFragment.m2;
                boolean z = tVar != null ? ((o) tVar).p1 : false;
                FoodDiscoveryFragment foodDiscoveryFragment = new FoodDiscoveryFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean("launch_call_completed", z);
                bundle.putString("launchReferrer", str3);
                bundle.putString("deeplink", str3);
                foodDiscoveryFragment.setArguments(bundle);
                foodDiscoveryFragment.U1 = tVar;
                return foodDiscoveryFragment;
            case 12:
                t tVar2 = (t) this.b;
                in.swiggy.android.blpathways.tutorial.g gVar3 = (in.swiggy.android.blpathways.tutorial.g) this.f48015c;
                FoodDiscoveryFragment foodDiscoveryFragment2 = (FoodDiscoveryFragment) this.f48016d;
                int i4 = FoodDiscoveryFragment.m2;
                ((o) tVar2).r0(gVar3);
                foodDiscoveryFragment2.l2 = null;
                in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.PATHWAYS);
                y yVar = (y) foodDiscoveryFragment2.u1();
                in.swiggy.android.blpathways.viewmodel.h hVar4 = (in.swiggy.android.blpathways.viewmodel.h) yVar.q4().E.getF87262a();
                in.swiggy.android.blpathways.analytics.a aVar3 = hVar4.q;
                String str4 = hVar4.B;
                aVar3.getClass();
                str4.getClass();
                Map mapG = p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar3.b), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str4));
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f30520a;
                if (aVar4 != null) {
                    aVar4.d(aVar4.s("food-page", "pathways_onboarding_click", "okay_got_it", 0, "", mapG));
                }
                yVar.e6(false);
                return Unit.f87273a;
            case 13:
                k0 k0Var = (k0) this.b;
                String str5 = (String) this.f48015c;
                String str6 = ((in.swiggy.android.mrocrouton.a) this.f48016d).f57477a;
                k0Var.getClass();
                str5.getClass();
                ((in.swiggy.android.analytics.interfaces.a) k0Var.w().get()).a(((in.swiggy.android.analytics.interfaces.a) k0Var.w().get()).f(9999, k0Var.v(), "impression-clear-cart-crouton", "impression-popup", k0.z(str5, str6, false)));
                return Unit.f87273a;
            case 14:
                in.swiggy.android.fragments.scenesOnboarding.d dVar3 = (in.swiggy.android.fragments.scenesOnboarding.d) this.b;
                in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) this.f48015c;
                ApiSource apiSource = (ApiSource) this.f48016d;
                MutableLiveData mutableLiveData = dVar3.r;
                if (Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE)) {
                    dVar3.Y3((in.swiggy.android.tejas.h) fVar2);
                } else {
                    mutableLiveData.observeForever(new com.moengage.sdk.debugger.e(29, new in.swiggy.android.dls.span.d(dVar3, fVar2, apiSource)));
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.commonapp_kit.feature.header.g gVar4 = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                in.swiggy.android.header_widget.analytics.b bVar3 = (in.swiggy.android.header_widget.analytics.b) this.f48015c;
                Function0 function1 = (Function0) this.f48016d;
                PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction = PmmHeaderAnalyticsEvent$Interaction.IMPRESSION;
                in.swiggy.android.commonapp_kit.feature.header.e eVar2 = gVar4 instanceof in.swiggy.android.commonapp_kit.feature.header.e ? (in.swiggy.android.commonapp_kit.feature.header.e) gVar4 : null;
                in.swiggy.android.tejas.feature.header.model.d dVar4 = eVar2 != null ? eVar2.f31841a : null;
                if (dVar4 != null) {
                    bVar3.g(new in.swiggy.android.header_widget.analytics.h(dVar4, pmmHeaderAnalyticsEvent$Interaction, false));
                }
                function1.invoke();
                return Unit.f87273a;
            case 16:
                in.swiggy.android.commonapp_kit.feature.header.g gVar5 = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                in.swiggy.android.header_widget.analytics.b bVar4 = (in.swiggy.android.header_widget.analytics.b) this.f48015c;
                Function1 function2 = (Function1) this.f48016d;
                PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction2 = PmmHeaderAnalyticsEvent$Interaction.CLICK;
                boolean z2 = gVar5 instanceof in.swiggy.android.commonapp_kit.feature.header.e;
                in.swiggy.android.commonapp_kit.feature.header.e eVar3 = z2 ? (in.swiggy.android.commonapp_kit.feature.header.e) gVar5 : null;
                in.swiggy.android.tejas.feature.header.model.d dVar5 = eVar3 != null ? eVar3.f31841a : null;
                if (dVar5 != null) {
                    bVar4.g(new in.swiggy.android.header_widget.analytics.h(dVar5, pmmHeaderAnalyticsEvent$Interaction2, false));
                }
                in.swiggy.android.commonapp_kit.feature.header.e eVar4 = z2 ? (in.swiggy.android.commonapp_kit.feature.header.e) gVar5 : null;
                if (eVar4 != null && (ctaA = eVar4.f31841a.a()) != null) {
                    link = ctaA.getLink();
                }
                if (link != null && link.length() != 0) {
                    function2.invoke(link);
                }
                return Unit.f87273a;
            case 17:
                ((Function2) this.b).invoke((OfferCallout) this.f48015c, (String) this.f48016d);
                return Unit.f87273a;
            case 18:
                u uVar = (u) this.b;
                OfferCallout offerCallout = (OfferCallout) this.f48015c;
                String str7 = (String) this.f48016d;
                Cta cta3 = offerCallout.getCta();
                if (cta3 != null && (analytics = cta3.getAnalytics()) != null) {
                    LinkedHashMap linkedHashMapB4 = uVar.b4(uVar.m3);
                    Map<String, String> extraData = analytics.getExtraData();
                    if (extraData != null) {
                        linkedHashMapB4.putAll(extraData);
                    }
                    linkedHashMapB4.put("bl", "IM");
                    linkedHashMapB4.remove("itemId");
                    IMProductWithAnalytics iMProductWithAnalytics = uVar.Z1;
                    if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null && (variations = item.getVariations()) != null) {
                        for (Object obj2 : variations) {
                            if (Intrinsics.e(((Variation) obj2).getSpinId(), str7)) {
                                obj = obj2;
                                variation = (Variation) obj;
                                if (variation != null) {
                                    linkedHashMapB4.put("storeId", variation.getStoreId());
                                }
                            }
                        }
                        variation = (Variation) obj;
                        if (variation != null) {
                            linkedHashMapB4.put("storeId", variation.getStoreId());
                        }
                    }
                    in.swiggy.android.analytics.interfaces.a aVarK = uVar.k();
                    String screenName = analytics.getScreenName();
                    String clickObjectName = analytics.getClickObjectName();
                    String str8 = clickObjectName == null ? "-" : clickObjectName;
                    String value = analytics.getValue();
                    String str9 = value == null ? "-" : value;
                    Integer position = analytics.getPosition();
                    uVar.k().d(aVarK.s(screenName, str8, str9, position != null ? position.intValue() : 0, analytics.getContext(), linkedHashMapB4));
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) this.b;
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) this.f48015c;
                in.swiggy.android.imPdp.viewmodels.w wVar = (in.swiggy.android.imPdp.viewmodels.w) this.f48016d;
                return new in.swiggy.android.imPdp.viewmodels.j(jVar2, iVar, wVar.a4, wVar.k(), wVar.r4().f(StoreType.PRIMARY), new v(wVar, 5));
            case 20:
                ((in.swiggy.android.instamart_widgets.userpasswidget.f) this.b).R3((Variation) this.f48015c, (InstamartProduct) this.f48016d);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.instamart_widgets_kit.bindingadapters.l lVar2 = (in.swiggy.android.instamart_widgets_kit.bindingadapters.l) this.b;
                RecyclerView recyclerView = (RecyclerView) this.f48015c;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) this.f48016d;
                com.moengage.pushbase.activities.d dVar6 = new com.moengage.pushbase.activities.d(i2, recyclerView, lVar2, cVar4);
                lVar2.f55011d = dVar6;
                synchronized (cVar4) {
                    Long l2 = cVar4.f74433e;
                    j2 = 0;
                    if (l2 != null) {
                        long jNanoTime = 0 - ((System.nanoTime() - l2.longValue()) / Constants.Network.MAX_PAYLOAD_SIZE);
                        j2 = jNanoTime >= 0 ? jNanoTime : 0L;
                    }
                }
                recyclerView.postDelayed(dVar6, j2);
                return Unit.f87273a;
            case 22:
                ((in.swiggy.android.mvvm.services.g) this.b).U((String) this.f48015c, (Restaurant) this.f48016d, "click-cross-replace-item-popup");
                return Unit.f87273a;
            case 23:
                a0 a0Var = (a0) this.b;
                in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) this.f48015c;
                in.swiggy.android.tejas.oldapi.network.responses.a0 a0Var2 = (in.swiggy.android.tejas.oldapi.network.responses.a0) this.f48016d;
                com.facebook.appevents.internal.e.G(a0Var);
                a0Var.d().t(Boolean.FALSE);
                a0Var.a().t(pVar != null ? in.swiggy.android.tejas.oldapi.network.responses.p.b(pVar, a0Var2) : null);
                return Unit.f87273a;
            case 24:
                EntityShortInfoData entityShortInfoData = (EntityShortInfoData) this.b;
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar6 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) this.f48015c;
                List list = (List) this.f48016d;
                if (entityShortInfoData != null && (timingsInfo = entityShortInfoData.getTimingsInfo()) != null && (outletTiming = timingsInfo.getOutletTiming()) != null && (title = outletTiming.getTitle()) != null && title.length() != 0 && (infoList = outletTiming.getInfoList()) != null && !infoList.isEmpty()) {
                    OutletTimingData outletTimingData = new OutletTimingData(outletTiming.getTitle(), gVar6.R0().e(gVar6.f58528d, null, gVar6.f58529e), list, null);
                    in.swiggy.android.analytics.interfaces.a aVarQ0 = gVar6.Q0();
                    AnalyticsData analyticsData3 = gVar6.f58527c;
                    gVar6.Q0().d(aVarQ0.f(gVar6.b, analyticsData3 != null ? analyticsData3.getScreenName() : null, "entity_info_masthead", "operational_timing", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", gVar6.f58526a.getEntityId())))));
                    gVar6.I0().f42388a.setValue(new in.swiggy.android.commons.utils.l(new m(outletTimingData)));
                }
                return Unit.f87273a;
            case 25:
                com.google.android.exoplayer2.util.k kVar3 = (com.google.android.exoplayer2.util.k) this.b;
                in.swiggy.android.giftingCart.d dVar7 = (in.swiggy.android.giftingCart.d) this.f48015c;
                ListingMenuItem listingMenuItem = (ListingMenuItem) this.f48016d;
                in.swiggy.android.widget.instamart.item.kit.b bVar5 = (in.swiggy.android.widget.instamart.item.kit.b) kVar3.f19718d;
                kVar3.g("click-item-decrement", String.valueOf(bVar5.f74367d), String.valueOf(bVar5.f74366c));
                dVar7.f(new in.swiggy.android.giftingCartKit.operations.a(listingMenuItem.getMenuItem(), listingMenuItem.getRestaurant(), listingMenuItem.getMenuItem().mIsVeg ? MenuItem.VEG : MenuItem.NON_VEG));
                return Unit.f87273a;
            case 26:
                n nVar = (n) this.b;
                in.swiggy.android.tejas.commons.api.models.a aVar5 = (in.swiggy.android.tejas.commons.api.models.a) this.f48015c;
                m0 m0Var = (m0) this.f48016d;
                LoginSignupServices loginSignupServices = nVar.I;
                loginSignupServices.J(aVar5, nVar.d4());
                boolean zE = Intrinsics.e(nVar.a4().getString("android_enable_abuse_breach_feature", "true"), "true");
                if (m0Var.mSwiggyOneAbuseBreach && zE) {
                    String str10 = m0Var.mSwiggyOneDeviceLimit;
                    str10.getClass();
                    loginSignupServices.getClass();
                    in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) loginSignupServices.f12629a;
                    if (mVar != null && (activity = mVar.getActivity()) != null) {
                        loginSignupServices.H();
                        int i5 = LoginLimitErrorActivity.J;
                        in.swiggy.android.feature.egregiouscart.d.a0(22, activity, CLConstants.LABEL_ACCOUNT, str10);
                    }
                } else {
                    loginSignupServices.P();
                    ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).q0();
                }
                nVar.p4();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.orderdetails.viewmodel.account.g gVar7 = (in.swiggy.android.orderdetails.viewmodel.account.g) this.b;
                Order order = (Order) this.f48015c;
                ICartService iCartService = (ICartService) this.f48016d;
                in.swiggy.android.constants.f.f39056d.clear();
                gVar7.r4(order, iCartService);
                return Unit.f87273a;
            case 28:
                in.swiggy.android.overlays.trackCrouton.ui.a aVar6 = (in.swiggy.android.overlays.trackCrouton.ui.a) this.b;
                String str11 = (String) this.f48015c;
                Function1 function3 = (Function1) this.f48016d;
                aVar6.c(str11, false);
                function3.invoke(Integer.valueOf(aVar6.f61567l));
                return Unit.f87273a;
            default:
                in.swiggy.android.reels.usecase.b bVar6 = (in.swiggy.android.reels.usecase.b) this.b;
                in.swiggy.android.analytics.gtm.c cVarF = bVar6.f62497a.f(0, bVar6.f62501f, "click-favorite-button-item", (String) this.f48015c, JSONObjectInstrumentation.toString(new JSONObject(o0.b(new Pair("Favorite", Boolean.valueOf(((ObservableBoolean) this.f48016d).b))))));
                cVarF.getClass();
                return cVarF;
        }
    }
}
