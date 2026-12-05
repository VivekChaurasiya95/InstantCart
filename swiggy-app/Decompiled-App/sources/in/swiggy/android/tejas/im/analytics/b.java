package in.swiggy.android.tejas.im.analytics;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final CTA action;
    private final AnalyticsData analyticsData;

    @NotNull
    private final in.swiggy.android.tejas.im.multicategory.models.d item;

    public b(in.swiggy.android.tejas.im.multicategory.models.d dVar, AnalyticsData analyticsData, CTA cta) {
        dVar.getClass();
        this.item = dVar;
        this.analyticsData = analyticsData;
        this.action = cta;
    }

    public final CTA a() {
        return this.action;
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final in.swiggy.android.tejas.im.multicategory.models.d c() {
        return this.item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.item, bVar.item) && Intrinsics.e(this.analyticsData, bVar.analyticsData) && Intrinsics.e(this.action, bVar.action);
    }

    public final int hashCode() {
        int iHashCode = this.item.hashCode() * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.action;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        return "MultiCategoryProductWithAnalytics(item=" + this.item + ", analyticsData=" + this.analyticsData + ", action=" + this.action + ")";
    }
}
