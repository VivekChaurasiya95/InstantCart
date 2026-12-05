package in.swiggy.android.network;

import com.facebook.appevents.j;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.network.retrofit.utils.g;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static void a(g gVar, in.swiggy.android.analytics.newrelic.b bVar) {
        HttpUrl httpUrl;
        gVar.getClass();
        bVar.getClass();
        if (gVar.m().length() == 0 || (httpUrl = HttpUrl.INSTANCE.parse(gVar.A())) == null) {
            return;
        }
        String strEncodedPath = httpUrl.encodedPath();
        if (Intrinsics.e(strEncodedPath, in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH_V2) || Intrinsics.e(strEncodedPath, in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_JSON_PATH_V2) || Intrinsics.e(strEncodedPath, "/api/v1/json/unified-entity") || Intrinsics.e(strEncodedPath, "/api/v1/unified-entity")) {
            boolean zO = j.O(httpUrl.queryParameter("isFirstCall"), false);
            String strQueryParameter = httpUrl.queryParameter("foodPathwaysRequestedTab");
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            bVar.j("CustomMobileRequest", null, p0.g(new Pair(AnalyticsAttribute.REQUEST_DOMAIN_ATTRIBUTE, httpUrl.getHost()), new Pair(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, httpUrl.encodedPath()), new Pair(AnalyticsAttribute.REQUEST_METHOD_ATTRIBUTE, gVar.t()), new Pair("statusCode", gVar.x()), new Pair(AnalyticsAttribute.RESPONSE_TIME_ATTRIBUTE, Float.valueOf(gVar.z() / 1000.0f)), new Pair("selectedFoodPathwayTab", gVar.m()), new Pair("foodPathwaysRequestedTab", strQueryParameter), new Pair("isFirstCall", Boolean.valueOf(zO))));
        }
    }
}
