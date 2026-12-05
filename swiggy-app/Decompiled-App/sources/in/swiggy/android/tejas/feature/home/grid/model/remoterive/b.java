package in.swiggy.android.tejas.feature.home.grid.model.remoterive;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.transformers.staggeredgrid.StaggeredMediaLayoutItem;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends StaggeredMediaLayoutItem {
    private final AccessibilityData accessibility;
    private final AnalyticsData analytics;
    private final String animationName;
    private final String artboardName;
    private final String autoBind;
    private final CTA ctaAction;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;
    private String entityType;
    private final String fallbackImage;
    private final FrequencyCapping frequencyCapping;

    @NotNull
    private final String id;
    private final boolean isFrequencyCappingEnabled;
    private final String loopMode;

    @NotNull
    private final List<RiveEventAction> riveEventActions;

    @NotNull
    private final String riveUrl;
    private final boolean shouldShowThumbnail;
    private final String stateMachineName;
    private final ThirdPartyAdsTracker thirdPartyAdsTracker;
    private final String thumbnail;

    public b(String str, String str2, String str3, String str4, String str5, String str6, CTA cta, AnalyticsData analyticsData, String str7, boolean z, String str8, AccessibilityData accessibilityData, FrequencyCapping frequencyCapping, String str9, ThirdPartyAdsTracker thirdPartyAdsTracker, List list, String str10, boolean z2, List list2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        this.id = str;
        this.riveUrl = str2;
        this.loopMode = str3;
        this.animationName = str4;
        this.stateMachineName = str5;
        this.artboardName = str6;
        this.ctaAction = cta;
        this.analytics = analyticsData;
        this.entityType = str7;
        this.isFrequencyCappingEnabled = z;
        this.thumbnail = str8;
        this.accessibility = accessibilityData;
        this.frequencyCapping = frequencyCapping;
        this.fallbackImage = str9;
        this.thirdPartyAdsTracker = thirdPartyAdsTracker;
        this.dynamicInfoV2 = list;
        this.autoBind = str10;
        this.shouldShowThumbnail = z2;
        this.riveEventActions = list2;
    }

    public final String a() {
        return this.animationName;
    }

    public final String b() {
        return this.artboardName;
    }

    public final String c() {
        return this.autoBind;
    }

    public final String d() {
        return this.loopMode;
    }

    public final String e() {
        return this.riveUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.riveUrl, bVar.riveUrl) && Intrinsics.e(this.loopMode, bVar.loopMode) && Intrinsics.e(this.animationName, bVar.animationName) && Intrinsics.e(this.stateMachineName, bVar.stateMachineName) && Intrinsics.e(this.artboardName, bVar.artboardName) && Intrinsics.e(this.ctaAction, bVar.ctaAction) && Intrinsics.e(this.analytics, bVar.analytics) && Intrinsics.e(this.entityType, bVar.entityType) && this.isFrequencyCappingEnabled == bVar.isFrequencyCappingEnabled && Intrinsics.e(this.thumbnail, bVar.thumbnail) && Intrinsics.e(this.accessibility, bVar.accessibility) && Intrinsics.e(this.frequencyCapping, bVar.frequencyCapping) && Intrinsics.e(this.fallbackImage, bVar.fallbackImage) && Intrinsics.e(this.thirdPartyAdsTracker, bVar.thirdPartyAdsTracker) && Intrinsics.e(this.dynamicInfoV2, bVar.dynamicInfoV2) && Intrinsics.e(this.autoBind, bVar.autoBind) && this.shouldShowThumbnail == bVar.shouldShowThumbnail && Intrinsics.e(this.riveEventActions, bVar.riveEventActions);
    }

    public final String f() {
        return this.stateMachineName;
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CTA getCtaAction() {
        return this.ctaAction;
    }

    public final List getDynamicInfoV2() {
        return this.dynamicInfoV2;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final String getFallbackImage() {
        return this.fallbackImage;
    }

    public final String getId() {
        return this.id;
    }

    public final List getRiveEventActions() {
        return this.riveEventActions;
    }

    public final boolean getShouldShowThumbnail() {
        return this.shouldShowThumbnail;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.riveUrl);
        String str = this.loopMode;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.animationName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stateMachineName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.artboardName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CTA cta = this.ctaAction;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode6 = (iHashCode5 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str5 = this.entityType;
        int iC = w.c((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isFrequencyCappingEnabled);
        String str6 = this.thumbnail;
        int iHashCode7 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode8 = (iHashCode7 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode9 = (iHashCode8 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        String str7 = this.fallbackImage;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        int iD = l.d((iHashCode10 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31, 31, this.dynamicInfoV2);
        String str8 = this.autoBind;
        return this.riveEventActions.hashCode() + w.c((iD + (str8 != null ? str8.hashCode() : 0)) * 31, 31, this.shouldShowThumbnail);
    }

    public final boolean isFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.riveUrl;
        String str3 = this.loopMode;
        String str4 = this.animationName;
        String str5 = this.stateMachineName;
        String str6 = this.artboardName;
        CTA cta = this.ctaAction;
        AnalyticsData analyticsData = this.analytics;
        String str7 = this.entityType;
        boolean z = this.isFrequencyCappingEnabled;
        String str8 = this.thumbnail;
        AccessibilityData accessibilityData = this.accessibility;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str9 = this.fallbackImage;
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        List<DynamicInfoV2> list = this.dynamicInfoV2;
        String str10 = this.autoBind;
        boolean z2 = this.shouldShowThumbnail;
        List<RiveEventAction> list2 = this.riveEventActions;
        StringBuilder sbW = w.w("RemoteRiveItem(id=", str, ", riveUrl=", str2, ", loopMode=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", animationName=", str4, ", stateMachineName=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", artboardName=", str6, ", ctaAction=");
        sbW.append(cta);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", entityType=");
        androidx.compose.ui.unit.a.A(sbW, str7, ", isFrequencyCappingEnabled=", z, ", thumbnail=");
        sbW.append(str8);
        sbW.append(", accessibility=");
        sbW.append(accessibilityData);
        sbW.append(", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(", fallbackImage=");
        sbW.append(str9);
        sbW.append(", thirdPartyAdsTracker=");
        sbW.append(thirdPartyAdsTracker);
        sbW.append(", dynamicInfoV2=");
        sbW.append(list);
        sbW.append(", autoBind=");
        androidx.compose.ui.unit.a.A(sbW, str10, ", shouldShowThumbnail=", z2, ", riveEventActions=");
        return a1.m(sbW, list2, ")");
    }
}
