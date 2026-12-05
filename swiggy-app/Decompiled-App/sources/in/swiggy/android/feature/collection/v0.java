package in.swiggy.android.feature.collection;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 {
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    public static Boolean a(String str, boolean z) {
        Object failure;
        String queryParameter;
        String string;
        String lowerCase;
        if (z) {
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(str);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            Uri uri = (Uri) failure;
            if (uri == null || (queryParameter = uri.getQueryParameter("collectionComparisonRenderMode")) == null || (string = StringsKt.u0(queryParameter).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
        } else {
            lowerCase = null;
        }
        if (Intrinsics.e(lowerCase, "view")) {
            return Boolean.FALSE;
        }
        if (Intrinsics.e(lowerCase, "compose")) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    public static Intent b(Application application, IFeatureFlags iFeatureFlags, in.swiggy.android.commoninterfaces.a aVar, String str, ArrayList arrayList, boolean z) {
        boolean zC = c(iFeatureFlags);
        application.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        if (!d(str)) {
            Boolean boolA = a(str, z);
            if (!e(str)) {
                return null;
            }
            boolean zBooleanValue = boolA != null ? boolA.booleanValue() : com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_im_collection_compose_migration"), com.facebook.appevents.j.O("true", false));
            InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntityH = h(str);
            Iterable iterable = arrayList == null ? EmptyList.f87280a : arrayList;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(kotlin.collections.p0.o((HashMap) it.next()));
            }
            InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntityA = InstamartDiscoveryLandingEntity.a(instamartDiscoveryLandingEntityH, null, null, null, arrayList2, 524287);
            String str2 = instamartDiscoveryLandingEntityA.f33945h;
            if (!zBooleanValue) {
                String strB = in.swiggy.android.perfmetrics.utils.a.b(str2);
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("", strB);
                return null;
            }
            String strConcat = in.swiggy.android.perfmetrics.utils.a.b(str2).concat("-compose");
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", strConcat));
            Intent intent = new Intent(application, (Class<?>) ComposeHostActivity.class);
            intent.putExtra("compose_host_initial_route", new InstamartDiscoveryLandingRoute(instamartDiscoveryLandingEntityA));
            return intent;
        }
        Boolean boolA2 = a(str, z);
        if (boolA2 != null) {
            zC = boolA2.booleanValue();
        }
        if (!zC) {
            return null;
        }
        Uri uri = Uri.parse(str);
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntityH2 = h(str);
        Iterable iterable2 = arrayList == null ? EmptyList.f87280a : arrayList;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(kotlin.collections.p0.o((HashMap) it2.next()));
        }
        String queryParameter = uri.getQueryParameter("customerPage");
        if (queryParameter == null) {
            queryParameter = "category_listing";
        } else {
            if (StringsKt.T(queryParameter)) {
                queryParameter = null;
            }
            if (queryParameter == null) {
                queryParameter = "category_listing";
            }
        }
        String str3 = queryParameter;
        String queryParameter2 = uri.getQueryParameter("screen-name");
        if (queryParameter2 == null) {
            queryParameter2 = "store-menu-items-browse-instamart";
        } else {
            if (StringsKt.T(queryParameter2)) {
                queryParameter2 = null;
            }
            if (queryParameter2 == null) {
                queryParameter2 = "store-menu-items-browse-instamart";
            }
        }
        String str4 = queryParameter2;
        Map map = instamartDiscoveryLandingEntityH2.r;
        Map map2 = instamartDiscoveryLandingEntityH2.s;
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(map);
        for (Pair pair : kotlin.collections.a0.j(new Pair("categoryName", "category_listing.category_name"), new Pair("filterName", "category_listing.filter_name"), new Pair("taxonomyType", "category_listing.taxonomy_type"), new Pair("filterId", "category_listing.filter_id"))) {
            String str5 = (String) pair.f87263a;
            String str6 = (String) pair.b;
            String str7 = (String) map2.get(str5);
            if (str7 != null) {
                if (StringsKt.T(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    linkedHashMapS.putIfAbsent(str6, str7);
                }
            }
        }
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntityA2 = InstamartDiscoveryLandingEntity.a(instamartDiscoveryLandingEntityH2, str3, str4, linkedHashMapS, arrayList3, 393069);
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        String strConcat2 = in.swiggy.android.perfmetrics.utils.a.b(instamartDiscoveryLandingEntityA2.f33945h).concat("-compose");
        in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", strConcat2));
        Intent intent2 = new Intent(application, (Class<?>) ComposeHostActivity.class);
        intent2.putExtra("compose_host_initial_route", new InstamartDiscoveryLandingRoute(instamartDiscoveryLandingEntityA2));
        return intent2;
    }

    public static boolean c(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_im_category_listing_compose_migration"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static boolean d(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        return uri != null && Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.COLLECTION.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue()) && Intrinsics.e(uri.getQueryParameter("tags"), "split_page") && Intrinsics.e(uri.getQueryParameter("subPage"), "category-listing");
    }

    public static boolean e(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        return uri != null && Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.COLLECTION.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue()) && Intrinsics.e(uri.getQueryParameter("tags"), CollectionType.COLLECTION.getValue()) && Intrinsics.e(uri.getQueryParameter("subPage"), "instamart/collection-listing-subpage");
    }

    public static void f(AppCompatActivity appCompatActivity, String str, GiftingProfilingMetaData giftingProfilingMetaData) {
        Map map;
        Map map2;
        Map map3;
        List list;
        in.swiggy.android.feature.collection.usecase.d.b = giftingProfilingMetaData;
        String str2 = null;
        List list2 = giftingProfilingMetaData != null ? giftingProfilingMetaData.f64913c : null;
        in.swiggy.android.feature.collection.usecase.d.f48247a = !(list2 == null || list2.isEmpty());
        if (giftingProfilingMetaData != null && ((list = giftingProfilingMetaData.f64913c) == null || list.isEmpty())) {
            in.swiggy.android.commons.utils.w.e("GiftingProgressiveProfilingUsecase", "Initialized with null/empty answers");
        }
        Intent intent = new Intent(appCompatActivity, (Class<?>) CollectionActivity.class);
        intent.putExtra("collection_id", str);
        intent.putExtra("gifting_meta_data", giftingProfilingMetaData);
        intent.putExtra("layout_type", "ITEM_COLLECTION");
        intent.putExtra("layout_type", "ITEM_COLLECTION");
        GiftingProfilingMetaData giftingProfilingMetaData2 = in.swiggy.android.feature.collection.usecase.d.b;
        String str3 = (giftingProfilingMetaData2 == null || (map3 = giftingProfilingMetaData2.b) == null) ? null : (String) map3.get("header_title");
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("header_title", str3);
        GiftingProfilingMetaData giftingProfilingMetaData3 = in.swiggy.android.feature.collection.usecase.d.b;
        String str4 = (giftingProfilingMetaData3 == null || (map2 = giftingProfilingMetaData3.b) == null) ? null : (String) map2.get("tags");
        if (str4 == null) {
            str4 = "";
        }
        intent.putExtra("collection_deeplink_tags", str4);
        GiftingProfilingMetaData giftingProfilingMetaData4 = in.swiggy.android.feature.collection.usecase.d.b;
        if (giftingProfilingMetaData4 != null && (map = giftingProfilingMetaData4.b) != null) {
            str2 = (String) map.get("businessLine");
        }
        intent.putExtra("businessLine", str2 != null ? str2 : "");
        intent.putExtra("pageType", "GIFTING");
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, appCompatActivity);
        appCompatActivity.startActivity(intent);
    }

    public static void g(AppCompatActivity appCompatActivity, String str, String str2, String str3) {
        appCompatActivity.getClass();
        str.getClass();
        Intent intent = new Intent(appCompatActivity, (Class<?>) CollectionActivity.class);
        intent.putExtra("collection_id", str);
        intent.putExtra("launchReferrer", str2);
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, appCompatActivity);
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                intent.putExtra("extra_mro_cart_scope", str3);
            }
        }
        appCompatActivity.startActivity(intent);
    }

    public static InstamartDiscoveryLandingEntity h(String str) {
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        Set<String> set = queryParameterNames;
        int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(set, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator<T> it = set.iterator();
        while (true) {
            String str2 = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String queryParameter = uri.getQueryParameter((String) next);
            if (queryParameter != null) {
                str2 = queryParameter;
            }
            linkedHashMap.put(next, str2);
        }
        String str3 = (String) linkedHashMap.get("collection_id");
        if (str3 == null && (str3 = (String) linkedHashMap.get("collectionId")) == null) {
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            str3 = (String) CollectionsKt.W(1, pathSegments);
            if (str3 == null) {
                str3 = "";
            }
        }
        String str4 = (String) linkedHashMap.get("extraQueryParams");
        List<String> listD0 = StringsKt.d0(str4 != null ? str4 : "", new char[]{'&'});
        ArrayList arrayList = new ArrayList();
        for (String str5 : listD0) {
            int iQ = StringsKt.Q(str5, '=', 0, 6);
            Pair pair = iQ <= 0 ? null : new Pair(str5.substring(0, iQ), str5.substring(iQ + 1));
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(kotlin.collections.p0.n(arrayList));
        String str6 = (String) linkedHashMap.get("collection.id");
        if (str6 != null) {
            linkedHashMapS.put("collection.id", str6);
        }
        String str7 = (String) linkedHashMap.get("storeId");
        if (str7 == null) {
            str7 = (String) linkedHashMap.get("pod_id");
        }
        String str8 = str7;
        String str9 = (String) linkedHashMap.get("sec_pod_id");
        String str10 = (String) linkedHashMap.get("customerPage");
        String str11 = (String) linkedHashMap.get("layoutId");
        if (str11 == null) {
            str11 = (String) linkedHashMap.get("layout_id");
        }
        String str12 = str11;
        String str13 = (String) linkedHashMap.get("pageType");
        String str14 = (String) linkedHashMap.get("screen-name");
        if (str14 == null) {
            str14 = "store-menu-items-instamart";
        }
        String str15 = str14;
        String str16 = (String) linkedHashMap.get("header_title");
        if (str16 == null) {
            str16 = (String) linkedHashMap.get("id");
        }
        return new InstamartDiscoveryLandingEntity(str, str3, str8, str9, str10, str12, str13, str15, str16, (String) linkedHashMap.get("tags"), (String) linkedHashMap.get("subPage"), (String) linkedHashMap.get("source_page"), (String) linkedHashMap.get("entryId"), (String) linkedHashMap.get("entryName"), (String) linkedHashMap.get("entryContext"), (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION), (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS), linkedHashMapS, linkedHashMap, EmptyList.f87280a);
    }
}
