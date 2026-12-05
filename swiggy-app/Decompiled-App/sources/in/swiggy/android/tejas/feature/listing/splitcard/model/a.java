package in.swiggy.android.tejas.feature.listing.splitcard.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomeConfig {
    private final AnalyticsData analyticsData;
    private final CTA cta;

    @NotNull
    private final String imageId;
    private final ShareCTA shareCTA;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public a(String str, String str2, CTA cta, ShareCTA shareCTA, AnalyticsData analyticsData, String str3) {
        super((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        this.title = str;
        this.subTitle = str2;
        this.cta = cta;
        this.shareCTA = shareCTA;
        this.analyticsData = analyticsData;
        this.imageId = str3;
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final String c() {
        return this.imageId;
    }

    public final ShareCTA d() {
        return this.shareCTA;
    }

    public final String e() {
        return this.subTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subTitle, aVar.subTitle) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.shareCTA, aVar.shareCTA) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.imageId, aVar.imageId);
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iB = w.b(this.title.hashCode() * 31, 31, this.subTitle);
        CTA cta = this.cta;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        ShareCTA shareCTA = this.shareCTA;
        int iHashCode2 = (iHashCode + (shareCTA == null ? 0 : shareCTA.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.imageId.hashCode() + ((iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        CTA cta = this.cta;
        ShareCTA shareCTA = this.shareCTA;
        AnalyticsData analyticsData = this.analyticsData;
        String str3 = this.imageId;
        StringBuilder sbW = w.w("PageHeaderConfig(title=", str, ", subTitle=", str2, ", cta=");
        sbW.append(cta);
        sbW.append(", shareCTA=");
        sbW.append(shareCTA);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", imageId=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}
