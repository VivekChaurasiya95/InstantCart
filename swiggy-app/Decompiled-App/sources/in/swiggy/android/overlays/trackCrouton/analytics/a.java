package in.swiggy.android.overlays.trackCrouton.analytics;

import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f61454a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        this.f61454a = str;
        this.b = aVar;
    }

    public final void a(AnalyticsData analyticsData) {
        b(analyticsData, analyticsData != null ? analyticsData.getClickObjectName() : null, new TrackCroutonAnalyticsHandlerImpl$sendAnalyticsDataClick$1(this.b));
    }

    public final void b(AnalyticsData analyticsData, String str, Function1 function1) {
        if (analyticsData == null || str == null || StringsKt.T(str)) {
            return;
        }
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        String str2 = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        String str3 = context == null ? "-" : context;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = p0.c();
        }
        c cVarS = this.b.s(screenName, str, str2, iIntValue, str3, extraData);
        cVarS.getClass();
        function1.invoke(cVarS);
    }

    public final void c(AnalyticsData analyticsData) {
        b(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, new TrackCroutonAnalyticsHandlerImpl$sendAnalyticsDataImpression$1(this.b));
    }
}
