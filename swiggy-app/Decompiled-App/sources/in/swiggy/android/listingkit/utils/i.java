package in.swiggy.android.listingkit.utils;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f55481a;

    public i(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f55481a = bVar;
    }

    public final void a(String str, String str2, String str3, String str4, int i2, boolean z, BusinessLine businessLine, String str5, String str6, String str7, LinkedHashSet linkedHashSet, boolean z2) {
        String str8;
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        if (i2 == 0) {
            str8 = "items_empty";
        } else if (!z) {
            return;
        } else {
            str8 = "all_items_oos";
        }
        if (linkedHashSet != null) {
            if (!linkedHashSet.add(str2 == null ? "" : str2)) {
                return;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(new l(str5, str2, str6, null).a());
        linkedHashMap.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str8);
        if (str7 == null) {
            str7 = "-";
        }
        linkedHashMap.put("store_id", str7);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_COUNT, Integer.valueOf(i2));
        if (z2) {
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "-";
            }
            linkedHashMap.put("tab_id", str2);
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            linkedHashMap.put(EntityTileTextContainer.TITLE, str3 != null ? str3 : "-");
            if (str4 != null) {
                linkedHashMap.put("query", str4);
            }
        }
        c(str, linkedHashMap);
    }

    public final void b(String str, String str2, String str3, String str4, String str5, String str6, Integer num, BusinessLine businessLine, String str7) {
        if (businessLine != BusinessLine.Instamart) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(new l(str2, str3, str4, null).a());
        linkedHashMap.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str6);
        if (str5 == null) {
            str5 = "-";
        }
        linkedHashMap.put("store_id", str5);
        if (num != null) {
            linkedHashMap.put("http_status_code", Integer.valueOf(num.intValue()));
        }
        if (str7 != null) {
            linkedHashMap.put("query", str7);
        }
        c(str, linkedHashMap);
    }

    public final void c(String str, LinkedHashMap linkedHashMap) {
        try {
            kotlin.k kVar = Result.b;
            this.f55481a.h(str, new HashMap(linkedHashMap));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }
}
