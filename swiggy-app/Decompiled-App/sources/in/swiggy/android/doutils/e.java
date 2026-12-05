package in.swiggy.android.doutils;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47364a;

    public e(in.swiggy.android.analytics.interfaces.a aVar, int i2) {
        switch (i2) {
            case 1:
                aVar.getClass();
                this.f47364a = aVar;
                break;
            default:
                aVar.getClass();
                this.f47364a = aVar;
                break;
        }
    }

    public static void c(e eVar, String str, String str2, String str3, String str4) {
        Map mapC = p0.c();
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f47364a;
        aVar.d(aVar.s(str4, str, str2, 9999, str3, mapC));
    }

    public static void d(e eVar, String str, String str2, String str3, String str4) {
        Map mapC = p0.c();
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f47364a;
        if (str3 == null) {
            str3 = "-";
        }
        aVar.a(aVar.s(str4, str, str2, 9999, str3, mapC));
    }

    public in.swiggy.android.analytics.gtm.c a(AnalyticsData analyticsData) {
        analyticsData.getClass();
        String screenName = analyticsData.getScreenName();
        String clickObjectName = analyticsData.getClickObjectName();
        if (clickObjectName == null) {
            return null;
        }
        return this.f47364a.f(9999, screenName, clickObjectName, analyticsData.getValue(), analyticsData.getContext());
    }

    public in.swiggy.android.analytics.gtm.c b(AnalyticsData analyticsData) {
        analyticsData.getClass();
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        if (impressionObjectName == null) {
            return null;
        }
        return this.f47364a.f(9999, screenName, impressionObjectName, analyticsData.getValue(), analyticsData.getContext());
    }
}
