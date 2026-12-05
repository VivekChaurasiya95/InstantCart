package in.swiggy.android.tejas.feature.home.model;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends HomeConfig {
    private final AccessibilityData accessibility;

    @NotNull
    private final FloatingCtaAlignment alignment;
    private final AnalyticsData analytics;
    private final ContainerStyleV2 containerStyle;
    private final h icon;

    @NotNull
    private final String label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, h hVar, ContainerStyleV2 containerStyleV2, AccessibilityData accessibilityData, AnalyticsData analyticsData, FloatingCtaAlignment floatingCtaAlignment) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        str.getClass();
        floatingCtaAlignment.getClass();
        this.label = str;
        this.icon = hVar;
        this.containerStyle = containerStyleV2;
        this.accessibility = accessibilityData;
        this.analytics = analyticsData;
        this.alignment = floatingCtaAlignment;
    }

    public final FloatingCtaAlignment b() {
        return this.alignment;
    }

    public final ContainerStyleV2 c() {
        return this.containerStyle;
    }

    public final h d() {
        return this.icon;
    }

    public final String e() {
        return this.label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.label, gVar.label) && Intrinsics.e(this.icon, gVar.icon) && Intrinsics.e(this.containerStyle, gVar.containerStyle) && Intrinsics.e(this.accessibility, gVar.accessibility) && Intrinsics.e(this.analytics, gVar.analytics) && this.alignment == gVar.alignment;
    }

    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    public final int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        h hVar = this.icon;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode3 = (iHashCode2 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode4 = (iHashCode3 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return this.alignment.hashCode() + ((iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "FloatingCtaConfig(label=" + this.label + ", icon=" + this.icon + ", containerStyle=" + this.containerStyle + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", alignment=" + this.alignment + ")";
    }
}
