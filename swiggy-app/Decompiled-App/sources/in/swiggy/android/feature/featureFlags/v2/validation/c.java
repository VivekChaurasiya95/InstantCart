package in.swiggy.android.feature.featureFlags.v2.validation;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f48768a;

    public c(in.swiggy.android.analytics.newrelic.b bVar, int i2) {
        switch (i2) {
            case 1:
                bVar.getClass();
                this.f48768a = bVar;
                break;
            case 2:
                bVar.getClass();
                this.f48768a = bVar;
                break;
            default:
                bVar.getClass();
                this.f48768a = bVar;
                break;
        }
    }

    public static LinkedHashMap a(int i2, String str, ArrayList arrayList) {
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("source", str);
        linkedHashMapT.put("total_config_count", Integer.valueOf(i2));
        linkedHashMapT.put("malformed_count", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b) it.next()).a().name());
        }
        linkedHashMapT.put("issue_types", CollectionsKt.b0(CollectionsKt.E0(CollectionsKt.H0(arrayList2)), ",", null, null, null, 62));
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((b) it2.next()).b());
        }
        linkedHashMapT.put("affected_keys", CollectionsKt.b0(CollectionsKt.w0(CollectionsKt.E0(CollectionsKt.H0(arrayList3)), 10), ",", null, null, null, 62));
        for (JsonIssueType jsonIssueType : JsonIssueType.getEntries()) {
            int i3 = 0;
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (((b) it3.next()).a() == jsonIssueType && (i3 = i3 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            if (i3 > 0) {
                String lowerCase = jsonIssueType.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                linkedHashMapT.put(lowerCase.concat("_count"), Integer.valueOf(i3));
            }
        }
        return linkedHashMapT;
    }

    public void b(int i2, String str, ArrayList arrayList) {
        str.getClass();
        try {
            this.f48768a.h("malformed_json_detected", a(i2, str, arrayList));
            w.h("MalformedJsonLogger", "Malformed JSON detected in " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + arrayList.size() + " issues found\nissues: " + CollectionsKt.b0(arrayList, null, null, null, null, 63));
        } catch (Exception e2) {
            w.l("MalformedJsonLogger", e2);
        }
    }

    public void c(String str, String str2, String str3, String str4) {
        try {
            Pair pair = new Pair("flow", "mro_group_order_add_conflict");
            if (str == null) {
                str = "";
            }
            HashMap mapE = p0.e(pair, new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str), new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "active_group_order_id"));
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    mapE.put("group_order_id", str2);
                }
            }
            if (str3 != null) {
                if (StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    mapE.put("group_order_rest_id", str3);
                }
            }
            if (str4 != null) {
                if (StringsKt.T(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    mapE.put("group_order_rest_name", str4);
                }
            }
            w.e("MROGroupOrderNR", "mro_group_order_add_conflict: " + mapE);
            this.f48768a.a("mro_group_order_add_conflict", mapE);
        } catch (Exception e2) {
            w.l("MROGroupOrderNR", e2);
        }
    }
}
