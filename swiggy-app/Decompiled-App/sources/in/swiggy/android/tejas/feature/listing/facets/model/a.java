package in.swiggy.android.tejas.feature.listing.facets.model;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.Layout;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final c cardFacetIcon;

    @NotNull
    private final CardFacetType cardFacetType;
    private final int count;

    @NotNull
    private final List<e> facetGroups;
    private final h fixedFacetConfig;
    private final boolean isInlineFilter;
    private final boolean isMultiRowFilter;
    private final GridLayout layout;
    private final k moreFilter;
    private final m pmmConfigs;
    private final String quicksFacetTitle;
    private final int resultCount;
    private final RemoteLottieEntity smartFilterFTUELoader;
    private AnalyticsData sortAnalytics;
    private final List<n> sortItems;
    private final in.swiggy.android.tejas.feature.restaurant.model.i sortViewConfigItem;

    @NotNull
    private final Layout.Theme.ThemeInfo.ThemeType theme;

    @NotNull
    private final UIType uiType;

    public /* synthetic */ a(ArrayList arrayList, List list, AnalyticsData analyticsData, int i2, int i3, h hVar, String str, boolean z, GridLayout gridLayout, in.swiggy.android.tejas.feature.restaurant.model.i iVar, c cVar, CardFacetType cardFacetType, k kVar, UIType uIType, RemoteLottieEntity remoteLottieEntity, Layout.Theme.ThemeInfo.ThemeType themeType, m mVar, int i4) {
        this(arrayList, list, (i4 & 4) != 0 ? null : analyticsData, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) == 0, hVar, str, (i4 & 256) != 0 ? false : z, (i4 & 512) != 0 ? null : gridLayout, (i4 & 1024) != 0 ? null : iVar, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : cVar, (i4 & 4096) != 0 ? CardFacetType.FACET_WIDGET_TYPE_DEFAULT : cardFacetType, (i4 & 8192) != 0 ? null : kVar, (i4 & 16384) != 0 ? UIType.DEFAULT : uIType, (32768 & i4) != 0 ? null : remoteLottieEntity, (65536 & i4) != 0 ? Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE : themeType, (i4 & 131072) != 0 ? null : mVar);
    }

    public static a a(a aVar, ArrayList arrayList, ArrayList arrayList2, AnalyticsData analyticsData, int i2) {
        List<n> list = (i2 & 2) != 0 ? aVar.sortItems : arrayList2;
        AnalyticsData analyticsData2 = (i2 & 4) != 0 ? aVar.sortAnalytics : analyticsData;
        int i3 = aVar.count;
        int i4 = aVar.resultCount;
        boolean z = aVar.isInlineFilter;
        h hVar = aVar.fixedFacetConfig;
        String str = aVar.quicksFacetTitle;
        boolean z2 = aVar.isMultiRowFilter;
        GridLayout gridLayout = aVar.layout;
        in.swiggy.android.tejas.feature.restaurant.model.i iVar = aVar.sortViewConfigItem;
        c cVar = aVar.cardFacetIcon;
        CardFacetType cardFacetType = aVar.cardFacetType;
        k kVar = aVar.moreFilter;
        UIType uIType = aVar.uiType;
        RemoteLottieEntity remoteLottieEntity = aVar.smartFilterFTUELoader;
        Layout.Theme.ThemeInfo.ThemeType themeType = aVar.theme;
        m mVar = aVar.pmmConfigs;
        aVar.getClass();
        cardFacetType.getClass();
        uIType.getClass();
        themeType.getClass();
        return new a(arrayList, list, analyticsData2, i3, i4, z, hVar, str, z2, gridLayout, iVar, cVar, cardFacetType, kVar, uIType, remoteLottieEntity, themeType, mVar);
    }

    public final CardFacetType b() {
        return this.cardFacetType;
    }

    public final int c() {
        return this.count;
    }

    public final List d() {
        return this.facetGroups;
    }

    public final h e() {
        return this.fixedFacetConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.facetGroups, aVar.facetGroups) && Intrinsics.e(this.sortItems, aVar.sortItems) && Intrinsics.e(this.sortAnalytics, aVar.sortAnalytics) && this.count == aVar.count && this.resultCount == aVar.resultCount && this.isInlineFilter == aVar.isInlineFilter && Intrinsics.e(this.fixedFacetConfig, aVar.fixedFacetConfig) && Intrinsics.e(this.quicksFacetTitle, aVar.quicksFacetTitle) && this.isMultiRowFilter == aVar.isMultiRowFilter && Intrinsics.e(this.layout, aVar.layout) && Intrinsics.e(this.sortViewConfigItem, aVar.sortViewConfigItem) && Intrinsics.e(this.cardFacetIcon, aVar.cardFacetIcon) && this.cardFacetType == aVar.cardFacetType && Intrinsics.e(this.moreFilter, aVar.moreFilter) && this.uiType == aVar.uiType && Intrinsics.e(this.smartFilterFTUELoader, aVar.smartFilterFTUELoader) && Intrinsics.e(this.theme, aVar.theme) && Intrinsics.e(this.pmmConfigs, aVar.pmmConfigs);
    }

    public final GridLayout f() {
        return this.layout;
    }

    public final k g() {
        return this.moreFilter;
    }

    public final m h() {
        return this.pmmConfigs;
    }

    public final int hashCode() {
        int iHashCode = this.facetGroups.hashCode() * 31;
        List<n> list = this.sortItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        AnalyticsData analyticsData = this.sortAnalytics;
        int iC = w.c(androidx.camera.camera2.internal.l.b(this.resultCount, androidx.camera.camera2.internal.l.b(this.count, (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31), 31), 31, this.isInlineFilter);
        h hVar = this.fixedFacetConfig;
        int iHashCode3 = (iC + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str = this.quicksFacetTitle;
        int iC2 = w.c((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.isMultiRowFilter);
        GridLayout gridLayout = this.layout;
        int iHashCode4 = (iC2 + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        in.swiggy.android.tejas.feature.restaurant.model.i iVar = this.sortViewConfigItem;
        int iHashCode5 = (iHashCode4 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        c cVar = this.cardFacetIcon;
        int iHashCode6 = (this.cardFacetType.hashCode() + ((iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31;
        k kVar = this.moreFilter;
        int iHashCode7 = (this.uiType.hashCode() + ((iHashCode6 + (kVar == null ? 0 : kVar.hashCode())) * 31)) * 31;
        RemoteLottieEntity remoteLottieEntity = this.smartFilterFTUELoader;
        int iHashCode8 = (this.theme.hashCode() + ((iHashCode7 + (remoteLottieEntity == null ? 0 : remoteLottieEntity.hashCode())) * 31)) * 31;
        m mVar = this.pmmConfigs;
        return iHashCode8 + (mVar != null ? mVar.hashCode() : 0);
    }

    public final int i() {
        return this.resultCount;
    }

    public final RemoteLottieEntity j() {
        return this.smartFilterFTUELoader;
    }

    public final AnalyticsData k() {
        return this.sortAnalytics;
    }

    public final List l() {
        return this.sortItems;
    }

    public final in.swiggy.android.tejas.feature.restaurant.model.i m() {
        return this.sortViewConfigItem;
    }

    public final Layout.Theme.ThemeInfo.ThemeType n() {
        return this.theme;
    }

    public final UIType o() {
        return this.uiType;
    }

    public final boolean p() {
        return this.isInlineFilter;
    }

    public final boolean q() {
        return this.isMultiRowFilter;
    }

    public final void r(AnalyticsData analyticsData) {
        this.sortAnalytics = analyticsData;
    }

    public final String toString() {
        List<e> list = this.facetGroups;
        List<n> list2 = this.sortItems;
        AnalyticsData analyticsData = this.sortAnalytics;
        int i2 = this.count;
        int i3 = this.resultCount;
        boolean z = this.isInlineFilter;
        h hVar = this.fixedFacetConfig;
        String str = this.quicksFacetTitle;
        boolean z2 = this.isMultiRowFilter;
        GridLayout gridLayout = this.layout;
        in.swiggy.android.tejas.feature.restaurant.model.i iVar = this.sortViewConfigItem;
        c cVar = this.cardFacetIcon;
        CardFacetType cardFacetType = this.cardFacetType;
        k kVar = this.moreFilter;
        UIType uIType = this.uiType;
        RemoteLottieEntity remoteLottieEntity = this.smartFilterFTUELoader;
        Layout.Theme.ThemeInfo.ThemeType themeType = this.theme;
        m mVar = this.pmmConfigs;
        StringBuilder sbN = com.appsflyer.internal.k.n(list, list2, "CardFacet(facetGroups=", ", sortItems=", ", sortAnalytics=");
        sbN.append(analyticsData);
        sbN.append(", count=");
        sbN.append(i2);
        sbN.append(", resultCount=");
        com.swiggy.gandalf.widgets.v2.h.B(sbN, i3, ", isInlineFilter=", z, ", fixedFacetConfig=");
        sbN.append(hVar);
        sbN.append(", quicksFacetTitle=");
        sbN.append(str);
        sbN.append(", isMultiRowFilter=");
        sbN.append(z2);
        sbN.append(", layout=");
        sbN.append(gridLayout);
        sbN.append(", sortViewConfigItem=");
        sbN.append(iVar);
        sbN.append(", cardFacetIcon=");
        sbN.append(cVar);
        sbN.append(", cardFacetType=");
        sbN.append(cardFacetType);
        sbN.append(", moreFilter=");
        sbN.append(kVar);
        sbN.append(", uiType=");
        sbN.append(uIType);
        sbN.append(", smartFilterFTUELoader=");
        sbN.append(remoteLottieEntity);
        sbN.append(", theme=");
        sbN.append(themeType);
        sbN.append(", pmmConfigs=");
        sbN.append(mVar);
        sbN.append(")");
        return sbN.toString();
    }

    public a(List list, List list2, AnalyticsData analyticsData, int i2, int i3, boolean z, h hVar, String str, boolean z2, GridLayout gridLayout, in.swiggy.android.tejas.feature.restaurant.model.i iVar, c cVar, CardFacetType cardFacetType, k kVar, UIType uIType, RemoteLottieEntity remoteLottieEntity, Layout.Theme.ThemeInfo.ThemeType themeType, m mVar) {
        cardFacetType.getClass();
        uIType.getClass();
        themeType.getClass();
        this.facetGroups = list;
        this.sortItems = list2;
        this.sortAnalytics = analyticsData;
        this.count = i2;
        this.resultCount = i3;
        this.isInlineFilter = z;
        this.fixedFacetConfig = hVar;
        this.quicksFacetTitle = str;
        this.isMultiRowFilter = z2;
        this.layout = gridLayout;
        this.sortViewConfigItem = iVar;
        this.cardFacetIcon = cVar;
        this.cardFacetType = cardFacetType;
        this.moreFilter = kVar;
        this.uiType = uIType;
        this.smartFilterFTUELoader = remoteLottieEntity;
        this.theme = themeType;
        this.pmmConfigs = mVar;
    }
}
