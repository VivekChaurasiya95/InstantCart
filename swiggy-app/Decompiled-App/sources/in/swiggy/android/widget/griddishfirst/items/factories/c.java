package in.swiggy.android.widget.griddishfirst.items.factories;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.dynamicwidget.g;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widgetitem.dishfirst.h;
import in.swiggy.android.widgetitem.dishfirst.l;
import in.swiggy.android.widgetitem.dishfirst.o;
import in.swiggy.android.widgetitem.dishfirst.p;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.griddishfirst.items.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73098a;

    public /* synthetic */ c(int i2) {
        this.f73098a = i2;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [in.swiggy.android.widget.griddishfirst.items.factories.b] */
    /* JADX WARN: Type inference failed for: r4v3, types: [in.swiggy.android.widget.griddishfirst.items.factories.a] */
    @Override // in.swiggy.android.widget.griddishfirst.items.b
    public final in.swiggy.android.widget.commons.d a(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, final in.swiggy.android.widget.griddishfirst.items.a aVar2) {
        final int i3 = 1;
        switch (this.f73098a) {
            case 0:
                HashMap map = new HashMap();
                boolean zC0 = h0.c0(aVar.getMenuItem().getMenuItem(), aVar.getMenuItem().getRestaurant());
                in.swiggy.android.widget.griddishfirst.e eVar = aVar2.f73093l;
                int i4 = aVar2.f73089h;
                int i5 = aVar2.f73088g;
                int i6 = aVar2.f73086e;
                Lazy lazy = eVar.U;
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar3 = eVar.f73068k;
                WidgetType widgetType = WidgetType.WIDGET_TYPE_DISH_FIRST;
                GridDishFirstSection gridDishFirstSection = aVar2.f73083a;
                AnalyticsData analyticsDataF = aVar3.f(aVar, i2, widgetType, gridDishFirstSection.getMenuCategoryIdentifier(), map);
                if (analyticsDataF.getExtraData() == null) {
                    analyticsDataF.setExtraData(new LinkedHashMap());
                }
                Map<String, String> extraData = analyticsDataF.getExtraData();
                if (!u.K(extraData)) {
                    extraData = null;
                }
                if (extraData != null) {
                    coil3.svg.internal.a.g(aVar.getMenuItem().getRestaurant(), extraData);
                }
                final androidx.camera.view.c cVar = new androidx.camera.view.c(aVar.getMenuItem(), eVar.c(), eVar.C, gridDishFirstSection.getDishCollectionType());
                if (!zC0) {
                    k kVarS = eVar.s();
                    IFeatureFlags iFeatureFlagsN = eVar.n();
                    i iVarK = eVar.k();
                    j jVarL = eVar.l();
                    in.swiggy.android.cartkit.interfaces.a aVar4 = eVar.t;
                    in.swiggy.android.dishkit.interfaces.a aVar5 = eVar.u;
                    in.swiggy.android.listingkit.interfaces.k kVarE = eVar.e();
                    ICartServiceProvider iCartServiceProviderC = eVar.c();
                    boolean showMetaInfo = gridDishFirstSection.getShowMetaInfo();
                    io.reactivex.internal.disposables.a aVarU = eVar.u();
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = eVar.f73067j;
                    SharedPreferences sharedPreferencesT = eVar.t();
                    in.swiggy.android.repositories.interfaces.b bVarW = eVar.w();
                    in.swiggy.android.listingkit.handlers.c cVar3 = eVar.C;
                    in.swiggy.android.analytics.interfaces.a aVar6 = eVar.f73063f;
                    String str = aVar2.f73087f;
                    String strValueOf = String.valueOf(i6);
                    Integer position = analyticsDataF.getPosition();
                    return new o(aVar, kVarS, iFeatureFlagsN, iVarK, jVarL, aVar4, aVar5, kVarE, iCartServiceProviderC, sharedPreferencesT, bVarW, cVar2, showMetaInfo, aVarU, cVar3, aVar6, str, String.valueOf(position != null ? position.intValue() : 9999), strValueOf, analyticsDataF, null, eVar.f73068k, i5 != 0 ? Integer.valueOf(i5) : null, i4 != 0 ? Integer.valueOf(i4) : null, eVar.f(), cVar, aVar2.f73090i, null, null, eVar.v(), new Function0() { // from class: in.swiggy.android.widget.griddishfirst.items.factories.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i3;
                            androidx.camera.view.c cVar4 = cVar;
                            in.swiggy.android.widget.griddishfirst.items.a aVar7 = aVar2;
                            switch (i7) {
                                case 0:
                                    in.swiggy.android.widgetitem.dishfirst.kit.c cVar5 = aVar7.f73093l.J;
                                    if (cVar5 != null) {
                                        cVar5.f79491a = cVar4;
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("crossSellSharedViewModel");
                                    throw null;
                                default:
                                    in.swiggy.android.widgetitem.dishfirst.kit.c cVar6 = aVar7.f73093l.J;
                                    if (cVar6 != null) {
                                        cVar6.f79491a = cVar4;
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("crossSellSharedViewModel");
                                    throw null;
                            }
                        }
                    }, new Function1() { // from class: in.swiggy.android.widget.griddishfirst.items.factories.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i7 = i3;
                            in.swiggy.android.widget.griddishfirst.items.a aVar7 = aVar2;
                            o oVar = (o) obj;
                            switch (i7) {
                                case 0:
                                    oVar.getClass();
                                    in.swiggy.android.widgetitem.dishfirst.kit.c cVar4 = aVar7.f73093l.J;
                                    if (cVar4 != null) {
                                        cVar4.b = oVar;
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("crossSellSharedViewModel");
                                    throw null;
                                default:
                                    oVar.getClass();
                                    in.swiggy.android.widgetitem.dishfirst.kit.c cVar5 = aVar7.f73093l.J;
                                    if (cVar5 != null) {
                                        cVar5.b = oVar;
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("crossSellSharedViewModel");
                                    throw null;
                            }
                        }
                    }, eVar.r(), eVar.q(), eVar.b(), aVar2.f73085d, aVar2.u, (g) lazy.getF87262a(), 940572672, 96);
                }
                k kVarS2 = eVar.s();
                IFeatureFlags iFeatureFlagsN2 = eVar.n();
                i iVarK2 = eVar.k();
                j jVarL2 = eVar.l();
                in.swiggy.android.cartkit.interfaces.a aVar7 = eVar.t;
                in.swiggy.android.dishkit.interfaces.a aVar8 = eVar.u;
                in.swiggy.android.listingkit.interfaces.k kVarE2 = eVar.e();
                ICartServiceProvider iCartServiceProviderC2 = eVar.c();
                boolean showMetaInfo2 = gridDishFirstSection.getShowMetaInfo();
                io.reactivex.internal.disposables.a aVarU2 = eVar.u();
                in.swiggy.android.commons.utils.contextservice.c cVar4 = eVar.f73067j;
                SharedPreferences sharedPreferencesT2 = eVar.t();
                in.swiggy.android.repositories.interfaces.b bVarW2 = eVar.w();
                in.swiggy.android.listingkit.handlers.c cVar5 = eVar.C;
                in.swiggy.android.analytics.interfaces.a aVar9 = eVar.f73063f;
                String str2 = aVar2.f73087f;
                String strValueOf2 = String.valueOf(i6);
                Integer position2 = analyticsDataF.getPosition();
                String strValueOf3 = String.valueOf(position2 != null ? position2.intValue() : 9999);
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar10 = eVar.f73068k;
                Integer numValueOf = i5 != 0 ? Integer.valueOf(i5) : null;
                final int i7 = 0;
                return new p(aVar, kVarS2, iFeatureFlagsN2, iVarK2, jVarL2, aVar7, aVar8, kVarE2, iCartServiceProviderC2, sharedPreferencesT2, bVarW2, cVar4, showMetaInfo2, aVarU2, cVar5, aVar9, str2, strValueOf3, strValueOf2, analyticsDataF, aVar10, numValueOf, i4 != 0 ? Integer.valueOf(i4) : null, eVar.f(), cVar, aVar2.f73090i, eVar.v(), new Function0() { // from class: in.swiggy.android.widget.griddishfirst.items.factories.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i8 = i7;
                        androidx.camera.view.c cVar6 = cVar;
                        in.swiggy.android.widget.griddishfirst.items.a aVar11 = aVar2;
                        switch (i8) {
                            case 0:
                                in.swiggy.android.widgetitem.dishfirst.kit.c cVar7 = aVar11.f73093l.J;
                                if (cVar7 != null) {
                                    cVar7.f79491a = cVar6;
                                    return Unit.f87273a;
                                }
                                Intrinsics.l("crossSellSharedViewModel");
                                throw null;
                            default:
                                in.swiggy.android.widgetitem.dishfirst.kit.c cVar8 = aVar11.f73093l.J;
                                if (cVar8 != null) {
                                    cVar8.f79491a = cVar6;
                                    return Unit.f87273a;
                                }
                                Intrinsics.l("crossSellSharedViewModel");
                                throw null;
                        }
                    }
                }, new Function1() { // from class: in.swiggy.android.widget.griddishfirst.items.factories.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i8 = i7;
                        in.swiggy.android.widget.griddishfirst.items.a aVar11 = aVar2;
                        o oVar = (o) obj;
                        switch (i8) {
                            case 0:
                                oVar.getClass();
                                in.swiggy.android.widgetitem.dishfirst.kit.c cVar6 = aVar11.f73093l.J;
                                if (cVar6 != null) {
                                    cVar6.b = oVar;
                                    return Unit.f87273a;
                                }
                                Intrinsics.l("crossSellSharedViewModel");
                                throw null;
                            default:
                                oVar.getClass();
                                in.swiggy.android.widgetitem.dishfirst.kit.c cVar7 = aVar11.f73093l.J;
                                if (cVar7 != null) {
                                    cVar7.b = oVar;
                                    return Unit.f87273a;
                                }
                                Intrinsics.l("crossSellSharedViewModel");
                                throw null;
                        }
                    }
                }, eVar.r(), eVar.q(), eVar.b(), aVar2.f73085d, (g) lazy.getF87262a());
            case 1:
                in.swiggy.android.widget.griddishfirst.e eVar2 = aVar2.f73093l;
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar11 = eVar2.f73068k;
                WidgetType widgetType2 = WidgetType.WIDGET_TYPE_DISH_FIRST;
                GridDishFirstSection gridDishFirstSection2 = aVar2.f73083a;
                AnalyticsData analyticsDataF2 = aVar11.f(aVar, i2, widgetType2, gridDishFirstSection2.getMenuCategoryIdentifier(), null);
                if (analyticsDataF2.getExtraData() == null) {
                    analyticsDataF2.setExtraData(new LinkedHashMap());
                }
                Map<String, String> extraData2 = analyticsDataF2.getExtraData();
                Map<String, String> map2 = u.K(extraData2) ? extraData2 : null;
                if (map2 != null) {
                    coil3.svg.internal.a.g(aVar.getMenuItem().getRestaurant(), map2);
                }
                ListingMenuItem menuItem = aVar.getMenuItem();
                Restaurant restaurant = aVar.getMenuItem().getRestaurant();
                io.reactivex.internal.disposables.a aVarU3 = eVar2.u();
                in.swiggy.android.cartkit.interfaces.a aVar12 = eVar2.t;
                in.swiggy.android.listingkit.handlers.a aVar13 = eVar2.D;
                in.swiggy.android.dishkit.interfaces.a aVar14 = eVar2.u;
                in.swiggy.android.listingkit.interfaces.k kVarE3 = eVar2.e();
                AppType appType = aVar2.f73090i;
                boolean z = aVar2.b;
                androidx.camera.view.c cVar6 = new androidx.camera.view.c(aVar.getMenuItem(), eVar2.c(), eVar2.C, gridDishFirstSection2.getDishCollectionType());
                String strValueOf4 = String.valueOf(aVar2.f73086e);
                Integer position3 = analyticsDataF2.getPosition();
                h hVar = new h(menuItem, restaurant, analyticsDataF2, aVarU3, aVar12, aVar13, aVar14, kVarE3, String.valueOf(position3 != null ? position3.intValue() : 9999), appType, z, !aVar.getHideRestaurantDetails(), cVar6, strValueOf4, eVar2.n(), aVar.getCta(), true, null, null, 786432);
                hVar.t = eVar2.l();
                hVar.u = eVar2.f();
                hVar.v = eVar2.k();
                hVar.w = eVar2.c();
                in.swiggy.android.commons.utils.contextservice.c cVar7 = eVar2.f73067j;
                cVar7.getClass();
                hVar.y = cVar7;
                hVar.z = eVar2.s();
                in.swiggy.android.analytics.interfaces.a aVar15 = eVar2.f73063f;
                aVar15.getClass();
                hVar.A = aVar15;
                hVar.C = eVar2.C;
                return hVar;
            case 2:
                in.swiggy.android.widget.griddishfirst.e eVar3 = aVar2.f73093l;
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar16 = eVar3.f73068k;
                WidgetType widgetType3 = WidgetType.WIDGET_TYPE_DISH_FIRST;
                GridDishFirstSection gridDishFirstSection3 = aVar2.f73083a;
                AnalyticsData analyticsDataF3 = aVar16.f(aVar, i2, widgetType3, gridDishFirstSection3.getMenuCategoryIdentifier(), null);
                if (analyticsDataF3.getExtraData() == null) {
                    analyticsDataF3.setExtraData(new LinkedHashMap());
                }
                Map<String, String> extraData3 = analyticsDataF3.getExtraData();
                Map<String, String> map3 = u.K(extraData3) ? extraData3 : null;
                if (map3 != null) {
                    coil3.svg.internal.a.g(aVar.getMenuItem().getRestaurant(), map3);
                }
                ListingMenuItem menuItem2 = aVar.getMenuItem();
                Restaurant restaurant2 = aVar.getMenuItem().getRestaurant();
                io.reactivex.internal.disposables.a aVarU4 = eVar3.u();
                in.swiggy.android.cartkit.interfaces.a aVar17 = eVar3.t;
                in.swiggy.android.listingkit.handlers.a aVar18 = eVar3.D;
                in.swiggy.android.dishkit.interfaces.a aVar19 = eVar3.u;
                in.swiggy.android.listingkit.interfaces.k kVarE4 = eVar3.e();
                AppType appType2 = aVar2.f73090i;
                boolean z2 = aVar2.b;
                androidx.camera.view.c cVar8 = new androidx.camera.view.c(aVar.getMenuItem(), eVar3.c(), eVar3.C, gridDishFirstSection3.getDishCollectionType());
                String strValueOf5 = String.valueOf(aVar2.f73086e);
                Integer position4 = analyticsDataF3.getPosition();
                h hVar2 = new h(menuItem2, restaurant2, analyticsDataF3, aVarU4, aVar17, aVar18, aVar19, kVarE4, String.valueOf(position4 != null ? position4.intValue() : 9999), appType2, z2, !aVar.getHideRestaurantDetails(), cVar8, strValueOf5, eVar3.n(), aVar.getCta(), aVar2.f73084c, null, null, 786432);
                hVar2.t = eVar3.l();
                hVar2.u = eVar3.f();
                hVar2.v = eVar3.k();
                hVar2.w = eVar3.c();
                in.swiggy.android.commons.utils.contextservice.c cVar9 = eVar3.f73067j;
                cVar9.getClass();
                hVar2.y = cVar9;
                hVar2.z = eVar3.s();
                in.swiggy.android.analytics.interfaces.a aVar20 = eVar3.f73063f;
                aVar20.getClass();
                hVar2.A = aVar20;
                hVar2.C = eVar3.C;
                return hVar2;
            case 3:
                in.swiggy.android.widget.griddishfirst.e eVar4 = aVar2.f73093l;
                int i8 = aVar2.f73089h;
                int i9 = aVar2.f73088g;
                int i10 = aVar2.f73086e;
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar21 = eVar4.f73068k;
                WidgetType widgetType4 = WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE;
                GridDishFirstSection gridDishFirstSection4 = aVar2.f73083a;
                AnalyticsData analyticsDataF4 = aVar21.f(aVar, i2, widgetType4, gridDishFirstSection4.getMenuCategoryIdentifier(), null);
                if (!h0.c0(aVar.getMenuItem().getMenuItem(), aVar.getMenuItem().getRestaurant())) {
                    k kVarS3 = eVar4.s();
                    IFeatureFlags iFeatureFlagsN3 = eVar4.n();
                    i iVarK3 = eVar4.k();
                    j jVarL3 = eVar4.l();
                    in.swiggy.android.cartkit.interfaces.a aVar22 = eVar4.t;
                    in.swiggy.android.dishkit.interfaces.a aVar23 = eVar4.u;
                    in.swiggy.android.listingkit.interfaces.k kVarE5 = eVar4.e();
                    ICartServiceProvider iCartServiceProviderC3 = eVar4.c();
                    boolean showMetaInfo3 = gridDishFirstSection4.getShowMetaInfo();
                    io.reactivex.internal.disposables.a aVarU5 = eVar4.u();
                    in.swiggy.android.commons.utils.contextservice.c cVar10 = eVar4.f73067j;
                    SharedPreferences sharedPreferencesT3 = eVar4.t();
                    in.swiggy.android.repositories.interfaces.b bVarW3 = eVar4.w();
                    in.swiggy.android.listingkit.handlers.c cVar11 = eVar4.C;
                    in.swiggy.android.analytics.interfaces.a aVar24 = eVar4.f73063f;
                    String str3 = aVar2.f73087f;
                    String strValueOf6 = String.valueOf(i10);
                    Integer position5 = analyticsDataF4.getPosition();
                    return new in.swiggy.android.widgetitem.dishfirst.k(aVar, kVarS3, iFeatureFlagsN3, iVarK3, jVarL3, aVar22, aVar23, kVarE5, iCartServiceProviderC3, sharedPreferencesT3, bVarW3, cVar10, showMetaInfo3, aVarU5, cVar11, aVar24, str3, String.valueOf(position5 != null ? position5.intValue() : 9999), strValueOf6, analyticsDataF4, i9 != 0 ? Integer.valueOf(i9) : null, i8 != 0 ? Integer.valueOf(i8) : null, eVar4.f73068k, eVar4.f(), aVar2.f73090i, eVar4.v(), eVar4.r(), eVar4.q(), eVar4.b(), aVar2.f73085d);
                }
                Restaurant restaurant3 = aVar.getMenuItem().getRestaurant();
                Map<String, String> extraData4 = analyticsDataF4.getExtraData();
                MenuItem menuItem3 = aVar.getMenuItem().getMenuItem();
                ICartServiceProvider iCartServiceProviderC4 = eVar4.c();
                String str4 = aVar.getMenuItem().getRestaurant().mId;
                str4.getClass();
                Map<? extends String, ? extends String> mapC = h0.C(restaurant3, extraData4, menuItem3, iCartServiceProviderC4.getCartService(new CartServiceProviderContext(str4, null, 2, null)), aVar2.p);
                Map<String, String> extraData5 = analyticsDataF4.getExtraData();
                LinkedHashMap linkedHashMap = extraData5 != null ? new LinkedHashMap(extraData5) : new LinkedHashMap();
                linkedHashMap.putAll(mapC);
                analyticsDataF4.setExtraData(linkedHashMap);
                k kVarS4 = eVar4.s();
                IFeatureFlags iFeatureFlagsN4 = eVar4.n();
                i iVarK4 = eVar4.k();
                j jVarL4 = eVar4.l();
                in.swiggy.android.cartkit.interfaces.a aVar25 = eVar4.t;
                in.swiggy.android.dishkit.interfaces.a aVar26 = eVar4.u;
                in.swiggy.android.listingkit.interfaces.k kVarE6 = eVar4.e();
                ICartServiceProvider iCartServiceProviderC5 = eVar4.c();
                boolean showMetaInfo4 = gridDishFirstSection4.getShowMetaInfo();
                io.reactivex.internal.disposables.a aVarU6 = eVar4.u();
                in.swiggy.android.commons.utils.contextservice.c cVar12 = eVar4.f73067j;
                SharedPreferences sharedPreferencesT4 = eVar4.t();
                in.swiggy.android.repositories.interfaces.b bVarW4 = eVar4.w();
                in.swiggy.android.listingkit.handlers.c cVar13 = eVar4.C;
                in.swiggy.android.analytics.interfaces.a aVar27 = eVar4.f73063f;
                String str5 = aVar2.f73087f;
                String strValueOf7 = String.valueOf(i10);
                Integer position6 = analyticsDataF4.getPosition();
                return new in.swiggy.android.widgetitem.dishfirst.j(aVar, kVarS4, iFeatureFlagsN4, iVarK4, jVarL4, aVar25, aVar26, kVarE6, iCartServiceProviderC5, sharedPreferencesT4, bVarW4, cVar12, showMetaInfo4, aVarU6, cVar13, aVar27, str5, String.valueOf(position6 != null ? position6.intValue() : 9999), strValueOf7, analyticsDataF4, i9 != 0 ? Integer.valueOf(i9) : null, i8 != 0 ? Integer.valueOf(i8) : null, eVar4.f73068k, eVar4.f(), aVar2.f73090i, eVar4.v(), eVar4.r(), eVar4.q(), eVar4.b(), aVar2.f73085d);
            default:
                in.swiggy.android.widget.griddishfirst.e eVar5 = aVar2.f73093l;
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar28 = eVar5.f73068k;
                WidgetType widgetType5 = WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE;
                GridDishFirstSection gridDishFirstSection5 = aVar2.f73083a;
                AnalyticsData analyticsDataF5 = aVar28.f(aVar, i2, widgetType5, gridDishFirstSection5.getMenuCategoryIdentifier(), null);
                k kVarS5 = eVar5.s();
                IFeatureFlags iFeatureFlagsN5 = eVar5.n();
                i iVarK5 = eVar5.k();
                j jVarL5 = eVar5.l();
                in.swiggy.android.cartkit.interfaces.a aVar29 = eVar5.t;
                in.swiggy.android.dishkit.interfaces.a aVar30 = eVar5.u;
                in.swiggy.android.listingkit.interfaces.k kVarE7 = eVar5.e();
                ICartServiceProvider iCartServiceProviderC6 = eVar5.c();
                boolean showMetaInfo5 = gridDishFirstSection5.getShowMetaInfo();
                io.reactivex.internal.disposables.a aVarU7 = eVar5.u();
                in.swiggy.android.commons.utils.contextservice.c cVar14 = eVar5.f73067j;
                SharedPreferences sharedPreferencesT5 = eVar5.t();
                in.swiggy.android.repositories.interfaces.b bVarW5 = eVar5.w();
                in.swiggy.android.listingkit.handlers.c cVar15 = eVar5.C;
                in.swiggy.android.analytics.interfaces.a aVar31 = eVar5.f73063f;
                String str6 = aVar2.f73087f;
                String strValueOf8 = String.valueOf(aVar2.f73086e);
                Integer position7 = analyticsDataF5.getPosition();
                String strValueOf9 = String.valueOf(position7 != null ? position7.intValue() : 9999);
                in.swiggy.android.widgetitem.dishfirst.analytics.a aVar32 = eVar5.f73068k;
                AppType appType3 = aVar2.f73090i;
                in.swiggy.android.differentialapps.b bVarF = eVar5.f();
                c0 c0VarV = eVar5.v();
                in.swiggy.dls.componentkit.menuitem.usecase.b bVarR = eVar5.r();
                in.swiggy.android.apputils.usecase.d dVarQ = eVar5.q();
                in.swiggy.android.commons.utils.a aVarB = eVar5.b();
                boolean z3 = aVar2.f73085d;
                cVar14.getClass();
                aVar31.getClass();
                str6.getClass();
                strValueOf9.getClass();
                strValueOf8.getClass();
                aVar32.getClass();
                appType3.getClass();
                return new l(aVar, kVarS5, iFeatureFlagsN5, iVarK5, jVarL5, aVar29, aVar30, kVarE7, iCartServiceProviderC6, sharedPreferencesT5, bVarW5, cVar14, showMetaInfo5, aVarU7, cVar15, aVar31, str6, strValueOf9, strValueOf8, analyticsDataF5, null, aVar32, null, null, bVarF, null, appType3, null, null, c0VarV, null, null, bVarR, dVarQ, aVarB, z3, null, null, -1161822208, 481);
        }
    }
}
