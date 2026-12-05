package in.swiggy.android.listingkit.interfaces;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface a extends d, s {
    default in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        return cVar;
    }

    default boolean N0() {
        return false;
    }

    default in.swiggy.android.analytics.gtm.c Y1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        return G1(cVar);
    }

    default void f2(AnalyticsData analyticsData, String str, Function1 function1, boolean z) {
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        defpackage.o oVar = new defpackage.o(this, analyticsData, z, function1, 15);
        if (screenName == null || str == null) {
            return;
        }
        oVar.invoke(screenName, str);
    }

    in.swiggy.android.analytics.interfaces.a k();

    AnalyticsData l();

    default void n() {
        AnalyticsData analyticsDataL = l();
        AnalyticsData analyticsDataL2 = l();
        f2(analyticsDataL, analyticsDataL2 != null ? analyticsDataL2.getImpressionObjectName() : null, new AnalyticsHandler$onImpression$1(k()), false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    default void onClick() {
        AnalyticsData analyticsDataL = l();
        AnalyticsData analyticsDataL2 = l();
        f2(analyticsDataL, analyticsDataL2 != null ? analyticsDataL2.getClickObjectName() : null, new AnalyticsHandler$onClick$1(k()), true);
    }
}
