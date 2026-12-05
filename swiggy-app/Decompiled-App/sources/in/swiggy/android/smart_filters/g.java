package in.swiggy.android.smart_filters;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64446a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.b f64449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.b f64450f;
    public String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f64447c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f64448d = "explore";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f64451g = "";

    public static ArrayList b(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = bVar.a().d().iterator();
        while (it.hasNext()) {
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : ((in.swiggy.android.tejas.feature.listing.facets.model.e) it.next()).e()) {
                if (dVar.a().getSelected()) {
                    arrayList.add(dVar.a().getTitle());
                }
            }
        }
        return arrayList;
    }

    public final String a(List list, List list2) {
        String requestId;
        String string;
        RequestContextMetadata contextMetadata;
        list.getClass();
        list2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        if (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "";
        }
        linkedHashMap.put("grid", requestId);
        linkedHashMap.put("filter_query", this.f64447c);
        linkedHashMap.put("smart_filter_applied", list);
        linkedHashMap.put("filter_applied", list2);
        linkedHashMap.put("PC_filter", this.f64451g);
        return (linkedHashMap.isEmpty() || (string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap))) == null) ? "" : string;
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f64446a;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v0, types: [in.swiggy.android.smart_filters.g] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b d(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, String str, Pair pair, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, String str2) {
        ?? arrayList;
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            arrayList = 0;
        } else {
            List list = listE;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TabEntity) it.next()).getData().getId());
            }
        }
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        return e(bVar, bVar2, str, pair, arrayList, str2);
    }

    public final in.swiggy.android.tejas.feature.listing.facets.model.b e(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, String str, Pair pair, List list, String str2) throws Throwable {
        String requestId;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar;
        String string;
        RequestContextMetadata contextMetadata;
        list.getClass();
        Throwable th = null;
        if (bVar2 == null) {
            return null;
        }
        String str3 = str;
        this.f64448d = str3;
        this.f64450f = bVar;
        this.f64449e = bVar2;
        this.f64451g = str2;
        ArrayList arrayListB = b(bVar2);
        String str4 = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = this.f64449e;
        if (bVar3 == null || (contextMetadata = bVar3.getContextMetadata()) == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "";
        }
        linkedHashMap.put("grid", requestId);
        linkedHashMap.put("query", str4);
        linkedHashMap.put("smart_filter_applied", arrayListB);
        linkedHashMap.put("PC_filter", this.f64451g);
        String str5 = (linkedHashMap.isEmpty() || (string = JSONObjectInstrumentation.toString(new JSONObject(linkedHashMap))) == null) ? "" : string;
        String strB0 = CollectionsKt.b0(list, "~", null, null, null, 62);
        Iterator it = bVar2.a().d().iterator();
        while (it.hasNext()) {
            int i2 = 0;
            for (Object obj : ((in.swiggy.android.tejas.feature.listing.facets.model.e) it.next()).e()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    Throwable th2 = th;
                    a0.p();
                    throw th2;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                AnalyticsData analyticsData = dVar2.getAnalyticsData();
                if (analyticsData != null) {
                    analyticsData.getExtraData();
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("primary_facet_enabled", pair.b);
                linkedHashMap2.put("sort_by", String.valueOf(pair.f87263a));
                linkedHashMap2.put("tabs", strB0);
                if (Intrinsics.e(analyticsData != null ? analyticsData.getScreenName() : th, "DO-srp")) {
                    dVar = dVar2;
                } else {
                    dVar = dVar2;
                    analyticsData = new AnalyticsData(str3, dVar2.a().getTitle(), str5, "impression-smart-facet", "click-smart-facet", Integer.valueOf(i2), null, linkedHashMap2, 64, null);
                }
                dVar.setAnalyticsData(analyticsData);
                str3 = str;
                i2 = i3;
                th = th;
            }
            str3 = str;
        }
        return bVar2;
    }

    public final void f(String str) {
        AnalyticsData analyticsData;
        str.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        List listB = bVar != null ? b(bVar) : EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f64450f;
        List listB2 = bVar2 != null ? b(bVar2) : EmptyList.f87280a;
        in.swiggy.android.analytics.interfaces.a aVarC = c();
        String str2 = this.f64448d;
        String strA = a(listB, listB2);
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = this.f64449e;
        c().a(aVarC.i(str2, "impression-inline-filter-search-box", str, null, strA, (bVar3 == null || (analyticsData = bVar3.getAnalyticsData()) == null) ? null : analyticsData.getExtraData()));
    }

    public final void g() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        List listB = bVar != null ? b(bVar) : EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f64450f;
        c().d(c().q(this.f64448d, "click-dismiss-inline-filter-search", null, null, a(listB, bVar2 != null ? b(bVar2) : EmptyList.f87280a)));
    }

    public final void h() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        List listB = bVar != null ? b(bVar) : EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f64450f;
        c().a(c().q(this.f64448d, "impression-inline-filter-search-no-result", "No relevant matches found!", null, a(listB, bVar2 != null ? b(bVar2) : EmptyList.f87280a)));
    }

    public final void i(int i2, String str) {
        str.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        List listB = bVar != null ? b(bVar) : EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f64450f;
        c().d(c().f(i2 + 1, this.f64448d, "click-inline-filter-search-suggest-item", str, a(listB, bVar2 != null ? b(bVar2) : EmptyList.f87280a)));
    }

    public final void j(String str, ArrayList arrayList) {
        str.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f64449e;
        List listB = bVar != null ? b(bVar) : EmptyList.f87280a;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f64450f;
        c().a(c().q(this.f64448d, "impression-inline-filter-search-suggest-item", CollectionsKt.b0(arrayList, ",", null, null, null, 62), null, a(listB, bVar2 != null ? b(bVar2) : EmptyList.f87280a)));
    }
}
