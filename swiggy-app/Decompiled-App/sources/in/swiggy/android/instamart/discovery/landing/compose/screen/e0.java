package in.swiggy.android.instamart.discovery.landing.compose.screen;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartDiscoveryLandingEntity f53656a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f53657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f53658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f53659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.usecase.a f53660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f53661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f53662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f53664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f53665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f53666l;

    public e0(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.apputils.usecase.a aVar4, in.swiggy.android.analytics.newrelic.b bVar) {
        instamartDiscoveryLandingEntity.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar.getClass();
        bVar.getClass();
        this.f53656a = instamartDiscoveryLandingEntity;
        this.b = aVar;
        this.f53657c = aVar2;
        this.f53658d = aVar3;
        this.f53659e = kVar;
        this.f53660f = aVar4;
        this.f53661g = bVar;
        this.f53662h = Intrinsics.e(instamartDiscoveryLandingEntity.f33948k, "category-listing");
    }

    public static String a(AnalyticsData analyticsData) {
        String context;
        if (analyticsData != null && (context = analyticsData.getContext()) != null) {
            if (StringsKt.T(context)) {
                context = null;
            }
            if (context != null) {
                try {
                    String strOptString = new JSONObject(context).optString("campaignName", "");
                    strOptString.getClass();
                    return strOptString;
                } catch (Exception unused) {
                }
            }
        }
        return "";
    }

    public final LinkedHashMap b(boolean z) {
        String str = this.f53663i;
        if (str == null) {
            str = "-";
        }
        Pair pair = new Pair("requestId", str);
        String strF = this.f53659e.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, new Pair("storeId", strF), new Pair("bl", "IM"));
        if (z) {
            String str2 = this.f53656a.f33943f;
            linkedHashMapI.put("layoutId", str2 != null ? str2 : "-");
        }
        return linkedHashMapI;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    public final void c(AnalyticsData analyticsData, String str, String str2, ArrayList arrayList, String str3) {
        String screenName;
        Object obj;
        String strSubstring;
        str.getClass();
        if (this.f53662h) {
            Pair pair = new Pair("category_name", a(analyticsData));
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "-";
            }
            Pair pair2 = new Pair("screen_name", screenName);
            Pair pair3 = new Pair("error_type", str2);
            Pair pair4 = new Pair("categoryfilter_name", str);
            String str4 = null;
            String str5 = "";
            if (arrayList != null) {
                boolean zIsEmpty = arrayList.isEmpty();
                obj = arrayList;
                if (zIsEmpty) {
                    obj = null;
                }
                if (obj == null) {
                    obj = "";
                }
            } else {
                obj = "";
            }
            Pair pair5 = new Pair("list_of_filters", obj);
            String str6 = this.f53656a.f33943f;
            if (str6 == null) {
                str6 = "";
            }
            Pair pair6 = new Pair("layout_id", str6);
            String strI0 = str3 != null ? StringsKt.i0('?', str3, "") : null;
            if (strI0 == null) {
                strI0 = "";
            }
            if (strI0.length() != 0) {
                for (String str7 : StringsKt.d0(strI0, new char[]{'&'})) {
                    int iQ = StringsKt.Q(str7, '=', 0, 6);
                    if (iQ < 0) {
                        strSubstring = null;
                    } else {
                        strSubstring = str7.substring(iQ + 1);
                        if (!str7.substring(0, iQ).equals("collection.id")) {
                            strSubstring = null;
                        }
                    }
                    if (strSubstring != null) {
                        str4 = strSubstring;
                        break;
                    }
                }
                if (str4 != null) {
                    str5 = str4;
                }
            }
            this.f53661g.a("instamart_category_page_error", kotlin.collections.p0.g(pair, pair2, pair3, pair4, pair5, pair6, new Pair("collection_id", str5)));
        }
    }

    public final void d(AnalyticsData analyticsData, List list) {
        String screenName;
        String str;
        list.getClass();
        if (this.f53662h) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((ListingCardEntity) it.next()) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.d) {
                    if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    Map<String, String> extraData = analyticsData.getExtraData();
                    if (extraData != null) {
                        map.putAll(extraData);
                    }
                    String impressionObjectName = analyticsData.getImpressionObjectName();
                    if (impressionObjectName == null) {
                        impressionObjectName = "-";
                    }
                    String str2 = impressionObjectName;
                    String context = analyticsData.getContext();
                    if (context != null && !StringsKt.T(context)) {
                        try {
                            JSONObject jSONObject = new JSONObject(context);
                            jSONObject.put("state", "No item found");
                            String string = JSONObjectInstrumentation.toString(jSONObject);
                            string.getClass();
                            str = string;
                        } catch (Exception unused) {
                            str = context;
                        }
                        this.b.a(this.b.i(screenName, str2, "-", "-", str, map));
                        return;
                    }
                    context = "{\"state\":\"No item found\"}";
                    str = context;
                    this.b.a(this.b.i(screenName, str2, "-", "-", str, map));
                    return;
                }
            }
        }
    }

    public final void e(String str, AnalyticsData analyticsData) {
        String strA = a(analyticsData);
        Pair pair = new Pair("category_name", strA);
        Pair pair2 = new Pair("categoryfilter_name", str);
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f53658d;
        HashMap mapE = kotlin.collections.p0.e(pair, pair2, new Pair("sid", fVar.G()), new Pair("tid", fVar.K()), new Pair("swuid", fVar.J()));
        in.swiggy.android.analytics.impl.a aVar = this.f53657c;
        aVar.j("instamart_category_page", mapE);
        aVar.k("IM Category Viewed", kotlin.collections.p0.e(new Pair("Category Name", strA), new Pair("Filter", str), new Pair("swuid", fVar.J())));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public final void f(AnalyticsData analyticsData, String str, String str2, int i2, String str3, boolean z) {
        String screenName;
        String value;
        String context;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "store-menu-reorder-instamart";
        } else {
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = "store-menu-reorder-instamart";
            }
        }
        String str4 = screenName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        String str5 = value;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "";
        }
        String str6 = context;
        Pair pair = new Pair("storeId", str3);
        Pair pair2 = new Pair("l2NodePos", String.valueOf(i2));
        Pair pair3 = new Pair("l2NodeVal", str2);
        Pair pair4 = new Pair("bl", "IM");
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f53656a;
        ArrayList arrayList = new ArrayList(instamartDiscoveryLandingEntity.t.size());
        Iterator it = instamartDiscoveryLandingEntity.t.iterator();
        while (it.hasNext()) {
            arrayList.add(new HashMap((Map) it.next()));
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        in.swiggy.android.analytics.gtm.c cVarS = this.b.s(str4, str, str5, 9999, str6, kotlin.collections.p0.e(pair, pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList))));
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (z) {
            aVar.d(cVarS);
        } else {
            aVar.a(cVarS);
        }
    }

    public final void g(String str, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarS = this.b.s(this.f53656a.f33945h, str, "-", 9999, "-", b(true));
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (z) {
            aVar.d(cVarS);
        } else {
            aVar.a(cVarS);
        }
    }
}
