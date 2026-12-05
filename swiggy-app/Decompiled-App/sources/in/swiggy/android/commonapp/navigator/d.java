package in.swiggy.android.commonapp.navigator;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.timeline.list.model.ItemDetailRowModel;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dish.dishviewmodels.u;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements in.swiggy.android.dls.imageloading.f, in.swiggy.android.apputils.interfaces.d, in.swiggy.android.customisationsheets.sheets.ui.d, kotlin.properties.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31356a;

    public /* synthetic */ d(boolean z) {
        this.f31356a = 15;
    }

    public static ScenesOnboardingDialogFragment A(BusinessLine businessLine, String str) {
        str.getClass();
        businessLine.getClass();
        ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = new ScenesOnboardingDialogFragment();
        kotlin.reflect.k[] kVarArr = ScenesOnboardingDialogFragment.C0;
        scenesOnboardingDialogFragment.Z.O(scenesOnboardingDialogFragment, kVarArr[0], str);
        scenesOnboardingDialogFragment.c0.O(scenesOnboardingDialogFragment, kVarArr[1], businessLine);
        return scenesOnboardingDialogFragment;
    }

    public static DynamicWidgetFragment B(d dVar, CardType cardType, BannerType bannerType, String str, boolean z, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, float f2, float f3, boolean z2, boolean z3, String str2, Integer num, CTA cta, String str3, String str4, String str5, FrequencyCapping frequencyCapping, Long l2, BusinessLine businessLine, boolean z4, LottieStyle lottieStyle, List list, List list2, PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap, boolean z5, boolean z6, boolean z7, utils.b bVar, PopUpSource popUpSource, String str6, String str7, String str8, String str9, String str10, boolean z8, Boolean bool, int i2, int i3) {
        String str11 = (i2 & 4096) != 0 ? "" : str3;
        String str12 = (i2 & 8192) != 0 ? null : str4;
        String str13 = (i2 & 16384) != 0 ? null : str5;
        FrequencyCapping frequencyCapping2 = (32768 & i2) != 0 ? null : frequencyCapping;
        Long l3 = (65536 & i2) != 0 ? null : l2;
        BusinessLine businessLine2 = (131072 & i2) != 0 ? BusinessLine.Food : businessLine;
        boolean z9 = (262144 & i2) != 0 ? false : z4;
        LottieStyle lottieStyle2 = (524288 & i2) != 0 ? null : lottieStyle;
        List list3 = (1048576 & i2) != 0 ? null : list;
        List list4 = (2097152 & i2) != 0 ? null : list2;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap2 = (4194304 & i2) != 0 ? null : popUpPeriodicFrequencyCap;
        boolean z10 = (8388608 & i2) != 0 ? false : z5;
        boolean z11 = (16777216 & i2) != 0 ? false : z6;
        boolean z12 = (i2 & 33554432) != 0 ? true : z7;
        utils.b bVar2 = (i2 & 67108864) != 0 ? null : bVar;
        PopUpSource popUpSource2 = (i2 & 134217728) != 0 ? null : popUpSource;
        String str14 = (i2 & 268435456) != 0 ? null : str6;
        boolean z13 = z9;
        String str15 = (i2 & 536870912) != 0 ? null : str7;
        boolean z14 = z10;
        String str16 = (i2 & 1073741824) != 0 ? null : str8;
        boolean z15 = z11;
        String str17 = (i2 & Integer.MIN_VALUE) != 0 ? null : str9;
        String str18 = (i3 & 1) != 0 ? null : str10;
        boolean z16 = (i3 & 2) != 0 ? false : z8;
        Boolean bool2 = (i3 & 4) != 0 ? null : bool;
        dVar.getClass();
        cardType.getClass();
        bannerType.getClass();
        str.getClass();
        popUpWidgetCrossButtonPosition.getClass();
        str2.getClass();
        str11.getClass();
        businessLine2.getClass();
        String str19 = str17;
        DynamicWidgetFragment dynamicWidgetFragment = new DynamicWidgetFragment();
        kotlin.reflect.k[] kVarArr = DynamicWidgetFragment.M2;
        String str20 = str14;
        dynamicWidgetFragment.P.O(dynamicWidgetFragment, kVarArr[0], cardType);
        dynamicWidgetFragment.R.O(dynamicWidgetFragment, kVarArr[2], bannerType);
        dynamicWidgetFragment.S.O(dynamicWidgetFragment, kVarArr[3], str);
        dynamicWidgetFragment.U.O(dynamicWidgetFragment, kVarArr[5], Boolean.valueOf(z));
        dynamicWidgetFragment.W.O(dynamicWidgetFragment, kVarArr[7], popUpWidgetCrossButtonPosition);
        dynamicWidgetFragment.X.O(dynamicWidgetFragment, kVarArr[8], Float.valueOf(f2));
        dynamicWidgetFragment.Y.O(dynamicWidgetFragment, kVarArr[9], Float.valueOf(f3));
        dynamicWidgetFragment.Z.O(dynamicWidgetFragment, kVarArr[10], str11);
        dynamicWidgetFragment.C0.C(dynamicWidgetFragment, kVarArr[14], num);
        dynamicWidgetFragment.c0.O(dynamicWidgetFragment, kVarArr[11], Boolean.valueOf(z2));
        dynamicWidgetFragment.p0.O(dynamicWidgetFragment, kVarArr[12], Boolean.valueOf(z3));
        dynamicWidgetFragment.A0.O(dynamicWidgetFragment, kVarArr[13], str2);
        dynamicWidgetFragment.c1.C(dynamicWidgetFragment, kVarArr[15], cta);
        dynamicWidgetFragment.g1.C(dynamicWidgetFragment, kVarArr[17], str12);
        dynamicWidgetFragment.p1.C(dynamicWidgetFragment, kVarArr[18], str13);
        dynamicWidgetFragment.e1.C(dynamicWidgetFragment, kVarArr[16], frequencyCapping2);
        dynamicWidgetFragment.x1.C(dynamicWidgetFragment, kVarArr[19], l3);
        dynamicWidgetFragment.T.O(dynamicWidgetFragment, kVarArr[4], businessLine2);
        dynamicWidgetFragment.Q.O(dynamicWidgetFragment, kVarArr[1], Boolean.valueOf(z13));
        dynamicWidgetFragment.y1.C(dynamicWidgetFragment, kVarArr[20], lottieStyle2);
        dynamicWidgetFragment.A1.C(dynamicWidgetFragment, kVarArr[21], list3);
        dynamicWidgetFragment.T1.C(dynamicWidgetFragment, kVarArr[23], popUpPeriodicFrequencyCap2);
        dynamicWidgetFragment.C1.C(dynamicWidgetFragment, kVarArr[22], list4);
        dynamicWidgetFragment.V.O(dynamicWidgetFragment, kVarArr[6], Boolean.valueOf(z14));
        dynamicWidgetFragment.U1.C(dynamicWidgetFragment, kVarArr[24], Boolean.valueOf(z15));
        dynamicWidgetFragment.X1.C(dynamicWidgetFragment, kVarArr[25], Boolean.valueOf(z12));
        dynamicWidgetFragment.Y1 = bVar2;
        dynamicWidgetFragment.Z1 = popUpSource2;
        dynamicWidgetFragment.a2 = str20;
        dynamicWidgetFragment.c2.C(dynamicWidgetFragment, kVarArr[27], str15);
        dynamicWidgetFragment.b2.C(dynamicWidgetFragment, kVarArr[26], str16);
        dynamicWidgetFragment.d2.C(dynamicWidgetFragment, kVarArr[28], str19);
        dynamicWidgetFragment.e2.C(dynamicWidgetFragment, kVarArr[29], str18);
        dynamicWidgetFragment.j2.C(dynamicWidgetFragment, kVarArr[31], Boolean.valueOf(z16));
        dynamicWidgetFragment.f2.C(dynamicWidgetFragment, kVarArr[30], bool2);
        return dynamicWidgetFragment;
    }

    public static void P(boolean z) {
        in.swiggy.android.feature.chatbubble.v2.manager.b.p = z;
    }

    public static ArrayList n(TimelineState timelineState) {
        MetaInfo metaInfoH;
        ItemInfo itemInfoL;
        List<DashItem> listE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (timelineState != null && (metaInfoH = timelineState.getMeta()) != null && (itemInfoL = metaInfoH.getItemInfo()) != null && (listE = itemInfoL.getItemList()) != null) {
            for (DashItem dashItem : listE) {
                if (Intrinsics.e(dashItem.getItemState(), "DOT") && com.facebook.appevents.j.C(dashItem.getIsRejected())) {
                    String strG = dashItem.getName();
                    arrayList3.add(new ItemDetailRowModel(strG != null ? strG : "", dashItem.getPrice(), "INITIAL_STATE", dashItem.getItemViewDetails()));
                } else if (Intrinsics.e(dashItem.getIsRejected(), Boolean.TRUE)) {
                    String strG2 = dashItem.getName();
                    arrayList2.add(new ItemDetailRowModel(strG2 != null ? strG2 : "", dashItem.getPrice(), "REJECTED", dashItem.getItemViewDetails()));
                } else {
                    String strG3 = dashItem.getName();
                    arrayList.add(new ItemDetailRowModel(strG3 != null ? strG3 : "", dashItem.getPrice(), "CONFIRMED", dashItem.getItemViewDetails()));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList4.add((ItemDetailRowModel) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList4.add((ItemDetailRowModel) it2.next());
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add((ItemDetailRowModel) it3.next());
        }
        return arrayList4;
    }

    public static String o(String str, float f2, float f3, in.swiggy.android.commons.utils.contextservice.c cVar) {
        str.getClass();
        cVar.getClass();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        return in.swiggy.android.commons.utils.imageutil.g.m(com.google.android.play.core.appupdate.b.Q(f2, context), com.google.android.play.core.appupdate.b.Q(f3, context), 480, null, str, false, true, false, false);
    }

    public static ComboCustomisationBottomSheet p(MenuComboItem menuComboItem, Restaurant restaurant, in.swiggy.android.foodcartcommons.services.e eVar, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z) {
        menuComboItem.getClass();
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("COMBO_ITEMS", menuComboItem.toString());
        bundle.putSerializable("RESTAURANT_DATA", restaurant);
        bundle.putBoolean("IS_INCREASING", z);
        ComboCustomisationBottomSheet comboCustomisationBottomSheet = new ComboCustomisationBottomSheet();
        comboCustomisationBottomSheet.H1(true, false, true, true);
        comboCustomisationBottomSheet.Z1.C(comboCustomisationBottomSheet, ComboCustomisationBottomSheet.e2[0], bundle);
        comboCustomisationBottomSheet.a2 = eVar;
        comboCustomisationBottomSheet.b2 = aVar;
        return comboCustomisationBottomSheet;
    }

    public static V2ProgressiveCustomizationFragment q(MenuItemInCart menuItemInCart, MenuItem menuItem, Restaurant restaurant, boolean z, boolean z2, boolean z3, ICartService iCartService, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z4, boolean z5, in.swiggy.android.foodcartcommons.services.d dVar, String str, String str2, String str3) {
        String str4;
        iCartService.getClass();
        str3.getClass();
        V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = new V2ProgressiveCustomizationFragment();
        v2ProgressiveCustomizationFragment.H1(z2, false, z3, true);
        Bundle bundle = new Bundle();
        if (restaurant != null) {
            bundle.putString(V2ProgressiveCustomizationFragment.j2, s.x(restaurant).toString());
        }
        bundle.putBoolean(V2ProgressiveCustomizationFragment.k2, z5);
        bundle.putBoolean("shouldNotRepeatViewForWebCart", z4);
        if (str != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, V2ProgressiveCustomizationFragment.l2, str);
        }
        if (str2 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, V2ProgressiveCustomizationFragment.m2, str2);
        }
        if (restaurant != null && (str4 = restaurant.mId) != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, V2ProgressiveCustomizationFragment.m2, str4);
        }
        bundle.putBoolean(V2ProgressiveCustomizationFragment.i2, z);
        bundle.putString(V2ProgressiveCustomizationFragment.n2, str3);
        if (menuItem != null) {
            bundle.putString(V2ProgressiveCustomizationFragment.g2, menuItem.toString());
        }
        if (menuItemInCart != null) {
            bundle.putString(V2ProgressiveCustomizationFragment.h2, menuItemInCart.toString());
        }
        v2ProgressiveCustomizationFragment.Z1 = bundle;
        v2ProgressiveCustomizationFragment.a2 = iCartService;
        v2ProgressiveCustomizationFragment.b2 = aVar;
        v2ProgressiveCustomizationFragment.c2 = dVar;
        return v2ProgressiveCustomizationFragment;
    }

    public static LocationChangeFragment s(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.interfaces.a aVar, AppType appType, Map map, String str, boolean z, boolean z2, int i2) {
        if ((i2 & 8) != 0) {
            map = null;
        }
        if ((i2 & 16) != 0) {
            str = null;
        }
        boolean z3 = (i2 & 128) == 0;
        bVar.getClass();
        aVar.getClass();
        appType.getClass();
        LocationChangeFragment locationChangeFragment = new LocationChangeFragment();
        locationChangeFragment.N = bVar;
        locationChangeFragment.O = aVar;
        locationChangeFragment.P = map;
        locationChangeFragment.Q = str;
        locationChangeFragment.R = appType;
        locationChangeFragment.S = z;
        locationChangeFragment.T = z2;
        locationChangeFragment.setCancelable(false);
        if (z3) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("dismiss_on_recreation", true);
            locationChangeFragment.setArguments(bundle);
        }
        return locationChangeFragment;
    }

    public static Intent t(Context context, BusinessLine businessLine, String str, String str2) {
        context.getClass();
        businessLine.getClass();
        Intent intent = new Intent(context, (Class<?>) FiltersActivityV3.class);
        intent.addFlags(603979776);
        intent.putExtra("businessLine", businessLine);
        intent.putExtra("screenName", str);
        intent.putExtra(CollectionLinkProcessor.THEME, str2);
        return intent;
    }

    public static /* synthetic */ Intent u(Context context, BusinessLine businessLine, String str, String str2, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        return t(context, businessLine, str, str2);
    }

    public static void v() {
        String str = V2ProgressiveCustomizationFragment.g2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    public static ShoppingListFragment w(String str) {
        ?? arrayList;
        List listSplit$default;
        ShoppingListFragment shoppingListFragment = new ShoppingListFragment();
        Uri uri = str != null ? Uri.parse(str) : null;
        String queryParameter = uri != null ? uri.getQueryParameter(FirebaseAnalytics.Param.ITEMS) : null;
        shoppingListFragment.p0.O(shoppingListFragment, ShoppingListFragment.c1[1], Boolean.valueOf(com.facebook.appevents.j.O(uri != null ? uri.getQueryParameter("isCameraFlow") : null, false)));
        if (queryParameter == null || (listSplit$default = StringsKt__StringsKt.split$default(queryParameter, new String[]{","}, false, 0, 6, null)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
        }
        String[] strArr = (String[]) ((Collection) arrayList).toArray(new String[0]);
        shoppingListFragment.c0.O(shoppingListFragment, ShoppingListFragment.c1[0], a0.e(Arrays.copyOf(strArr, strArr.length)));
        return shoppingListFragment;
    }

    public static DiscoveryWrapperFragment x(boolean z, String str, boolean z2, ArrayList arrayList) {
        DiscoveryWrapperFragment discoveryWrapperFragment = new DiscoveryWrapperFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("launch_call_completed", z);
        bundle.putBoolean("activity_controlled_bottom_bar", z2);
        bundle.putString("launchReferrer", str);
        bundle.putString("deeplink", str);
        if (arrayList != null) {
            bundle.putSerializable("parentData", arrayList);
        }
        discoveryWrapperFragment.setArguments(bundle);
        return discoveryWrapperFragment;
    }

    public static DirectionsToReachBottomDialogFragment y(Address address, OperationType operationType, String str) {
        address.getClass();
        operationType.getClass();
        DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = new DirectionsToReachBottomDialogFragment();
        directionsToReachBottomDialogFragment.H1(false, false, false, true);
        kotlin.reflect.k[] kVarArr = DirectionsToReachBottomDialogFragment.k2;
        directionsToReachBottomDialogFragment.a2.O(directionsToReachBottomDialogFragment, kVarArr[0], address);
        directionsToReachBottomDialogFragment.b2.O(directionsToReachBottomDialogFragment, kVarArr[1], operationType);
        directionsToReachBottomDialogFragment.c2.O(directionsToReachBottomDialogFragment, kVarArr[2], str);
        return directionsToReachBottomDialogFragment;
    }

    public static DynamicWidgetFragment z(in.swiggy.android.fragments.p004dynamicwidget.i iVar) {
        d dVar = DynamicWidgetFragment.L2;
        CardType cardType = iVar.f51410a;
        BannerType bannerType = iVar.b;
        String str = iVar.f51411c;
        boolean z = iVar.f51412d;
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = iVar.f51413e;
        float f2 = iVar.f51414f;
        float f3 = iVar.f51415g;
        boolean z2 = iVar.f51419k;
        boolean z3 = iVar.f51420l;
        String str2 = iVar.o;
        Integer num = iVar.f51418j;
        CTA cta = iVar.f51417i;
        String str3 = iVar.f51416h;
        String str4 = iVar.f51421m;
        String str5 = iVar.n;
        FrequencyCapping frequencyCapping = iVar.p;
        Long l2 = iVar.q;
        BusinessLine businessLine = iVar.r;
        boolean z4 = iVar.s;
        LottieStyle lottieStyle = iVar.t;
        List list = iVar.u;
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = iVar.w;
        return B(dVar, cardType, bannerType, str, z, popUpWidgetCrossButtonPosition, f2, f3, z2, z3, str2, num, cta, str3, str4, str5, frequencyCapping, l2, businessLine, z4, lottieStyle, list, iVar.v, popUpPeriodicFrequencyCap, false, iVar.x, iVar.y, iVar.z, iVar.A, iVar.B, iVar.C, iVar.D, iVar.E, iVar.F, false, iVar.G, 8388608, 2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f31356a;
    }

    public void Q(Activity activity, CardType cardType, BannerType bannerType, String str, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, float f2, boolean z) {
        FragmentManager supportFragmentManager;
        activity.getClass();
        cardType.getClass();
        bannerType.getClass();
        popUpWidgetCrossButtonPosition.getClass();
        DynamicWidgetFragment dynamicWidgetFragmentB = B(DynamicWidgetFragment.L2, cardType, bannerType, str, true, popUpWidgetCrossButtonPosition, 0.9f, f2, false, false, "menu", null, null, "", null, null, null, null, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, z, null, -8192, 5);
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(dynamicWidgetFragmentB, supportFragmentManager, "DynamicWidgetFragment", false);
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean a(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.feature.search.collections.f;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public void b(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2) {
        aVar.getClass();
        int i2 = ((aVar2 instanceof in.swiggy.android.feature.search.facets.f) && (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.g)) ? 14 : 0;
        int i3 = aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.g ? 14 : 0;
        if (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.f) {
            ((in.swiggy.android.widget_item_dinersone_restaurant_kit.f) aVar).c2(i2, i3);
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean c(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return ((aVar instanceof in.swiggy.android.mxn.grid.nativemxn.o) || (aVar instanceof in.swiggy.android.pagination.viewmodels.a)) ? false : true;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean d(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.c;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean f(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return false;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public void g(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        in.swiggy.android.mvvm.aarch.a aVar = (in.swiggy.android.mvvm.aarch.a) obj;
        aVar.getClass();
        kVar.getClass();
        String name = kVar.getName();
        Bundle bundle = aVar.f57508a;
        Object obj2 = bundle != null ? bundle.get(name) : null;
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            return obj2;
        }
        defpackage.e.f(w.D("Property ", kVar.getName(), " could not be read"));
        return null;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean h(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return aVar instanceof u;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean i(int i2, List list) {
        list.getClass();
        return in.swiggy.android.apputils.interfaces.d.l(q.a(in.swiggy.android.widget.rxcards.kit.contracts.c.class), i2, list);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f31356a;
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public in.swiggy.android.pagination.viewmodels.a k(int i2, int i3) {
        return new in.swiggy.android.pagination.viewmodels.a(i2, i3);
    }

    @Override // in.swiggy.android.apputils.interfaces.d
    public boolean m(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        if ((aVar instanceof in.swiggy.android.pagination.viewmodels.a) || (aVar instanceof in.swiggy.android.searchcommons.q)) {
            return false;
        }
        boolean z = aVar instanceof in.swiggy.android.feature.search.facets.f;
        if (z) {
            in.swiggy.android.feature.search.facets.f fVar = z ? (in.swiggy.android.feature.search.facets.f) aVar : null;
            if (fVar == null || !fVar.u1()) {
                return false;
            }
        }
        return true;
    }

    public /* synthetic */ d(int i2) {
        this.f31356a = i2;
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

    private final void L() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // in.swiggy.android.customisationsheets.sheets.ui.d
    public void e(boolean z) {
    }
}
