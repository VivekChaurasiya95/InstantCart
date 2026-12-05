package in.swiggy.android.commonapp.navigator;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commonapp.databinding.u0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.appUpdate.data.AppUpdateCtaType;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoFragment;
import in.swiggy.android.feature.menuprogressbar.MenuProgressBarState;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.imPdp.data.SharedViewData;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayBundle;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements in.swiggy.android.dls.imageloading.f, androidx.viewpager2.widget.k, kotlin.properties.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31357a;

    public /* synthetic */ e(int i2) {
        this.f31357a = i2;
    }

    public static LocationGPSHalfcardFragment A(e eVar, LocationGPSFragmentDataHolder locationGPSFragmentDataHolder, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        BusinessLine businessLine = BusinessLine.Food;
        eVar.getClass();
        locationGPSFragmentDataHolder.getClass();
        businessLine.getClass();
        LocationGPSHalfcardFragment locationGPSHalfcardFragment = new LocationGPSHalfcardFragment();
        kotlin.reflect.k[] kVarArr = LocationGPSHalfcardFragment.d2;
        locationGPSHalfcardFragment.Z1.O(locationGPSHalfcardFragment, kVarArr[0], locationGPSFragmentDataHolder);
        locationGPSHalfcardFragment.b2.C(locationGPSHalfcardFragment, kVarArr[2], str);
        locationGPSHalfcardFragment.a2.O(locationGPSHalfcardFragment, kVarArr[1], businessLine);
        return locationGPSHalfcardFragment;
    }

    public static void L() {
        in.swiggy.android.feature.menuprogressbar.a.b();
    }

    public static void N(boolean z) {
        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79017f = z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:9:0x0012  */
    public static boolean P(NudgeOfferDetails nudgeOfferDetails, Restaurant restaurant, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, boolean z) {
        long jLongValue;
        String name;
        boolean z2;
        Relevance relevance;
        MenuProgressBarState menuProgressBarState = in.swiggy.android.feature.menuprogressbar.a.f49569a;
        if (nudgeOfferDetails != null) {
            try {
                Long lF = nudgeOfferDetails.getTimeStamp();
                if (lF != null) {
                    jLongValue = lF.longValue();
                } else {
                    jLongValue = 0;
                }
            } catch (Exception e2) {
                if (in.swiggy.android.feature.menuprogressbar.a.class.isAnonymousClass()) {
                    name = in.swiggy.android.feature.menuprogressbar.a.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.feature.menuprogressbar.a.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.e(name, e2.toString());
                return false;
            }
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) / 1000;
        if (jCurrentTimeMillis > 1800) {
            sharedPreferences.edit().remove("MenuProgressBarCacheData").apply();
        }
        if (z) {
            z2 = true;
        } else {
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
            Boolean boolX = fVar.X();
            Boolean bool = Boolean.TRUE;
            if (boolX.equals(bool) && Intrinsics.e(fVar.P(), bool)) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        return ((restaurant == null || (relevance = restaurant.relevance) == null) ? null : relevance.getType()) == RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR && z2 && jCurrentTimeMillis <= 1800;
    }

    public static void Q(DiscoveryFragment discoveryFragment) {
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        androidx.compose.runtime.internal.b bVar3;
        if (s.H(discoveryFragment.B1()) && (!in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.f57157d)) {
            Iterator it = coil3.svg.internal.a.q(discoveryFragment).iterator();
            while (it.hasNext()) {
                coil3.svg.internal.a.D(discoveryFragment, (ViewGroup) it.next());
            }
        }
        if (s.O(discoveryFragment.B1())) {
            z zVar = (z) ((z0) discoveryFragment.t1()).A.b;
            a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
            coil3.svg.internal.a.R(a1Var != null ? a1Var.D : null, discoveryFragment);
            z zVar2 = (a1Var == null || (bVar3 = a1Var.z) == null) ? null : (z) bVar3.b;
            q0 q0Var = zVar2 instanceof q0 ? (q0) zVar2 : null;
            coil3.svg.internal.a.R(q0Var != null ? q0Var.K : null, discoveryFragment);
            z zVar3 = (a1Var == null || (bVar2 = a1Var.G) == null) ? null : (z) bVar2.b;
            s0 s0Var = zVar3 instanceof s0 ? (s0) zVar3 : null;
            coil3.svg.internal.a.R(s0Var != null ? s0Var.G : null, discoveryFragment);
            z zVar4 = (a1Var == null || (bVar = a1Var.H) == null) ? null : (z) bVar.b;
            u0 u0Var = zVar4 instanceof u0 ? (u0) zVar4 : null;
            coil3.svg.internal.a.R(u0Var != null ? u0Var.G : null, discoveryFragment);
        }
    }

    public static Intent a(Application application, String str, String str2) {
        application.getClass();
        Intent intent = new Intent(application, (Class<?>) SeoDeeplinkCoordinatorActivity.class);
        intent.putExtra("seo_type", "food_home");
        intent.putExtra("seo_city", str);
        intent.putExtra("original_deeplink", str2);
        return intent;
    }

    public static Intent b(Context context, String str, String str2, String str3, String str4, Intent intent, int i2) {
        int i3 = SeoDeeplinkCoordinatorActivity.t;
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        context.getClass();
        str.getClass();
        Intent intent2 = new Intent(context, (Class<?>) SeoDeeplinkCoordinatorActivity.class);
        intent2.putExtra("seo_type", "menu");
        intent2.putExtra("seo_city", str);
        intent2.putExtra("seo_menu_restaurant_id", str2);
        intent2.putExtra("seo_menu_slug", str3);
        intent2.putExtra("original_deeplink", str4);
        intent2.putExtra("seo_menu_destination", intent);
        return intent2;
    }

    public static Intent d(Application application, String str, String str2, String str3) {
        application.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(application, (Class<?>) SeoDeeplinkCoordinatorActivity.class);
        intent.putExtra("seo_type", "search");
        intent.putExtra("seo_city", str);
        intent.putExtra("seo_search_query", str2);
        intent.putExtra("original_deeplink", str3);
        return intent;
    }

    public static NudgeOfferDetails e(SharedPreferences sharedPreferences) {
        return in.swiggy.android.feature.menuprogressbar.a.a(sharedPreferences);
    }

    public static SingleStepCustomizationFragment f(MenuItemInCart menuItemInCart, MenuItem menuItem, Restaurant restaurant, boolean z, boolean z2, boolean z3, ICartService iCartService, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z4, boolean z5, in.swiggy.android.foodcartcommons.services.d dVar, String str, String str2, String str3, boolean z6, ThemeType themeType) {
        String str4;
        iCartService.getClass();
        str3.getClass();
        themeType.getClass();
        SingleStepCustomizationFragment singleStepCustomizationFragment = new SingleStepCustomizationFragment();
        singleStepCustomizationFragment.H1(z2, false, z3, true);
        Bundle bundle = new Bundle();
        if (menuItem != null) {
            bundle.putString(SingleStepCustomizationFragment.i2, menuItem.toString());
        }
        if (menuItemInCart != null) {
            bundle.putString(SingleStepCustomizationFragment.j2, menuItemInCart.toString());
        }
        if (restaurant != null) {
            bundle.putString(SingleStepCustomizationFragment.l2, s.x(restaurant).toString());
        }
        bundle.putBoolean(SingleStepCustomizationFragment.m2, z5);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, SingleStepCustomizationFragment.q2, Boolean.valueOf(z6));
        bundle.putBoolean("shouldNotRepeatViewForWebCart", z4);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, SingleStepCustomizationFragment.n2, str == null ? "" : str);
        if (str2 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, SingleStepCustomizationFragment.o2, str2);
        }
        if (restaurant != null && (str4 = restaurant.mId) != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, SingleStepCustomizationFragment.o2, str4);
        }
        bundle.putBoolean(SingleStepCustomizationFragment.k2, z);
        bundle.putString(SingleStepCustomizationFragment.p2, str3);
        if (themeType == ThemeType.GOURMET_DARK) {
            bundle.putString(SingleStepCustomizationFragment.r2, themeType.name());
        }
        singleStepCustomizationFragment.Z1 = bundle;
        singleStepCustomizationFragment.a2 = iCartService;
        singleStepCustomizationFragment.b2 = aVar;
        singleStepCustomizationFragment.c2 = dVar;
        return singleStepCustomizationFragment;
    }

    public static MenuComboPdpFragment g(MenuComboItem menuComboItem, AnalyticsData analyticsData, j9 j9Var) {
        menuComboItem.getClass();
        Bundle bundle = new Bundle();
        bundle.putSerializable("combo_item_data", menuComboItem);
        bundle.putSerializable("item_analytics_data", analyticsData);
        MenuComboPdpFragment menuComboPdpFragment = new MenuComboPdpFragment();
        menuComboPdpFragment.H1(true, false, true, true);
        menuComboPdpFragment.Z1.C(menuComboPdpFragment, MenuComboPdpFragment.b2[0], bundle);
        menuComboPdpFragment.y1 = j9Var;
        return menuComboPdpFragment;
    }

    public static FilterBottomSheetDiscoveryFragment h(BusinessLine businessLine, ThemeType themeType, AnalyticsData analyticsData, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, String str, String str2, HashMap map, kotlin.jvm.functions.c cVar) {
        eVar.getClass();
        map.getClass();
        cVar.getClass();
        themeType.getClass();
        FilterBottomSheetDiscoveryFragment filterBottomSheetDiscoveryFragment = new FilterBottomSheetDiscoveryFragment(cVar, themeType);
        filterBottomSheetDiscoveryFragment.c0 = eVar;
        filterBottomSheetDiscoveryFragment.p0 = map;
        filterBottomSheetDiscoveryFragment.A0 = str;
        filterBottomSheetDiscoveryFragment.C0 = analyticsData;
        filterBottomSheetDiscoveryFragment.c1 = businessLine;
        filterBottomSheetDiscoveryFragment.e1 = str2;
        filterBottomSheetDiscoveryFragment.setArguments(CustomBottomSheetDialogFragment.u1(true, true, true));
        return filterBottomSheetDiscoveryFragment;
    }

    public static SplitPageOverlayFragment i(SplitPageOverlayBundle splitPageOverlayBundle) {
        SplitPageOverlayFragment splitPageOverlayFragment = new SplitPageOverlayFragment();
        splitPageOverlayFragment.c0.C(splitPageOverlayFragment, SplitPageOverlayFragment.X1[0], splitPageOverlayBundle);
        return splitPageOverlayFragment;
    }

    public static MenuBadgeInfoBottomSheetFragment k(String str, String str2, ArrayList arrayList) {
        arrayList.getClass();
        MenuBadgeInfoBottomSheetFragment menuBadgeInfoBottomSheetFragment = new MenuBadgeInfoBottomSheetFragment();
        menuBadgeInfoBottomSheetFragment.H1(true, false, true, true);
        kotlin.reflect.k[] kVarArr = MenuBadgeInfoBottomSheetFragment.e2;
        menuBadgeInfoBottomSheetFragment.Z1.C(menuBadgeInfoBottomSheetFragment, kVarArr[0], arrayList);
        menuBadgeInfoBottomSheetFragment.a2.C(menuBadgeInfoBottomSheetFragment, kVarArr[1], str);
        menuBadgeInfoBottomSheetFragment.b2.C(menuBadgeInfoBottomSheetFragment, kVarArr[2], str2);
        return menuBadgeInfoBottomSheetFragment;
    }

    public static MenuOutletSelectorFragment l(OutletSelectorBundle outletSelectorBundle) {
        MenuOutletSelectorFragment menuOutletSelectorFragment = new MenuOutletSelectorFragment();
        menuOutletSelectorFragment.H1(true, false, true, true);
        menuOutletSelectorFragment.a2.C(menuOutletSelectorFragment, MenuOutletSelectorFragment.e2[0], outletSelectorBundle);
        return menuOutletSelectorFragment;
    }

    public static /* synthetic */ MenuComboPdpFragment n(e eVar, MenuComboItem menuComboItem, AnalyticsData analyticsData, int i2) {
        if ((i2 & 2) != 0) {
            analyticsData = null;
        }
        eVar.getClass();
        return g(menuComboItem, analyticsData, null);
    }

    public static AppUpdateFragment o(boolean z) {
        AppUpdateCtaType appUpdateCtaType = AppUpdateCtaType.LAUNCH_PLAY_STORE;
        appUpdateCtaType.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_optional_app_update", z);
        bundle.putString("app_update_cta_type", appUpdateCtaType.name());
        bundle.putString("app_update_screen_name", "");
        AppUpdateFragment appUpdateFragment = new AppUpdateFragment();
        appUpdateFragment.setArguments(bundle);
        return appUpdateFragment;
    }

    public static /* synthetic */ FilterBottomSheetDiscoveryFragment p(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, AnalyticsData analyticsData, BusinessLine businessLine, String str2, kotlin.jvm.functions.c cVar, int i2) {
        if ((i2 & 128) != 0) {
            businessLine = null;
        }
        if ((i2 & 256) != 0) {
            str2 = null;
        }
        return h(businessLine, ThemeType.DEFAULT, analyticsData, eVar, str, str2, map, cVar);
    }

    public static String q() {
        return SplitPageOverlayFragment.Y1;
    }

    public static void r() {
        String str = SingleStepCustomizationFragment.i2;
    }

    public static void s(Fragment fragment) {
        fragment.getClass();
        DiscoveryFragment discoveryFragment = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
        if (discoveryFragment == null) {
            return;
        }
        q qVarB1 = discoveryFragment.B1();
        boolean zC = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42251m.c();
        for (ViewGroup viewGroup : coil3.svg.internal.a.q(discoveryFragment)) {
            if (s.O(qVarB1)) {
                z zVarD = androidx.databinding.h.d(discoveryFragment.getLayoutInflater(), in.swiggy.android.web.f.view_instamart_loader, viewGroup, true, null);
                zVarD.getClass();
                in.swiggy.android.web.databinding.c cVar = (in.swiggy.android.web.databinding.c) zVarD;
                Object obj = discoveryFragment.I1().get();
                obj.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
                dagger.a aVar2 = discoveryFragment.g1;
                if (aVar2 == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                Object obj2 = aVar2.get();
                obj2.getClass();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) obj2;
                dagger.a aVar3 = discoveryFragment.x1;
                if (aVar3 == null) {
                    Intrinsics.l("instamartLottieLoaderHelper");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                cVar.Z(new in.swiggy.android.web.loader.a(sharedPreferences, aVar, dVar, (in.swiggy.android.web.utility.a) obj3, zC ? ((in.swiggy.android.mvvm.services.k) discoveryFragment.H1().get()).n(in.swiggy.android.commonsui.ui.g.dimen_200dp) : 0));
                cVar.J(discoveryFragment);
                cVar.j();
            } else if (s.H(qVarB1)) {
                if (coil3.svg.internal.a.Q(discoveryFragment)) {
                    coil3.svg.internal.a.E(discoveryFragment, viewGroup);
                } else {
                    coil3.svg.internal.a.D(discoveryFragment, viewGroup);
                }
            } else if (s.J(qVarB1)) {
                discoveryFragment.getLayoutInflater().inflate(t.events_home_page_shimmer, viewGroup, true);
            } else {
                LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.android.commonapp.i.home_shimmer_discovery, viewGroup, true);
            }
        }
    }

    public static void t(boolean z) {
        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79018g = z;
    }

    public static boolean u() {
        return in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.DEFAULT;
    }

    public static FullScreenVideoFragment v(String str, String str2, String str3, String str4, float f2, long j2, boolean z, boolean z2, boolean z3) {
        Bundle bundleG = androidx.appcompat.widget.a1.g("videoId", str, "thumbnailId", str2);
        bundleG.putString("cardId", str3);
        bundleG.putString("orderId", str4);
        bundleG.putFloat("video_volume", f2);
        bundleG.putLong("video_start_time", j2);
        bundleG.putBoolean("showFullScreenIcon", z2);
        bundleG.putBoolean("isLandScape", z);
        bundleG.putBoolean("isFromDoGallery", z3);
        FullScreenVideoFragment fullScreenVideoFragment = new FullScreenVideoFragment();
        fullScreenVideoFragment.setArguments(bundleG);
        return fullScreenVideoFragment;
    }

    public static void w(Activity activity, IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map, List list, boolean z, SharedViewData sharedViewData, int i2) {
        androidx.core.graphics.c cVarG;
        activity.getClass();
        str.getClass();
        list.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", "browse_pdp");
        if (sharedViewData == null) {
            sharedViewData = new SharedViewData(0, 0, 0, 0);
        }
        in.swiggy.android.mndutils.model.j jVar = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list);
        if (jVar != null) {
            try {
                View view = jVar.b;
                WeakHashMap weakHashMap = x0.f10008a;
                k2 k2VarA = p0.a(view);
                int i3 = (k2VarA == null || (cVarG = k2VarA.f9964a.g(519)) == null) ? 0 : cVarG.b;
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                sharedViewData = new SharedViewData(iArr[0], iArr[1] + i3, view.getWidth(), view.getHeight());
            } catch (Exception unused) {
            }
        }
        Intent intent = new Intent(activity, (Class<?>) IMPdpActivity.class);
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_ITEM", iMProductWithAnalytics);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_SELECTED_POSITION", Integer.valueOf(i2));
        if (map != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map);
        }
        if (arrayList != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", str);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "orignal_deeplink", "");
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "shared_view", sharedViewData);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_OPEN_FULL_SCREEN", Boolean.valueOf(z));
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static IndividualItemsBottomSheet y(Restaurant restaurant, MenuItem menuItem, String str, boolean z, MenuItemInCart menuItemInCart, boolean z2, String str2, ThemeType themeType) {
        restaurant.getClass();
        menuItem.getClass();
        str.getClass();
        str2.getClass();
        themeType.getClass();
        IndividualItemsBottomSheet individualItemsBottomSheet = new IndividualItemsBottomSheet();
        Bundle bundle = new Bundle();
        bundle.putBoolean(CustomBottomSheetDialogFragment.T, true);
        bundle.putBoolean(CustomBottomSheetDialogFragment.U, false);
        bundle.putBoolean(CustomBottomSheetDialogFragment.V, true);
        if (themeType == ThemeType.GOURMET_DARK) {
            bundle.putString("IndividualItemsBottomSheet.resThemeId", themeType.name());
        }
        individualItemsBottomSheet.setArguments(bundle);
        kotlin.reflect.k[] kVarArr = IndividualItemsBottomSheet.g2;
        individualItemsBottomSheet.C1.O(individualItemsBottomSheet, kVarArr[2], restaurant);
        individualItemsBottomSheet.y1.O(individualItemsBottomSheet, kVarArr[0], str);
        individualItemsBottomSheet.A1.O(individualItemsBottomSheet, kVarArr[1], menuItem);
        individualItemsBottomSheet.U1.O(individualItemsBottomSheet, kVarArr[4], Boolean.valueOf(z2));
        if (menuItemInCart != null) {
            individualItemsBottomSheet.V1 = menuItemInCart;
        }
        individualItemsBottomSheet.W1 = str2;
        individualItemsBottomSheet.T1.O(individualItemsBottomSheet, kVarArr[3], Boolean.valueOf(z));
        return individualItemsBottomSheet;
    }

    public static /* synthetic */ IndividualItemsBottomSheet z(e eVar, Restaurant restaurant, MenuItem menuItem, String str, boolean z, MenuItemInCart menuItemInCart, ThemeType themeType, int i2) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            menuItemInCart = null;
        }
        boolean z2 = (i2 & 32) == 0;
        if ((i2 & 128) != 0) {
            themeType = ThemeType.LIGHT;
        }
        eVar.getClass();
        return y(restaurant, menuItem, str, z, menuItemInCart, z2, MenuItem.NON_VEG, themeType);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f31357a;
    }

    public void O(Object obj, kotlin.reflect.k kVar, Object obj2) {
        Fragment fragment = (Fragment) obj;
        fragment.getClass();
        kVar.getClass();
        obj2.getClass();
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        in.swiggy.android.instamart_widgets.di.a.F(arguments, kVar.getName(), obj2);
    }

    @Override // androidx.viewpager2.widget.k
    public void c(View view, float f2) {
        if (f2 < -1.0f) {
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            return;
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            view.setAlpha(1.0f - Math.abs(f2));
            view.setTranslationX(view.getWidth() * (-f2));
            view.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            if (f2 > 1.0f) {
                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            }
            view.setAlpha(1.0f - Math.abs(f2));
            view.setTranslationX(view.getWidth() * (-f2));
            view.setTranslationZ(-1.0f);
        }
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        switch (this.f31357a) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Fragment fragment = (Fragment) obj;
                fragment.getClass();
                kVar.getClass();
                String name = kVar.getName();
                Bundle arguments = fragment.getArguments();
                Object obj2 = arguments != null ? arguments.get(name) : null;
                if (obj2 == null) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    return obj2;
                }
                defpackage.e.f(defpackage.w.D("Property ", kVar.getName(), " could not be read"));
                return null;
            default:
                in.swiggy.android.mvvm.aarch.a aVar = (in.swiggy.android.mvvm.aarch.a) obj;
                aVar.getClass();
                kVar.getClass();
                String name2 = kVar.getName();
                Bundle bundle = aVar.f57508a;
                Object obj3 = bundle != null ? bundle.get(name2) : null;
                if (obj3 == null) {
                    return null;
                }
                return obj3;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f31357a;
    }

    private final void B() {
    }

    private final void C() {
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void G() {
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void J() {
    }

    private final void K() {
    }
}
