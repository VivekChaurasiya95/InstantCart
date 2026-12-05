package in.swiggy.android.tejas.im.analytics;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final AnalyticsData analyticsData;

    @NotNull
    private final in.swiggy.android.instamart_base.widgets.a item;

    public d(in.swiggy.android.instamart_base.widgets.a aVar, AnalyticsData analyticsData) {
        this.item = aVar;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final in.swiggy.android.instamart_base.widgets.a b() {
        return this.item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.item, dVar.item) && Intrinsics.e(this.analyticsData, dVar.analyticsData);
    }

    public final int hashCode() {
        int iHashCode = this.item.hashCode() * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        return "ValuePerceptionWidgetWithAnalytics(item=" + this.item + ", analyticsData=" + this.analyticsData + ")";
    }
}
