package in.swiggy.android.commonapp.navigator;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.widget.a1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.work.ExistingWorkPolicy;
import androidx.work.e0;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.cache.ClearCacheWorker;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imPdp.data.SharedViewData;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.widget.compose.kit.u0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements u0, in.swiggy.android.dls.imageloading.f, in.swiggy.android.payment.behaviour.a, kotlin.properties.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31343a;

    public /* synthetic */ a(boolean z) {
        this.f31343a = 1;
    }

    public static void D(Object obj) {
        u uVar = (u) new t(ClearCacheWorker.class).b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof p) {
            ((p) obj).b("ClearCacheWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("ClearCacheWorker", existingWorkPolicy, uVar);
        }
    }

    public static final long b(File file) {
        return g(1L, file);
    }

    public static void c(CollectionActivity collectionActivity, ViewGroup viewGroup, Intent intent) {
        viewGroup.getClass();
        intent.getClass();
        q1 q1VarBeginTransaction = collectionActivity.getSupportFragmentManager().beginTransaction();
        int id = viewGroup.getId();
        int i2 = CollectionViewPagerFragment.U1;
        Bundle extras = intent.getExtras();
        CollectionViewPagerFragment collectionViewPagerFragment = new CollectionViewPagerFragment();
        collectionViewPagerFragment.setArguments(extras);
        q1VarBeginTransaction.j(id, collectionViewPagerFragment, "CollectionViewPagerFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
    }

    public static void d(CollectionActivity collectionActivity, ViewGroup viewGroup, Intent intent) {
        viewGroup.getClass();
        intent.getClass();
        q1 q1VarBeginTransaction = collectionActivity.getSupportFragmentManager().beginTransaction();
        int id = viewGroup.getId();
        DiscoveryFragment discoveryFragment = new DiscoveryFragment();
        discoveryFragment.setArguments(intent.getExtras());
        q1VarBeginTransaction.j(id, discoveryFragment, "DiscoveryFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
    }

    public static void e(CollectionActivity collectionActivity, ViewGroup viewGroup, Intent intent, ArrayList arrayList) {
        Bundle arguments;
        Bundle arguments2;
        viewGroup.getClass();
        intent.getClass();
        int i2 = DiscoveryWrapperFragment.g2;
        String stringExtra = intent.getStringExtra("deeplink");
        if (stringExtra == null) {
            stringExtra = "";
        }
        DiscoveryWrapperFragment discoveryWrapperFragmentX = d.x(false, stringExtra, false, arrayList);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("shared_file_uris_for_print");
        if (parcelableArrayListExtra != null && (arguments2 = discoveryWrapperFragmentX.getArguments()) != null) {
            arguments2.putParcelableArrayList("shared_file_uris_for_print", new ArrayList<>(parcelableArrayListExtra));
        }
        if (intent.getBooleanExtra("from_share", false) && (arguments = discoveryWrapperFragmentX.getArguments()) != null) {
            arguments.putBoolean("from_share", true);
        }
        q1 q1VarBeginTransaction = collectionActivity.getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(viewGroup.getId(), discoveryWrapperFragmentX, "DisoveryWrapperFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
    }

    public static boolean f(File file) {
        String[] list;
        file.getClass();
        try {
            if (file.isDirectory() && (list = file.list()) != null) {
                Iterator it = new IntRange(0, list.length - 1, 1).iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    if (!f(new File(file, list[((k0) it).nextInt()]))) {
                        return false;
                    }
                }
            }
            return file.delete();
        } catch (Exception e2) {
            w.l("ClearCacheWorker deleteDirectoryContents", e2);
            return false;
        }
    }

    public static long g(long j2, File file) {
        File[] fileArrListFiles;
        long jCeil;
        try {
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
                return 0L;
            }
            int length = fileArrListFiles.length;
            long j3 = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (fileArrListFiles[i2].isDirectory()) {
                    File file2 = fileArrListFiles[i2];
                    file2.getClass();
                    jCeil = g(j2, file2);
                } else {
                    jCeil = ((long) Math.ceil(fileArrListFiles[i2].length() / j2)) * j2;
                }
                j3 += jCeil;
            }
            return j3;
        } catch (Exception e2) {
            w.l("ClearCacheWorker getDirectorySize", e2);
            return 0L;
        }
    }

    public static V2CustomizationHalfFragment h(MenuItem menuItem, MenuItemInCart menuItemInCart, Restaurant restaurant, boolean z, ICartService iCartService, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z2, boolean z3, in.swiggy.android.foodcartcommons.services.d dVar, String str, String str2, String str3, boolean z4, ThemeType themeType) {
        String str4;
        iCartService.getClass();
        str3.getClass();
        themeType.getClass();
        V2CustomizationHalfFragment v2CustomizationHalfFragment = new V2CustomizationHalfFragment();
        v2CustomizationHalfFragment.H1(true, false, true, true);
        Bundle bundle = new Bundle();
        if (menuItem != null) {
            bundle.putString(V2CustomizationHalfFragment.j2, menuItem.toString());
        }
        if (menuItemInCart != null) {
            bundle.putString(V2CustomizationHalfFragment.i2, menuItemInCart.toString());
        }
        if (str != null) {
            bundle.putString(V2CustomizationHalfFragment.n2, str);
        }
        if (str2 != null) {
            bundle.putString(V2CustomizationHalfFragment.o2, str2);
        }
        if (restaurant != null && (str4 = restaurant.mId) != null) {
            bundle.putString(V2CustomizationHalfFragment.o2, str4);
        }
        bundle.putBoolean(V2CustomizationHalfFragment.k2, z);
        if (restaurant != null) {
            bundle.putString(V2CustomizationHalfFragment.l2, s.x(restaurant).toString());
        }
        bundle.putBoolean("shouldNotRepeatViewForWebCart", z2);
        bundle.putBoolean(V2CustomizationHalfFragment.q2, z4);
        bundle.putBoolean(V2CustomizationHalfFragment.m2, z3);
        bundle.putString(V2CustomizationHalfFragment.p2, str3);
        if (themeType == ThemeType.GOURMET_DARK) {
            bundle.putString(V2CustomizationHalfFragment.r2, themeType.name());
        }
        v2CustomizationHalfFragment.Z1 = bundle;
        v2CustomizationHalfFragment.b2 = aVar;
        v2CustomizationHalfFragment.a2 = iCartService;
        v2CustomizationHalfFragment.c2 = dVar;
        return v2CustomizationHalfFragment;
    }

    public static MenuV4CouponCardBottomSheetFragment i(PostableOfferRequest postableOfferRequest) {
        postableOfferRequest.getClass();
        MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragment = new MenuV4CouponCardBottomSheetFragment();
        menuV4CouponCardBottomSheetFragment.H1(true, false, true, true);
        Bundle bundle = new Bundle();
        bundle.putParcelable("offer_details", postableOfferRequest);
        menuV4CouponCardBottomSheetFragment.Z1.C(menuV4CouponCardBottomSheetFragment, MenuV4CouponCardBottomSheetFragment.b2[0], bundle);
        return menuV4CouponCardBottomSheetFragment;
    }

    public static ProgressiveProfilingMenuBottomSheetFragment k(Banner banner, String str, String str2) {
        banner.getClass();
        str.getClass();
        str2.getClass();
        ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragment = new ProgressiveProfilingMenuBottomSheetFragment();
        progressiveProfilingMenuBottomSheetFragment.H1(true, false, true, true);
        kotlin.reflect.k[] kVarArr = ProgressiveProfilingMenuBottomSheetFragment.e2;
        progressiveProfilingMenuBottomSheetFragment.Z1.C(progressiveProfilingMenuBottomSheetFragment, kVarArr[0], banner);
        progressiveProfilingMenuBottomSheetFragment.a2.C(progressiveProfilingMenuBottomSheetFragment, kVarArr[1], "menu");
        progressiveProfilingMenuBottomSheetFragment.c2.C(progressiveProfilingMenuBottomSheetFragment, kVarArr[3], str2);
        progressiveProfilingMenuBottomSheetFragment.b2.C(progressiveProfilingMenuBottomSheetFragment, kVarArr[2], str);
        return progressiveProfilingMenuBottomSheetFragment;
    }

    public static MenuItemDetailsBottomSheetV4Fragment m(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z, HashMap map, RequestContextMetadata requestContextMetadata, Function0 function0, String str, Function0 function1, AddButtonConfiguration addButtonConfiguration, AnalyticsData analyticsData2, boolean z2, j9 j9Var, in.swiggy.android.listingkit.interfaces.k kVar, int i2) {
        int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
        boolean z3 = (i2 & 16) != 0 ? false : z;
        HashMap map2 = (i2 & 32) != 0 ? null : map;
        RequestContextMetadata requestContextMetadata2 = (i2 & 64) != 0 ? null : requestContextMetadata;
        Function0 cVar = (i2 & 512) != 0 ? new in.swiggy.android.discovery.utils.cache.c(7) : function0;
        String str2 = (i2 & 1024) != 0 ? MenuItem.NON_VEG : str;
        Function0 cVar2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? new in.swiggy.android.discovery.utils.cache.c(8) : function1;
        AddButtonConfiguration addButtonConfiguration2 = (i2 & 4096) != 0 ? null : addButtonConfiguration;
        AnalyticsData analyticsData3 = (i2 & 8192) != 0 ? null : analyticsData2;
        boolean z4 = (i2 & 16384) != 0 ? false : z2;
        j9 j9Var2 = (32768 & i2) != 0 ? null : j9Var;
        in.swiggy.android.listingkit.interfaces.k kVar2 = (i2 & 131072) == 0 ? kVar : null;
        restaurant.getClass();
        aVar.getClass();
        cVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putSerializable("menu_details", menuItem);
        bundle.putSerializable("restaurant", restaurant);
        bundle.putSerializable("item_analytics_data", analyticsData);
        bundle.putSerializable("rx_analytics_data", analyticsData3);
        bundle.putSerializable("search_result_data", map2);
        bundle.putSerializable("search_context", requestContextMetadata2);
        bundle.putBoolean("show_restaurant", z3);
        bundle.putBoolean("launched_from_search_page", false);
        bundle.putBoolean("enable_dish_ads", z4);
        bundle.putBoolean("aip_unserviceable", false);
        if (addButtonConfiguration2 != null) {
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            bundle.putString("add_button_configuration", aVar2.d(AddButtonConfiguration.INSTANCE.serializer(), addButtonConfiguration2));
        }
        MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = new MenuItemDetailsBottomSheetV4Fragment();
        menuItemDetailsBottomSheetV4Fragment.H1(true, false, true, true);
        menuItemDetailsBottomSheetV4Fragment.b2 = bundle;
        menuItemDetailsBottomSheetV4Fragment.d2 = aVar;
        menuItemDetailsBottomSheetV4Fragment.e2 = cVar;
        menuItemDetailsBottomSheetV4Fragment.f2 = str2;
        menuItemDetailsBottomSheetV4Fragment.g2 = cVar2;
        menuItemDetailsBottomSheetV4Fragment.y1 = j9Var2;
        menuItemDetailsBottomSheetV4Fragment.c2 = kVar2;
        return menuItemDetailsBottomSheetV4Fragment;
    }

    public static MenuItemDetailsBottomSheetFragmentV2 n(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, AnalyticsData analyticsData2, in.swiggy.android.tejas.feature.relevance.b bVar) {
        int i2 = MenuItemDetailsBottomSheetFragmentV2.b2;
        bVar.getClass();
        Bundle bundleU1 = CustomBottomSheetDialogFragment.u1(true, false, true);
        bundleU1.putSerializable("menu_details", menuItem);
        bundleU1.putSerializable("restaurant", restaurant);
        bundleU1.putSerializable("item_analytics_data", analyticsData);
        bundleU1.putSerializable("restaurant_analytics_data", analyticsData2);
        MenuItemDetailsBottomSheetFragmentV2 menuItemDetailsBottomSheetFragmentV2 = new MenuItemDetailsBottomSheetFragmentV2();
        menuItemDetailsBottomSheetFragmentV2.setArguments(bundleU1);
        menuItemDetailsBottomSheetFragmentV2.a2 = bVar;
        menuItemDetailsBottomSheetFragmentV2.C0 = null;
        return menuItemDetailsBottomSheetFragmentV2;
    }

    public static ItemQuantityHalfCardBottomSheet o(a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        boolean z = (i2 & 32) == 0;
        if ((i2 & 64) != 0) {
            str6 = null;
        }
        aVar.getClass();
        str2.getClass();
        str3.getClass();
        ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = new ItemQuantityHalfCardBottomSheet();
        Bundle bundleG = a1.g("halfcard_type_key", "FLASH_SALE", "flash_sale_redemption_description_text_key", str);
        bundleG.putString("flash_sale_redemption_product_key", str2);
        bundleG.putString("flash_sale_redemption_variant_key", str3);
        if (StringsKt.T(str4)) {
            str4 = "-";
        }
        bundleG.putString("flash_sale_redemption_screen_name_key", str4);
        bundleG.putString("flash_sale_spin_id_key", str5);
        bundleG.putBoolean("flash_sale_handle_callback_key", z);
        bundleG.putString("qt_title_key", str6);
        ItemQuantityHalfCardBottomSheet.L1(itemQuantityHalfCardBottomSheet, bundleG);
        return itemQuantityHalfCardBottomSheet;
    }

    public static IMPdpFragment p(a aVar, IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map, SharedViewData sharedViewData, String str2, String str3, String str4, boolean z, int i2) {
        aVar.getClass();
        IMPdpFragment iMPdpFragment = new IMPdpFragment();
        Bundle bundle = new Bundle();
        if (iMProductWithAnalytics != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_ITEM", iMProductWithAnalytics);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_SELECTED_POSITION", Integer.valueOf(i2));
        if (map != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map);
        }
        if (arrayList != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
        }
        if (str != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", str);
        }
        if (str2 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentProductId", str2);
        }
        if (str3 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "spinId", str3);
        }
        if (str4 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "inStock", str4);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "shared_view", sharedViewData);
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_OPEN_FULL_SCREEN", Boolean.valueOf(z));
        iMPdpFragment.setArguments(bundle);
        return iMPdpFragment;
    }

    public static String q(int i2, String str, String str2, String str3) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        str.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("facetName", str));
        if (str2 != null) {
            linkedHashMapI.put("facetValue", str2);
        }
        if (str3 != null) {
            linkedHashMapI.put("facet_id", str3);
        }
        String strC = kotlin.jvm.internal.m.t().c(linkedHashMapI);
        strC.getClass();
        return strC;
    }

    public static ArrayList r(String str) {
        BusinessLine businessLine = BusinessLine.Instamart;
        Map mapC = p0.c();
        businessLine.getClass();
        HashMap map = new HashMap();
        map.putAll(mapC);
        map.put("screenName", str);
        ArrayList arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
        map.remove("storeId");
        arrayListX.add(map);
        return arrayListX;
    }

    public static int s(in.swiggy.android.imCart.listeners.k kVar, Set set) {
        int iW1 = 0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                iW1 += kVar.W1("", (String) it.next(), ItemType.SPIN_COLLECTION_ITEM);
            }
        }
        return iW1;
    }

    public static FtuePopupDialog t(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        FtuePopupDialog ftuePopupDialog = new FtuePopupDialog();
        kotlin.reflect.k[] kVarArr = FtuePopupDialog.g2;
        ftuePopupDialog.d2.C(ftuePopupDialog, kVarArr[2], list);
        ftuePopupDialog.b2.C(ftuePopupDialog, kVarArr[0], str);
        Integer numValueOf = Integer.valueOf(i2);
        ftuePopupDialog.c2.C(ftuePopupDialog, kVarArr[1], numValueOf);
        return ftuePopupDialog;
    }

    public static CustomDialog u(int i2, String str, String str2, String str3, String str4, String str5, AppType appType, BusinessLine businessLine) {
        appType.getClass();
        businessLine.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("mode", i2);
        bundle.putString("dialogTitleString", str);
        bundle.putInt("dialogMessageRid", -1);
        bundle.putString("dialogMessageString", str2);
        bundle.putString("positiveTextString", str3);
        bundle.putString("negativeTextString", str4);
        bundle.putString("neutralTextString", str5);
        bundle.putSerializable("appType", appType);
        bundle.putSerializable("businessLine", businessLine);
        CustomDialog customDialog = new CustomDialog();
        customDialog.setArguments(bundle);
        return customDialog;
    }

    public static CartLynxFragment v(Bundle bundle, in.swiggy.android.navigation.a aVar) {
        bundle.getClass();
        aVar.getClass();
        CartLynxFragment cartLynxFragment = new CartLynxFragment();
        cartLynxFragment.setArguments(bundle);
        cartLynxFragment.D2 = aVar;
        return cartLynxFragment;
    }

    public static SaveRecipientDetailsBottomDialogFragment x(a aVar, Address address, OperationType operationType, BusinessLine businessLine, int i2) {
        String str = (i2 & 4) != 0 ? "home" : "cart";
        if ((i2 & 8) != 0) {
            businessLine = BusinessLine.Food;
        }
        aVar.getClass();
        address.getClass();
        operationType.getClass();
        businessLine.getClass();
        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = new SaveRecipientDetailsBottomDialogFragment();
        kotlin.reflect.k[] kVarArr = SaveRecipientDetailsBottomDialogFragment.j2;
        saveRecipientDetailsBottomDialogFragment.Z1.O(saveRecipientDetailsBottomDialogFragment, kVarArr[0], address);
        saveRecipientDetailsBottomDialogFragment.a2.O(saveRecipientDetailsBottomDialogFragment, kVarArr[1], operationType);
        saveRecipientDetailsBottomDialogFragment.b2.O(saveRecipientDetailsBottomDialogFragment, kVarArr[2], str);
        saveRecipientDetailsBottomDialogFragment.c2.O(saveRecipientDetailsBottomDialogFragment, kVarArr[3], businessLine);
        return saveRecipientDetailsBottomDialogFragment;
    }

    public void C(Object obj, kotlin.reflect.k kVar, Object obj2) {
        Fragment fragment = (Fragment) obj;
        fragment.getClass();
        kVar.getClass();
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        String name = kVar.getName();
        if (obj2 != null) {
            in.swiggy.android.instamart_widgets.di.a.F(arguments, name, obj2);
        } else {
            arguments.remove(name);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f31343a;
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        Fragment fragment = (Fragment) obj;
        fragment.getClass();
        kVar.getClass();
        String name = kVar.getName();
        Bundle arguments = fragment.getArguments();
        Object obj2 = arguments != null ? arguments.get(name) : null;
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f31343a;
    }

    public /* synthetic */ a(int i2) {
        this.f31343a = i2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void y() {
    }

    private final void z() {
    }
}
