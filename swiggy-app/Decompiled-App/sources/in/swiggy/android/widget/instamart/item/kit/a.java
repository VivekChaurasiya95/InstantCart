package in.swiggy.android.widget.instamart.item.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static ArrayList a(BusinessLine businessLine, ArrayList arrayList, Map map, String str) {
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart || map == null) {
            return null;
        }
        HashMap mapR = a1.r(map);
        if (str != null) {
            mapR.put("screenName", str);
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
        mapR.remove("storeId");
        arrayList2.add(mapR);
        return arrayList2;
    }

    public static int b(int i2, int i3) {
        try {
            if (i3 > 0) {
                return ((int) Math.floor(((double) i2) / ((double) i3))) + 1;
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Exception unused) {
            return -999;
        }
    }

    public static void c(HashMap map) {
        if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
            map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        }
        if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) {
            map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
        }
        if (map.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION)) {
            map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
        }
    }

    public static void d(HashMap map, Map map2, BusinessLine businessLine, int i2, int i3, int i4, int i5, Function0 function0) {
        ArrayList arrayList;
        businessLine.getClass();
        if (map2 != null) {
            map.putAll(map2);
        }
        String strValueOf = String.valueOf(b(i2, i4));
        String strValueOf2 = String.valueOf(i3);
        int i6 = ((Integer.parseInt(strValueOf2) - 1) * i5) + Integer.parseInt(strValueOf);
        if (businessLine == BusinessLine.Instamart) {
            c(map);
            map.putAll(p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i6)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, strValueOf), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, strValueOf2)));
            if (function0 == null || (arrayList = (ArrayList) function0.invoke()) == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((HashMap) it.next()).remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
            }
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList));
        }
    }
}
