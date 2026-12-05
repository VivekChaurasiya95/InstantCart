package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final CTA action;
    private final AnalyticsData analytics;
    private final String aspectRatio = null;
    private final Integer autoScrollTimer;
    private final String backgroundImage;

    @NotNull
    private final DynamicWidgetConfig dynamicWidgetConfig;
    private final ThirdPartyAdsTracker externalMarketing;
    private final String subTitle;
    private final ThemeType themeType;
    private final String title;
    private final String titleIcon;

    public a(DynamicWidgetConfig dynamicWidgetConfig, CTA cta, AnalyticsData analyticsData, String str, String str2, String str3, Integer num, String str4, ThirdPartyAdsTracker thirdPartyAdsTracker, ThemeType themeType) {
        this.dynamicWidgetConfig = dynamicWidgetConfig;
        this.action = cta;
        this.analytics = analyticsData;
        this.title = str;
        this.subTitle = str2;
        this.titleIcon = str3;
        this.autoScrollTimer = num;
        this.backgroundImage = str4;
        this.externalMarketing = thirdPartyAdsTracker;
        this.themeType = themeType;
    }

    public final CTA a() {
        return this.action;
    }

    public final AnalyticsData b() {
        return this.analytics;
    }

    public final Integer c() {
        return this.autoScrollTimer;
    }

    public final String d() {
        return this.backgroundImage;
    }

    public final DynamicWidgetConfig e() {
        return this.dynamicWidgetConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.dynamicWidgetConfig, aVar.dynamicWidgetConfig) && Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.analytics, aVar.analytics) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subTitle, aVar.subTitle) && Intrinsics.e(this.titleIcon, aVar.titleIcon) && Intrinsics.e(this.aspectRatio, aVar.aspectRatio) && Intrinsics.e(this.autoScrollTimer, aVar.autoScrollTimer) && Intrinsics.e(this.backgroundImage, aVar.backgroundImage) && Intrinsics.e(this.externalMarketing, aVar.externalMarketing) && this.themeType == aVar.themeType;
    }

    public final ThirdPartyAdsTracker f() {
        return this.externalMarketing;
    }

    public final ThemeType g() {
        return this.themeType;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        int iHashCode = this.dynamicWidgetConfig.hashCode() * 31;
        CTA cta = this.action;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode3 = (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleIcon;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aspectRatio;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.autoScrollTimer;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.backgroundImage;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        int iHashCode10 = (iHashCode9 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        ThemeType themeType = this.themeType;
        return iHashCode10 + (themeType != null ? themeType.hashCode() : 0);
    }

    public final String i() {
        return this.titleIcon;
    }

    public final String toString() {
        DynamicWidgetConfig dynamicWidgetConfig = this.dynamicWidgetConfig;
        CTA cta = this.action;
        AnalyticsData analyticsData = this.analytics;
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.titleIcon;
        String str4 = this.aspectRatio;
        Integer num = this.autoScrollTimer;
        String str5 = this.backgroundImage;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.externalMarketing;
        ThemeType themeType = this.themeType;
        StringBuilder sb = new StringBuilder("TrackAdsDynamicWidgetItem(dynamicWidgetConfig=");
        sb.append(dynamicWidgetConfig);
        sb.append(", action=");
        sb.append(cta);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", title=");
        sb.append(str);
        sb.append(", subTitle=");
        androidx.compose.ui.unit.a.z(sb, str2, ", titleIcon=", str3, ", aspectRatio=");
        androidx.activity.a.y(num, str4, ", autoScrollTimer=", ", backgroundImage=", sb);
        sb.append(str5);
        sb.append(", externalMarketing=");
        sb.append(thirdPartyAdsTracker);
        sb.append(", themeType=");
        sb.append(themeType);
        sb.append(")");
        return sb.toString();
    }
}
