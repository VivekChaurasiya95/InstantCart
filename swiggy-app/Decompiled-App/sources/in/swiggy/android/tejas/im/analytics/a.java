package in.swiggy.android.tejas.im.analytics;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final CTA cta;

    @NotNull
    private final in.swiggy.android.tejas.im.reels.models.c videoItem;

    public a(in.swiggy.android.tejas.im.reels.models.c cVar, AnalyticsData analyticsData, CTA cta) {
        cVar.getClass();
        this.videoItem = cVar;
        this.analyticsData = analyticsData;
        this.cta = cta;
    }

    public static a a(a aVar, in.swiggy.android.tejas.im.reels.models.c cVar) {
        AnalyticsData analyticsData = aVar.analyticsData;
        CTA cta = aVar.cta;
        aVar.getClass();
        return new a(cVar, analyticsData, cta);
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final CTA c() {
        return this.cta;
    }

    public final in.swiggy.android.tejas.im.reels.models.c d() {
        return this.videoItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.videoItem, aVar.videoItem) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.videoItem.hashCode() * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        return "ImReelsVideoItemWithAnalytics(videoItem=" + this.videoItem + ", analyticsData=" + this.analyticsData + ", cta=" + this.cta + ")";
    }
}
