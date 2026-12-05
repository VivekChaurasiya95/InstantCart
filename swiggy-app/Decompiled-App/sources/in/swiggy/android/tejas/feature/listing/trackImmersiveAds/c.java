package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final CTA action;
    private final AnalyticsData analytics;
    private final int autoScrollTimer;
    private final CTA bannerAction;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;
    private final String entityType;
    private final ThirdPartyAdsTracker externalMarketing;

    @NotNull
    private final String id;
    private final boolean isFrequencyCappingEnabled;
    private final LotteInfoLayoutCard.LotteStyle lotteStyle;
    private final String lotteUrl;
    private final String subTitle;
    private final ThemeType themeType;
    private final String thumbnail;
    private final String title;
    private final String titleIcon;

    public c(String str, String str2, CTA cta, CTA cta2, String str3, boolean z, AnalyticsData analyticsData, LotteInfoLayoutCard.LotteStyle lotteStyle, String str4, String str5, String str6, String str7, int i2, List list, ThirdPartyAdsTracker thirdPartyAdsTracker, ThemeType themeType) {
        str.getClass();
        list.getClass();
        this.id = str;
        this.lotteUrl = str2;
        this.action = cta;
        this.bannerAction = cta2;
        this.entityType = str3;
        this.isFrequencyCappingEnabled = z;
        this.analytics = analyticsData;
        this.lotteStyle = lotteStyle;
        this.thumbnail = str4;
        this.title = str5;
        this.subTitle = str6;
        this.titleIcon = str7;
        this.autoScrollTimer = i2;
        this.dynamicInfoV2 = list;
        this.externalMarketing = thirdPartyAdsTracker;
        this.themeType = themeType;
    }

    public final CTA a() {
        return this.action;
    }

    public final AnalyticsData b() {
        return this.analytics;
    }

    public final int c() {
        return this.autoScrollTimer;
    }

    public final CTA d() {
        return this.bannerAction;
    }

    public final List e() {
        return this.dynamicInfoV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.lotteUrl, cVar.lotteUrl) && Intrinsics.e(this.action, cVar.action) && Intrinsics.e(this.bannerAction, cVar.bannerAction) && Intrinsics.e(this.entityType, cVar.entityType) && this.isFrequencyCappingEnabled == cVar.isFrequencyCappingEnabled && Intrinsics.e(this.analytics, cVar.analytics) && Intrinsics.e(this.lotteStyle, cVar.lotteStyle) && Intrinsics.e(this.thumbnail, cVar.thumbnail) && Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.subTitle, cVar.subTitle) && Intrinsics.e(this.titleIcon, cVar.titleIcon) && this.autoScrollTimer == cVar.autoScrollTimer && Intrinsics.e(this.dynamicInfoV2, cVar.dynamicInfoV2) && Intrinsics.e(this.externalMarketing, cVar.externalMarketing) && this.themeType == cVar.themeType;
    }

    public final ThirdPartyAdsTracker f() {
        return this.externalMarketing;
    }

    public final String g() {
        return this.id;
    }

    public final String h() {
        return this.lotteUrl;
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.lotteUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CTA cta = this.action;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.bannerAction;
        int iHashCode4 = (iHashCode3 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str2 = this.entityType;
        int iC = w.c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isFrequencyCappingEnabled);
        AnalyticsData analyticsData = this.analytics;
        int iHashCode5 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotteStyle;
        int iHashCode6 = (iHashCode5 + (lotteStyle == null ? 0 : lotteStyle.hashCode())) * 31;
        String str3 = this.thumbnail;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subTitle;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.titleIcon;
        int iD = l.d(l.b(this.autoScrollTimer, (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31, this.dynamicInfoV2);
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        int iHashCode10 = (iD + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        ThemeType themeType = this.themeType;
        return iHashCode10 + (themeType != null ? themeType.hashCode() : 0);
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

    public final String toString() {
        String str = this.id;
        String str2 = this.lotteUrl;
        CTA cta = this.action;
        CTA cta2 = this.bannerAction;
        String str3 = this.entityType;
        boolean z = this.isFrequencyCappingEnabled;
        AnalyticsData analyticsData = this.analytics;
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotteStyle;
        String str4 = this.thumbnail;
        String str5 = this.title;
        String str6 = this.subTitle;
        String str7 = this.titleIcon;
        int i2 = this.autoScrollTimer;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        ThemeType themeType = this.themeType;
        StringBuilder sbW = w.w("TrackLottieAdItem(id=", str, ", lotteUrl=", str2, ", action=");
        sbW.append(cta);
        sbW.append(", bannerAction=");
        sbW.append(cta2);
        sbW.append(", entityType=");
        androidx.compose.ui.unit.a.A(sbW, str3, ", isFrequencyCappingEnabled=", z, ", analytics=");
        sbW.append(analyticsData);
        sbW.append(", lotteStyle=");
        sbW.append(lotteStyle);
        sbW.append(", thumbnail=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", title=", str5, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", titleIcon=", str7, ", autoScrollTimer=");
        sbW.append(i2);
        sbW.append(", dynamicInfoV2=");
        sbW.append(list);
        sbW.append(", externalMarketing=");
        sbW.append(thirdPartyAdsTracker);
        sbW.append(", themeType=");
        sbW.append(themeType);
        sbW.append(")");
        return sbW.toString();
    }
}
