package in.swiggy.android.tejas.commons.feature.listing.analytics.helpers;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final String ACTION_TYPE = "action_type";

    @NotNull
    public static final String AD_COUNT = "ad_count";

    @NotNull
    public static final String BADGE_TYPE = "badgeType";

    @NotNull
    public static final String CLUSTER_WIDGET_ID = "cluster_widget_id";

    @NotNull
    public static final String COLLECTION_ID = "collection_id";

    @NotNull
    public static final String COLLECTION_NAME = "collection_name";

    @NotNull
    public static final String CUISINE_COLLECTION = "cuisine_collection";

    @NotNull
    public static final String CURRENT_PAGE_TAB = "current_page_tab";

    @NotNull
    public static final String DEFAULT_NULL = "null";

    @NotNull
    public static final String DISCOUNT_TAGS = "discount_tags";

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    public static final String IS_APP_INSTALLED = "isAppInstalled";

    @NotNull
    public static final String ITEM_COUNT = "item_count";

    @NotNull
    public static final String ITEM_TOTAL = "itemTotal";

    @NotNull
    public static final String L0_SOURCE = "l0_source";

    @NotNull
    public static final String LM = "lm";

    @NotNull
    public static final String OFFERS = "offers";

    @NotNull
    public static final String ORDER_ID = "order_id";

    @NotNull
    public static final String PARAM_HORIZONTAL_POS = "hpos";

    @NotNull
    public static final String PARAM_ITEM_POS = "ipos";

    @NotNull
    public static final String PARAM_PARENT_DATA_KEY = "pd";

    @NotNull
    public static final String PARENT_WIDGET_ID = "parent_widget_id";

    @NotNull
    public static final String PARENT_WIDGET_TYPE = "parent_widget_type";

    @NotNull
    public static final String POCKET_HERO_CATEGORY_KEY = "category";

    @NotNull
    public static final String POSITION = "vpos";

    @NotNull
    public static final String REQUEST_ID = "request_id";

    @NotNull
    public static final String RESTAURANT_COUNT = "rx_count";

    @NotNull
    public static final String RESTAURANT_SLA = "restaurantSLA";

    @NotNull
    public static final String RX_OFFER_DETAIL = "offer_detail";

    @NotNull
    public static final String RX_OFFER_FOOTER_TEXT = "offer_footer_text";

    @NotNull
    public static final String SLA_TYPE = "slaType";

    @NotNull
    public static final String SLA_VALUES = "slaValues";

    @NotNull
    public static final String STORE_ID = "store_id";

    @NotNull
    public static final String SUB_SECTION = "sub_section";

    @NotNull
    public static final String WIDGET_ATTRIBUTES = "widget_attributes";

    @NotNull
    public static final String WIDGET_ID = "widget_id";

    @NotNull
    public static final String WIDGET_TILE_TYPE = "widget_tile_type";

    @NotNull
    public static final String WIDGET_TYPE = "widget_type";

    @NotNull
    public static final String WIDGET_TYPE_CLUSTERED = "clustered";

    @NotNull
    public static final String WIDGET_TYPE_MASTHEAD = "masthead";

    private a() {
    }

    public static String a(LinkedHashMap linkedHashMap) {
        String strC = m.r().c(linkedHashMap);
        strC.getClass();
        return strC;
    }

    public static HashMap b(ListingCardEntity listingCardEntity, String str) {
        String requestId;
        Map<String, String> metaData;
        str.getClass();
        listingCardEntity.getClass();
        RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        HashMap mapC = c(requestId, str);
        RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            for (Map.Entry<String, String> entry : metaData.entrySet()) {
                if (entry.getValue().length() == 0) {
                }
            }
        }
        return mapC;
    }

    public static HashMap c(String str, String str2) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        return p0.e(pair, new Pair(WIDGET_ID, str2));
    }

    public static HashMap d(String str, String str2, String str3, String str4) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        Pair pair2 = new Pair(WIDGET_ID, str2);
        if (str3 == null || StringsKt.T(str3)) {
            str3 = "null";
        }
        Pair pair3 = new Pair("collection_id", str3);
        if (str4 == null || StringsKt.T(str4)) {
            str4 = "null";
        }
        return p0.e(pair, pair2, pair3, new Pair(POSITION, str4));
    }

    public static LinkedHashMap e(String str, String str2, Map map) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair(WIDGET_ID, str2));
        if (map != null) {
            linkedHashMapI.putAll(map);
        }
        return linkedHashMapI;
    }

    public static /* synthetic */ HashMap f(a aVar, String str, String str2, int i2) {
        if ((i2 & 1) != 0) {
            str = "null";
        }
        if ((i2 & 2) != 0) {
            str2 = "null";
        }
        aVar.getClass();
        return c(str, str2);
    }

    public static /* synthetic */ HashMap g(a aVar, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            str = "null";
        }
        aVar.getClass();
        return d(str, str2, str3, "null");
    }

    public static /* synthetic */ LinkedHashMap h(a aVar, String str, Map map) {
        aVar.getClass();
        return e(str, "null", map);
    }

    public static HashMap i(String str, String str2, String str3) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        Pair pair2 = new Pair(WIDGET_ID, str2);
        if (str3 == null || StringsKt.T(str3)) {
            str3 = "null";
        }
        return p0.e(pair, pair2, new Pair(CURRENT_PAGE_TAB, str3));
    }

    public static HashMap j(String str, String str2, String str3, Restaurant restaurant) {
        restaurant.getClass();
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        Pair pair2 = new Pair(WIDGET_ID, str2);
        if (StringsKt.T(str3)) {
            str3 = "null";
        }
        HashMap mapE = p0.e(pair, pair2, new Pair("category", str3));
        coil3.svg.internal.a.g(restaurant, mapE);
        return mapE;
    }

    public static HashMap k(String str, String str2, String str3, String str4) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        Pair pair2 = new Pair(WIDGET_ID, (str2 == null || StringsKt.T(str2)) ? "null" : str2);
        if (str2 == null || StringsKt.T(str2)) {
            str3 = "null";
        }
        Pair pair3 = new Pair(CUISINE_COLLECTION, str3);
        if (StringsKt.T(str4)) {
            str4 = "null";
        }
        return p0.e(pair, pair2, pair3, new Pair("category", str4));
    }

    public static HashMap l(String str, String str2, String str3, String str4, Restaurant restaurant) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        Pair pair2 = new Pair(WIDGET_ID, str2);
        if (StringsKt.T(str3)) {
            str3 = "null";
        }
        HashMap mapE = p0.e(pair, pair2, new Pair("category", str3));
        coil3.svg.internal.a.g(restaurant, mapE);
        if (str4 != null && !StringsKt.T(str4)) {
            mapE.put(SUB_SECTION, str4);
        }
        return mapE;
    }

    public static HashMap m(String str, String str2, String str3) {
        if (str == null || StringsKt.T(str)) {
            str = "null";
        }
        Pair pair = new Pair(REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        HashMap mapE = p0.e(pair, new Pair(WIDGET_ID, str2));
        if (StringsKt.T(str3)) {
            return mapE;
        }
        mapE.put(SUB_SECTION, str3);
        return mapE;
    }

    public static String n(ArrayList arrayList) {
        if (arrayList != null) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((HashMap) it.next()).remove(PARAM_PARENT_DATA_KEY);
                }
            } catch (Exception unused) {
                return "";
            }
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList != null ? arrayList : "");
        strC.getClass();
        return strC;
    }
}
