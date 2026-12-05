package in.swiggy.android.listingkit.providers;

import in.swiggy.android.analytics.attribution.b;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static b a(Restaurant restaurant, String str, String str2, String str3, Integer num, Map map, String str4, String str5) {
        restaurant.getClass();
        str2.getClass();
        str3.getClass();
        String strA = restaurant.a();
        String str6 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
        String str7 = str6 == null ? "null" : str6;
        String str8 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        String str9 = str8 == null ? "null" : str8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new b(str2, "restaurant", restaurant.mId, str3, new in.swiggy.android.analytics.attribution.a(null, null, num, null, strA, str, null, null, null, str7, str9, str4, str5, _COROUTINE.a.M(linkedHashMap), 459), 32);
    }

    public static /* synthetic */ b b(Restaurant restaurant, String str, String str2, String str3, Integer num, Map map, String str4, String str5, int i2) {
        if ((i2 & 16) != 0) {
            num = null;
        }
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        if ((i2 & 128) != 0) {
            str5 = null;
        }
        return a(restaurant, str, str2, str3, num, map, str4, str5);
    }
}
