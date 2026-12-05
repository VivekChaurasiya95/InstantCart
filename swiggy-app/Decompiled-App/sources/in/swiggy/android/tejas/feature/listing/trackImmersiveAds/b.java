package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final CTA action;

    @NotNull
    private final AdProviderType adDataProviderType;
    private final String adUnitId;
    private final String altCTAText;
    private final String altText;
    private final AnalyticsData analytics;
    private final String aspectRatio;
    private final Integer autoScrollTimer;
    private final String backgroundImage;
    private final String entityType;
    private final ThirdPartyAdsTracker externalMarketing;
    private final boolean frequencyCappingEnabled;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final String subTitle;
    private final ThemeType themeType;
    private final String thumbnail;
    private final String title;
    private final String titleIcon;

    public b(String str, String str2, CTA cta, String str3, boolean z, AnalyticsData analyticsData, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, String str11, ThirdPartyAdsTracker thirdPartyAdsTracker, ThemeType themeType, AdProviderType adProviderType, String str12) {
        str.getClass();
        str2.getClass();
        adProviderType.getClass();
        this.id = str;
        this.imageId = str2;
        this.action = cta;
        this.entityType = str3;
        this.frequencyCappingEnabled = z;
        this.analytics = analyticsData;
        this.altText = str4;
        this.altCTAText = str5;
        this.thumbnail = str6;
        this.title = str7;
        this.subTitle = str8;
        this.titleIcon = str9;
        this.aspectRatio = str10;
        this.autoScrollTimer = num;
        this.backgroundImage = str11;
        this.externalMarketing = thirdPartyAdsTracker;
        this.themeType = themeType;
        this.adDataProviderType = adProviderType;
        this.adUnitId = str12;
    }

    public final CTA a() {
        return this.action;
    }

    public final String b() {
        return this.adUnitId;
    }

    public final AnalyticsData c() {
        return this.analytics;
    }

    public final Integer d() {
        return this.autoScrollTimer;
    }

    public final String e() {
        return this.backgroundImage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.imageId, bVar.imageId) && Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.entityType, bVar.entityType) && this.frequencyCappingEnabled == bVar.frequencyCappingEnabled && Intrinsics.e(this.analytics, bVar.analytics) && Intrinsics.e(this.altText, bVar.altText) && Intrinsics.e(this.altCTAText, bVar.altCTAText) && Intrinsics.e(this.thumbnail, bVar.thumbnail) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subTitle, bVar.subTitle) && Intrinsics.e(this.titleIcon, bVar.titleIcon) && Intrinsics.e(this.aspectRatio, bVar.aspectRatio) && Intrinsics.e(this.autoScrollTimer, bVar.autoScrollTimer) && Intrinsics.e(this.backgroundImage, bVar.backgroundImage) && Intrinsics.e(this.externalMarketing, bVar.externalMarketing) && this.themeType == bVar.themeType && this.adDataProviderType == bVar.adDataProviderType && Intrinsics.e(this.adUnitId, bVar.adUnitId);
    }

    public final ThirdPartyAdsTracker f() {
        return this.externalMarketing;
    }

    public final String g() {
        return this.id;
    }

    public final String h() {
        return this.imageId;
    }

    public final int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.imageId);
        CTA cta = this.action;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.entityType;
        int iC = w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.frequencyCappingEnabled);
        AnalyticsData analyticsData = this.analytics;
        int iHashCode2 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str2 = this.altText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.altCTAText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thumbnail;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.titleIcon;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.aspectRatio;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.autoScrollTimer;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.backgroundImage;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        int iHashCode12 = (iHashCode11 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        ThemeType themeType = this.themeType;
        int iHashCode13 = (this.adDataProviderType.hashCode() + ((iHashCode12 + (themeType == null ? 0 : themeType.hashCode())) * 31)) * 31;
        String str10 = this.adUnitId;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public final ThemeType i() {
        return this.themeType;
    }

    public final String j() {
        return this.title;
    }

    public final String k() {
        return this.titleIcon;
    }

    public final boolean l() {
        String str;
        return (this.adDataProviderType != AdProviderType.GoogleAdMob || (str = this.adUnitId) == null || StringsKt.T(str)) ? false : true;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.imageId;
        CTA cta = this.action;
        String str3 = this.entityType;
        boolean z = this.frequencyCappingEnabled;
        AnalyticsData analyticsData = this.analytics;
        String str4 = this.altText;
        String str5 = this.altCTAText;
        String str6 = this.thumbnail;
        String str7 = this.title;
        String str8 = this.subTitle;
        String str9 = this.titleIcon;
        String str10 = this.aspectRatio;
        Integer num = this.autoScrollTimer;
        String str11 = this.backgroundImage;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        ThemeType themeType = this.themeType;
        AdProviderType adProviderType = this.adDataProviderType;
        String str12 = this.adUnitId;
        StringBuilder sbW = w.w("TrackAdsImageItem(id=", str, ", imageId=", str2, ", action=");
        sbW.append(cta);
        sbW.append(", entityType=");
        sbW.append(str3);
        sbW.append(", frequencyCappingEnabled=");
        sbW.append(z);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", altText=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", altCTAText=", str5, ", thumbnail=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", title=", str7, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", titleIcon=", str9, ", aspectRatio=");
        androidx.activity.a.y(num, str10, ", autoScrollTimer=", ", backgroundImage=", sbW);
        sbW.append(str11);
        sbW.append(", externalMarketing=");
        sbW.append(thirdPartyAdsTracker);
        sbW.append(", themeType=");
        sbW.append(themeType);
        sbW.append(", adDataProviderType=");
        sbW.append(adProviderType);
        sbW.append(", adUnitId=");
        return l.v(sbW, str12, ")");
    }
}
