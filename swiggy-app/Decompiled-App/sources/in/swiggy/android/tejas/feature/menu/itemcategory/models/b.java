package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsData;
    private final CTA cta;

    @NotNull
    private final MediaTypeInternal mediaTypeInternal;

    @NotNull
    private String thumbnailUrl;

    @NotNull
    private String url;

    public b(String str, String str2, MediaTypeInternal mediaTypeInternal, AnalyticsData analyticsData, CTA cta) {
        str.getClass();
        str2.getClass();
        mediaTypeInternal.getClass();
        this.url = str;
        this.thumbnailUrl = str2;
        this.mediaTypeInternal = mediaTypeInternal;
        this.analyticsData = analyticsData;
        this.cta = cta;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.url, bVar.url) && Intrinsics.e(this.thumbnailUrl, bVar.thumbnailUrl) && this.mediaTypeInternal == bVar.mediaTypeInternal && Intrinsics.e(this.analyticsData, bVar.analyticsData) && Intrinsics.e(this.cta, bVar.cta);
    }

    public final int hashCode() {
        int iHashCode = (this.mediaTypeInternal.hashCode() + w.b(this.url.hashCode() * 31, 31, this.thumbnailUrl)) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.url;
        String str2 = this.thumbnailUrl;
        MediaTypeInternal mediaTypeInternal = this.mediaTypeInternal;
        AnalyticsData analyticsData = this.analyticsData;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("MediaCardItem(url=", str, ", thumbnailUrl=", str2, ", mediaTypeInternal=");
        sbW.append(mediaTypeInternal);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
