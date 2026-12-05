package in.swiggy.android.widget.instamart.item.kit.analytics;

import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74364a;

    public b(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f74364a = aVar;
    }

    public final c a(String str, AnalyticsData analyticsData) {
        if (analyticsData == null) {
            return null;
        }
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        return this.f74364a.s(screenName, str, value, position != null ? position.intValue() : 9999, analyticsData.getContext(), analyticsData.getExtraData());
    }

    public final void b(String str, AnalyticsData analyticsData) {
        str.getClass();
        this.f74364a.a(a("impression-item-video-end", analyticsData));
    }

    public final void c(String str, AnalyticsData analyticsData) {
        str.getClass();
        this.f74364a.a(a("impression-item-video", analyticsData));
    }
}
