package in.swiggy.android.tejas.im.analytics;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final AnalyticsData analyticsData;

    @NotNull
    private final in.swiggy.android.tejas.im.topPicks.data.d widget;

    public c(in.swiggy.android.tejas.im.topPicks.data.d dVar, AnalyticsData analyticsData) {
        this.widget = dVar;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final in.swiggy.android.tejas.im.topPicks.data.d b() {
        return this.widget;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.widget, cVar.widget) && Intrinsics.e(this.analyticsData, cVar.analyticsData);
    }

    public final int hashCode() {
        int iHashCode = this.widget.hashCode() * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        return "TopPicksWidgetWithAnalytics(widget=" + this.widget + ", analyticsData=" + this.analyticsData + ")";
    }
}
