package in.swiggy.android.discovery;

import android.net.Uri;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.discovery_kit.CollectionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f41848a = DiscoveryType.COLLECTION.getValue();
    public static final String b = CollectionType.QUICKS.getValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f41849c = CollectionType.QUICKS_OFFERZONE.getValue();

    public static String a(String str, String str2, String str3, String str4) {
        String str5 = f41848a;
        if (str.equals(str5) && Intrinsics.e(str2, b)) {
            return in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY;
        }
        if (str.equals(str5) && Intrinsics.e(str2, f41849c)) {
            return "offer_zone_page";
        }
        LayoutType layoutType = LayoutType.EVENTS;
        if (str3.equals(layoutType.getValue()) && str.equals(DiscoveryType.LANDING.getValue())) {
            return "Do-Event-Home";
        }
        if (str3.equals(layoutType.getValue()) && str.equals(DiscoveryType.COLLECTION.getValue())) {
            return "DO-Event-CollectionDetails";
        }
        DiscoveryType discoveryType = DiscoveryType.LANDING;
        if (str.equals(discoveryType.getValue()) && str3.equals(LayoutType.FOOD.getValue())) {
            return "food-page";
        }
        if (str.equals(discoveryType.getValue()) && str3.equals(LayoutType.DINEOUT.getValue())) {
            return "DO-Home";
        }
        DiscoveryType discoveryType2 = DiscoveryType.COLLECTION;
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.DINEOUT.getValue()) && str4.equals("VOUCHER_HOME")) {
            return "DO-SS-home";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.DINEOUT.getValue()) && str4.equals("VOUCHER_COLLECTION")) {
            return "DO-Voucher-Collection";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.DINEOUT.getValue()) && str4.equals("DINECASH_STORE_HOME")) {
            return "DO-Cashback";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.DINEOUT.getValue())) {
            return "DO-CollectionDetails";
        }
        if (str.equals(discoveryType.getValue()) && str3.equals(LayoutType.GIFTING.getValue())) {
            return "gifting-hp";
        }
        if (str.equals(discoveryType.getValue()) && str3.equals(LayoutType.INSTAMART.getValue())) {
            return "store-menu-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.COLLECTION.getValue()) && str4.equals("instamart/collection-listing-subpage")) {
            return "store-menu-items-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.COLLECTION.getValue()) && str4.equals("instamart/wishlist-collection-subpage")) {
            return "store-menu-wishlist-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue()) && str4.equals("category-listing")) {
            return "store-menu-items-browse-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue()) && str4.equals("campaign-collection")) {
            return "store-menu-items-campaign-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.CATEGORY.getValue())) {
            return "store-menu-category-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.COLLECTION.getValue()) && str4.equals("instamart/item-pass-store-page")) {
            return "store-menu-subscription-order-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.COLLECTION.getValue()) && str4.equals("instamart/item-pass-selection-page")) {
            return "store-menu-subscription-select-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.COLLECTION.getValue())) {
            return "store-menu-campaign-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue()) && str4.equals("instamart/ep/ymal")) {
            return "store-menu-yaml-collection-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue()) && str4.equals("instamart/ep/recently-browsed")) {
            return "store-menu-recently-browsed-instamart";
        }
        if (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue()) && str4.equals("instamart/campaign-collection/mxn-subpage")) {
            return "store-menu-campaign-instamart";
        }
        return (str.equals(discoveryType2.getValue()) && str3.equals(LayoutType.INSTAMART.getValue()) && Intrinsics.e(str2, CollectionType.SPLITPAGE.getValue())) ? "store-menu-reorder-instamart" : "unknown";
    }

    public static String b(String str) {
        str.getClass();
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("screen_type");
            String str2 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("tags");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("layout_type");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            String queryParameter4 = uri.getQueryParameter("subPage");
            if (queryParameter4 != null) {
                str2 = queryParameter4;
            }
            return a(queryParameter, queryParameter2, queryParameter3, str2);
        } catch (Exception unused) {
            return "unknown";
        }
    }
}
