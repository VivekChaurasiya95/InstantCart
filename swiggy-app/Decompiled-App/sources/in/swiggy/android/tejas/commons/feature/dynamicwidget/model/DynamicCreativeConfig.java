package in.swiggy.android.tejas.commons.feature.dynamicwidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ja\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "", "dynamicWidgetConfig", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "isFrequencyCappingEnabled", "", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "isManualAds", "thirdPartyAdsTracker", "Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;ZLin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;ZLin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;)V", "getDynamicWidgetConfig", "()Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "()Z", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getThirdPartyAdsTracker", "()Lin/swiggy/android/tejas/commons/feature/listing/doubleverifytracker/model/ThirdPartyAdsTracker;", "getAccessibility", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicCreativeConfig {
    private final AccessibilityData accessibility;
    private final AnalyticsData analytics;

    @NotNull
    private final CTA cta;

    @NotNull
    private final DynamicWidgetConfig dynamicWidgetConfig;
    private final FrequencyCapping frequencyCapping;
    private final boolean isFrequencyCappingEnabled;
    private final boolean isManualAds;
    private final ThirdPartyAdsTracker thirdPartyAdsTracker;

    public /* synthetic */ DynamicCreativeConfig(DynamicWidgetConfig dynamicWidgetConfig, CTA cta, AnalyticsData analyticsData, boolean z, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, AccessibilityData accessibilityData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dynamicWidgetConfig, cta, (i2 & 4) != 0 ? null : analyticsData, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : frequencyCapping, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : thirdPartyAdsTracker, (i2 & 128) != 0 ? null : accessibilityData);
    }

    public static /* synthetic */ DynamicCreativeConfig copy$default(DynamicCreativeConfig dynamicCreativeConfig, DynamicWidgetConfig dynamicWidgetConfig, CTA cta, AnalyticsData analyticsData, boolean z, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, AccessibilityData accessibilityData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dynamicWidgetConfig = dynamicCreativeConfig.dynamicWidgetConfig;
        }
        if ((i2 & 2) != 0) {
            cta = dynamicCreativeConfig.cta;
        }
        if ((i2 & 4) != 0) {
            analyticsData = dynamicCreativeConfig.analytics;
        }
        if ((i2 & 8) != 0) {
            z = dynamicCreativeConfig.isFrequencyCappingEnabled;
        }
        if ((i2 & 16) != 0) {
            frequencyCapping = dynamicCreativeConfig.frequencyCapping;
        }
        if ((i2 & 32) != 0) {
            z2 = dynamicCreativeConfig.isManualAds;
        }
        if ((i2 & 64) != 0) {
            thirdPartyAdsTracker = dynamicCreativeConfig.thirdPartyAdsTracker;
        }
        if ((i2 & 128) != 0) {
            accessibilityData = dynamicCreativeConfig.accessibility;
        }
        ThirdPartyAdsTracker thirdPartyAdsTracker2 = thirdPartyAdsTracker;
        AccessibilityData accessibilityData2 = accessibilityData;
        FrequencyCapping frequencyCapping2 = frequencyCapping;
        boolean z3 = z2;
        return dynamicCreativeConfig.copy(dynamicWidgetConfig, cta, analyticsData, z, frequencyCapping2, z3, thirdPartyAdsTracker2, accessibilityData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DynamicWidgetConfig getDynamicWidgetConfig() {
        return this.dynamicWidgetConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsManualAds() {
        return this.isManualAds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final DynamicCreativeConfig copy(@NotNull DynamicWidgetConfig dynamicWidgetConfig, @NotNull CTA cta, AnalyticsData analytics, boolean isFrequencyCappingEnabled, FrequencyCapping frequencyCapping, boolean isManualAds, ThirdPartyAdsTracker thirdPartyAdsTracker, AccessibilityData accessibility) {
        dynamicWidgetConfig.getClass();
        cta.getClass();
        return new DynamicCreativeConfig(dynamicWidgetConfig, cta, analytics, isFrequencyCappingEnabled, frequencyCapping, isManualAds, thirdPartyAdsTracker, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicCreativeConfig)) {
            return false;
        }
        DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) other;
        return Intrinsics.e(this.dynamicWidgetConfig, dynamicCreativeConfig.dynamicWidgetConfig) && Intrinsics.e(this.cta, dynamicCreativeConfig.cta) && Intrinsics.e(this.analytics, dynamicCreativeConfig.analytics) && this.isFrequencyCappingEnabled == dynamicCreativeConfig.isFrequencyCappingEnabled && Intrinsics.e(this.frequencyCapping, dynamicCreativeConfig.frequencyCapping) && this.isManualAds == dynamicCreativeConfig.isManualAds && Intrinsics.e(this.thirdPartyAdsTracker, dynamicCreativeConfig.thirdPartyAdsTracker) && Intrinsics.e(this.accessibility, dynamicCreativeConfig.accessibility);
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final DynamicWidgetConfig getDynamicWidgetConfig() {
        return this.dynamicWidgetConfig;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final ThirdPartyAdsTracker getThirdPartyAdsTracker() {
        return this.thirdPartyAdsTracker;
    }

    public int hashCode() {
        int iHashCode = (this.cta.hashCode() + (this.dynamicWidgetConfig.hashCode() * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iC = w.c((iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.isFrequencyCappingEnabled);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iC2 = w.c((iC + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31, 31, this.isManualAds);
        ThirdPartyAdsTracker thirdPartyAdsTracker = this.thirdPartyAdsTracker;
        int iHashCode2 = (iC2 + (thirdPartyAdsTracker == null ? 0 : thirdPartyAdsTracker.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        return iHashCode2 + (accessibilityData != null ? accessibilityData.hashCode() : 0);
    }

    public final boolean isFrequencyCappingEnabled() {
        return this.isFrequencyCappingEnabled;
    }

    public final boolean isManualAds() {
        return this.isManualAds;
    }

    @NotNull
    public String toString() {
        return "DynamicCreativeConfig(dynamicWidgetConfig=" + this.dynamicWidgetConfig + ", cta=" + this.cta + ", analytics=" + this.analytics + ", isFrequencyCappingEnabled=" + this.isFrequencyCappingEnabled + ", frequencyCapping=" + this.frequencyCapping + ", isManualAds=" + this.isManualAds + ", thirdPartyAdsTracker=" + this.thirdPartyAdsTracker + ", accessibility=" + this.accessibility + ")";
    }

    public DynamicCreativeConfig(@NotNull DynamicWidgetConfig dynamicWidgetConfig, @NotNull CTA cta, AnalyticsData analyticsData, boolean z, FrequencyCapping frequencyCapping, boolean z2, ThirdPartyAdsTracker thirdPartyAdsTracker, AccessibilityData accessibilityData) {
        dynamicWidgetConfig.getClass();
        cta.getClass();
        this.dynamicWidgetConfig = dynamicWidgetConfig;
        this.cta = cta;
        this.analytics = analyticsData;
        this.isFrequencyCappingEnabled = z;
        this.frequencyCapping = frequencyCapping;
        this.isManualAds = z2;
        this.thirdPartyAdsTracker = thirdPartyAdsTracker;
        this.accessibility = accessibilityData;
    }
}
