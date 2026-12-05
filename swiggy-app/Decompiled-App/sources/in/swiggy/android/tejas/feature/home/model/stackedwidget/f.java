package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final AnalyticsData analyticsData;
    private final String backgroundAssetId;
    private final boolean changeTabsOnScroll;
    private final ContainerStyle containerStyle;
    private final String entityId;
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final GridHeaderData header;

    @NotNull
    private final String id;
    private boolean isFbt;
    private final boolean isFrequencyCappingEnabled;
    private final boolean showImageTabs;

    @NotNull
    private final List<g> tabContainers;

    @NotNull
    private final List<TabEntity> tabs;

    @NotNull
    private final i tabsStyle;
    private final SeparatorConfig widgetSeparatorConfig;
    private final WidgetTheme widgetTheme;

    public f(GridHeaderData gridHeaderData, ContainerStyle containerStyle, ArrayList arrayList, i iVar, boolean z, WidgetTheme widgetTheme, SeparatorConfig separatorConfig, String str, ArrayList arrayList2, AnalyticsData analyticsData, boolean z2, String str2, FrequencyCapping frequencyCapping, String str3, boolean z3, String str4) {
        str.getClass();
        this.header = gridHeaderData;
        this.containerStyle = containerStyle;
        this.tabs = arrayList;
        this.tabsStyle = iVar;
        this.showImageTabs = z;
        this.widgetTheme = widgetTheme;
        this.widgetSeparatorConfig = separatorConfig;
        this.id = str;
        this.tabContainers = arrayList2;
        this.analyticsData = analyticsData;
        this.isFrequencyCappingEnabled = z2;
        this.entityType = str2;
        this.frequencyCapping = frequencyCapping;
        this.entityId = str3;
        this.changeTabsOnScroll = z3;
        this.isFbt = false;
        this.backgroundAssetId = str4;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.backgroundAssetId;
    }

    public final boolean c() {
        return this.changeTabsOnScroll;
    }

    public final ContainerStyle d() {
        return this.containerStyle;
    }

    public final String e() {
        return this.entityId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.header, fVar.header) && Intrinsics.e(this.containerStyle, fVar.containerStyle) && Intrinsics.e(this.tabs, fVar.tabs) && Intrinsics.e(this.tabsStyle, fVar.tabsStyle) && this.showImageTabs == fVar.showImageTabs && Intrinsics.e(this.widgetTheme, fVar.widgetTheme) && Intrinsics.e(this.widgetSeparatorConfig, fVar.widgetSeparatorConfig) && Intrinsics.e(this.id, fVar.id) && Intrinsics.e(this.tabContainers, fVar.tabContainers) && Intrinsics.e(this.analyticsData, fVar.analyticsData) && this.isFrequencyCappingEnabled == fVar.isFrequencyCappingEnabled && Intrinsics.e(this.entityType, fVar.entityType) && Intrinsics.e(this.frequencyCapping, fVar.frequencyCapping) && Intrinsics.e(this.entityId, fVar.entityId) && this.changeTabsOnScroll == fVar.changeTabsOnScroll && this.isFbt == fVar.isFbt && Intrinsics.e(this.backgroundAssetId, fVar.backgroundAssetId);
    }

    public final String f() {
        return this.entityType;
    }

    public final FrequencyCapping g() {
        return this.frequencyCapping;
    }

    public final GridHeaderData h() {
        return this.header;
    }

    public final int hashCode() {
        GridHeaderData gridHeaderData = this.header;
        int iHashCode = (gridHeaderData == null ? 0 : gridHeaderData.hashCode()) * 31;
        ContainerStyle containerStyle = this.containerStyle;
        int iC = w.c((this.tabsStyle.hashCode() + l.d((iHashCode + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31, 31, this.tabs)) * 31, 31, this.showImageTabs);
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode2 = (iC + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        SeparatorConfig separatorConfig = this.widgetSeparatorConfig;
        int iD = l.d(w.b((iHashCode2 + (separatorConfig == null ? 0 : separatorConfig.hashCode())) * 31, 31, this.id), 31, this.tabContainers);
        AnalyticsData analyticsData = this.analyticsData;
        int iC2 = w.c((iD + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.isFrequencyCappingEnabled);
        String str = this.entityType;
        int iHashCode3 = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode4 = (iHashCode3 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        String str2 = this.entityId;
        int iC3 = w.c(w.c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.changeTabsOnScroll), 31, this.isFbt);
        String str3 = this.backgroundAssetId;
        return iC3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String i() {
        return this.id;
    }

    public final boolean j() {
        return this.showImageTabs;
    }

    public final List k() {
        return this.tabContainers;
    }

    public final List l() {
        return this.tabs;
    }

    public final i m() {
        return this.tabsStyle;
    }

    public final SeparatorConfig n() {
        return this.widgetSeparatorConfig;
    }

    public final WidgetTheme o() {
        return this.widgetTheme;
    }

    public final boolean p() {
        return this.isFbt;
    }

    public final boolean q() {
        return this.isFrequencyCappingEnabled;
    }

    public final void r() {
        this.isFbt = true;
    }

    public final String toString() {
        GridHeaderData gridHeaderData = this.header;
        ContainerStyle containerStyle = this.containerStyle;
        List<TabEntity> list = this.tabs;
        i iVar = this.tabsStyle;
        boolean z = this.showImageTabs;
        WidgetTheme widgetTheme = this.widgetTheme;
        SeparatorConfig separatorConfig = this.widgetSeparatorConfig;
        String str = this.id;
        List<g> list2 = this.tabContainers;
        AnalyticsData analyticsData = this.analyticsData;
        boolean z2 = this.isFrequencyCappingEnabled;
        String str2 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str3 = this.entityId;
        boolean z3 = this.changeTabsOnScroll;
        boolean z4 = this.isFbt;
        String str4 = this.backgroundAssetId;
        StringBuilder sb = new StringBuilder("StackedWidgetItem(header=");
        sb.append(gridHeaderData);
        sb.append(", containerStyle=");
        sb.append(containerStyle);
        sb.append(", tabs=");
        sb.append(list);
        sb.append(", tabsStyle=");
        sb.append(iVar);
        sb.append(", showImageTabs=");
        sb.append(z);
        sb.append(", widgetTheme=");
        sb.append(widgetTheme);
        sb.append(", widgetSeparatorConfig=");
        sb.append(separatorConfig);
        sb.append(", id=");
        sb.append(str);
        sb.append(", tabContainers=");
        sb.append(list2);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", isFrequencyCappingEnabled=");
        androidx.compose.ui.unit.a.B(sb, z2, ", entityType=", str2, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", entityId=");
        sb.append(str3);
        sb.append(", changeTabsOnScroll=");
        com.airbnb.lottie.compose.a.A(sb, z3, ", isFbt=", z4, ", backgroundAssetId=");
        return l.v(sb, str4, ")");
    }
}
