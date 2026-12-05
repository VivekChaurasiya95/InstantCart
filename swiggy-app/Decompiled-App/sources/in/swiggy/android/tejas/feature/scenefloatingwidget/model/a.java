package in.swiggy.android.tejas.feature.scenefloatingwidget.model;

import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AccessibilityData accessibility;
    private final FABWidgetAlignment alignment;
    private final AnalyticsData analyticsData;
    private final c closeIcon;
    private final c ctaIcon;
    private final String ctaLabel;
    private final ContainerStyleV2 itemCtaStyle;
    private final ArrayList<d> items;
    private final ContainerStyleV2 listItemStyle;
    private final ContainerStyleV2 listStyle;
    private final FABWidgetModeV2 mode;
    private final String placement;

    @NotNull
    private final FloatingProgressButton.StrokeConfig strokeConfig;

    public a(ArrayList arrayList, String str, c cVar, c cVar2, ContainerStyleV2 containerStyleV2, ContainerStyleV2 containerStyleV3, ContainerStyleV2 containerStyleV4, String str2, FABWidgetModeV2 fABWidgetModeV2, AnalyticsData analyticsData, AccessibilityData accessibilityData, FloatingProgressButton.StrokeConfig strokeConfig, FABWidgetAlignment fABWidgetAlignment) {
        this.items = arrayList;
        this.ctaLabel = str;
        this.ctaIcon = cVar;
        this.closeIcon = cVar2;
        this.listStyle = containerStyleV2;
        this.listItemStyle = containerStyleV3;
        this.itemCtaStyle = containerStyleV4;
        this.placement = str2;
        this.mode = fABWidgetModeV2;
        this.analyticsData = analyticsData;
        this.accessibility = accessibilityData;
        this.strokeConfig = strokeConfig;
        this.alignment = fABWidgetAlignment;
    }

    public final FABWidgetAlignment a() {
        return this.alignment;
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final c c() {
        return this.closeIcon;
    }

    public final c d() {
        return this.ctaIcon;
    }

    public final String e() {
        return this.ctaLabel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.ctaLabel, aVar.ctaLabel) && Intrinsics.e(this.ctaIcon, aVar.ctaIcon) && Intrinsics.e(this.closeIcon, aVar.closeIcon) && Intrinsics.e(this.listStyle, aVar.listStyle) && Intrinsics.e(this.listItemStyle, aVar.listItemStyle) && Intrinsics.e(this.itemCtaStyle, aVar.itemCtaStyle) && Intrinsics.e(this.placement, aVar.placement) && this.mode == aVar.mode && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.accessibility, aVar.accessibility) && Intrinsics.e(this.strokeConfig, aVar.strokeConfig) && this.alignment == aVar.alignment;
    }

    public final ArrayList f() {
        return this.items;
    }

    public final ContainerStyleV2 g() {
        return this.listItemStyle;
    }

    public final ContainerStyleV2 h() {
        return this.listStyle;
    }

    public final int hashCode() {
        ArrayList<d> arrayList = this.items;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.ctaLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        c cVar = this.ctaIcon;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.closeIcon;
        int iHashCode4 = (iHashCode3 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.listStyle;
        int iHashCode5 = (iHashCode4 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        ContainerStyleV2 containerStyleV3 = this.listItemStyle;
        int iHashCode6 = (iHashCode5 + (containerStyleV3 == null ? 0 : containerStyleV3.hashCode())) * 31;
        ContainerStyleV2 containerStyleV4 = this.itemCtaStyle;
        int iHashCode7 = (iHashCode6 + (containerStyleV4 == null ? 0 : containerStyleV4.hashCode())) * 31;
        String str2 = this.placement;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FABWidgetModeV2 fABWidgetModeV2 = this.mode;
        int iHashCode9 = (iHashCode8 + (fABWidgetModeV2 == null ? 0 : fABWidgetModeV2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode10 = (iHashCode9 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode11 = (this.strokeConfig.hashCode() + ((iHashCode10 + (accessibilityData == null ? 0 : accessibilityData.hashCode())) * 31)) * 31;
        FABWidgetAlignment fABWidgetAlignment = this.alignment;
        return iHashCode11 + (fABWidgetAlignment != null ? fABWidgetAlignment.hashCode() : 0);
    }

    public final FABWidgetModeV2 i() {
        return this.mode;
    }

    public final FloatingProgressButton.StrokeConfig j() {
        return this.strokeConfig;
    }

    public final String toString() {
        return "FloatingActionWidgetV2(items=" + this.items + ", ctaLabel=" + this.ctaLabel + ", ctaIcon=" + this.ctaIcon + ", closeIcon=" + this.closeIcon + ", listStyle=" + this.listStyle + ", listItemStyle=" + this.listItemStyle + ", itemCtaStyle=" + this.itemCtaStyle + ", placement=" + this.placement + ", mode=" + this.mode + ", analyticsData=" + this.analyticsData + ", accessibility=" + this.accessibility + ", strokeConfig=" + this.strokeConfig + ", alignment=" + this.alignment + ")";
    }
}
