package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final FacetAnimationType facetAnimationType;

    @NotNull
    private final FacetSelectionBehaviour facetSelectionBehaviour;
    private final WidgetTheme facetThemeSelected;

    @NotNull
    private final List<e> filterItems;
    private final boolean hideNavigationTabs;
    private final int horizontalFacetThreshold;

    @NotNull
    private final String id;
    private final boolean isSingleSelection;
    private final float itemSpacing;
    private final g sellAllConfigs;
    private final SeparatorConfig separatorConfig;
    private final h vegModeFilterEntity;

    @NotNull
    private final ViewType viewType;

    @NotNull
    private final Padding widgetPadding;
    private final WidgetTheme widgetTheme;

    public f(WidgetTheme widgetTheme, SeparatorConfig separatorConfig, String str, h hVar, List list, Padding padding, float f2, boolean z, FacetSelectionBehaviour facetSelectionBehaviour, FacetAnimationType facetAnimationType, int i2, g gVar, WidgetTheme widgetTheme2, ViewType viewType, boolean z2) {
        str.getClass();
        facetSelectionBehaviour.getClass();
        facetAnimationType.getClass();
        viewType.getClass();
        this.widgetTheme = widgetTheme;
        this.separatorConfig = separatorConfig;
        this.id = str;
        this.vegModeFilterEntity = hVar;
        this.filterItems = list;
        this.widgetPadding = padding;
        this.itemSpacing = f2;
        this.isSingleSelection = z;
        this.facetSelectionBehaviour = facetSelectionBehaviour;
        this.facetAnimationType = facetAnimationType;
        this.horizontalFacetThreshold = i2;
        this.sellAllConfigs = gVar;
        this.facetThemeSelected = widgetTheme2;
        this.viewType = viewType;
        this.hideNavigationTabs = z2;
    }

    public static f a(f fVar, ArrayList arrayList) {
        WidgetTheme widgetTheme = fVar.widgetTheme;
        SeparatorConfig separatorConfig = fVar.separatorConfig;
        String str = fVar.id;
        h hVar = fVar.vegModeFilterEntity;
        Padding padding = fVar.widgetPadding;
        float f2 = fVar.itemSpacing;
        boolean z = fVar.isSingleSelection;
        FacetSelectionBehaviour facetSelectionBehaviour = fVar.facetSelectionBehaviour;
        FacetAnimationType facetAnimationType = fVar.facetAnimationType;
        int i2 = fVar.horizontalFacetThreshold;
        g gVar = fVar.sellAllConfigs;
        WidgetTheme widgetTheme2 = fVar.facetThemeSelected;
        ViewType viewType = fVar.viewType;
        boolean z2 = fVar.hideNavigationTabs;
        fVar.getClass();
        str.getClass();
        padding.getClass();
        facetSelectionBehaviour.getClass();
        facetAnimationType.getClass();
        viewType.getClass();
        return new f(widgetTheme, separatorConfig, str, hVar, arrayList, padding, f2, z, facetSelectionBehaviour, facetAnimationType, i2, gVar, widgetTheme2, viewType, z2);
    }

    public final FacetAnimationType b() {
        return this.facetAnimationType;
    }

    public final List c() {
        return this.filterItems;
    }

    public final boolean d() {
        return this.hideNavigationTabs;
    }

    public final int e() {
        return this.horizontalFacetThreshold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.widgetTheme, fVar.widgetTheme) && Intrinsics.e(this.separatorConfig, fVar.separatorConfig) && Intrinsics.e(this.id, fVar.id) && Intrinsics.e(this.vegModeFilterEntity, fVar.vegModeFilterEntity) && Intrinsics.e(this.filterItems, fVar.filterItems) && Intrinsics.e(this.widgetPadding, fVar.widgetPadding) && Float.compare(this.itemSpacing, fVar.itemSpacing) == 0 && this.isSingleSelection == fVar.isSingleSelection && this.facetSelectionBehaviour == fVar.facetSelectionBehaviour && this.facetAnimationType == fVar.facetAnimationType && this.horizontalFacetThreshold == fVar.horizontalFacetThreshold && Intrinsics.e(this.sellAllConfigs, fVar.sellAllConfigs) && Intrinsics.e(this.facetThemeSelected, fVar.facetThemeSelected) && this.viewType == fVar.viewType && this.hideNavigationTabs == fVar.hideNavigationTabs;
    }

    public final String f() {
        return this.id;
    }

    public final float g() {
        return this.itemSpacing;
    }

    public final g h() {
        return this.sellAllConfigs;
    }

    public final int hashCode() {
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode = (widgetTheme == null ? 0 : widgetTheme.hashCode()) * 31;
        SeparatorConfig separatorConfig = this.separatorConfig;
        int iB = w.b((iHashCode + (separatorConfig == null ? 0 : separatorConfig.hashCode())) * 31, 31, this.id);
        h hVar = this.vegModeFilterEntity;
        int iB2 = l.b(this.horizontalFacetThreshold, (this.facetAnimationType.hashCode() + ((this.facetSelectionBehaviour.hashCode() + w.c(a1.c(this.itemSpacing, (this.widgetPadding.hashCode() + l.d((iB + (hVar == null ? 0 : hVar.hashCode())) * 31, 31, this.filterItems)) * 31, 31), 31, this.isSingleSelection)) * 31)) * 31, 31);
        g gVar = this.sellAllConfigs;
        int iHashCode2 = (iB2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        WidgetTheme widgetTheme2 = this.facetThemeSelected;
        return Boolean.hashCode(this.hideNavigationTabs) + ((this.viewType.hashCode() + ((iHashCode2 + (widgetTheme2 != null ? widgetTheme2.hashCode() : 0)) * 31)) * 31);
    }

    public final SeparatorConfig i() {
        return this.separatorConfig;
    }

    public final h j() {
        return this.vegModeFilterEntity;
    }

    public final ViewType k() {
        return this.viewType;
    }

    public final Padding l() {
        return this.widgetPadding;
    }

    public final WidgetTheme m() {
        return this.widgetTheme;
    }

    public final boolean n() {
        return this.isSingleSelection;
    }

    public final String toString() {
        WidgetTheme widgetTheme = this.widgetTheme;
        SeparatorConfig separatorConfig = this.separatorConfig;
        String str = this.id;
        h hVar = this.vegModeFilterEntity;
        List<e> list = this.filterItems;
        Padding padding = this.widgetPadding;
        float f2 = this.itemSpacing;
        boolean z = this.isSingleSelection;
        FacetSelectionBehaviour facetSelectionBehaviour = this.facetSelectionBehaviour;
        FacetAnimationType facetAnimationType = this.facetAnimationType;
        int i2 = this.horizontalFacetThreshold;
        g gVar = this.sellAllConfigs;
        WidgetTheme widgetTheme2 = this.facetThemeSelected;
        ViewType viewType = this.viewType;
        boolean z2 = this.hideNavigationTabs;
        StringBuilder sb = new StringBuilder("PrimaryWidgetItem(widgetTheme=");
        sb.append(widgetTheme);
        sb.append(", separatorConfig=");
        sb.append(separatorConfig);
        sb.append(", id=");
        sb.append(str);
        sb.append(", vegModeFilterEntity=");
        sb.append(hVar);
        sb.append(", filterItems=");
        sb.append(list);
        sb.append(", widgetPadding=");
        sb.append(padding);
        sb.append(", itemSpacing=");
        k.z(sb, f2, ", isSingleSelection=", z, ", facetSelectionBehaviour=");
        sb.append(facetSelectionBehaviour);
        sb.append(", facetAnimationType=");
        sb.append(facetAnimationType);
        sb.append(", horizontalFacetThreshold=");
        sb.append(i2);
        sb.append(", sellAllConfigs=");
        sb.append(gVar);
        sb.append(", facetThemeSelected=");
        sb.append(widgetTheme2);
        sb.append(", viewType=");
        sb.append(viewType);
        sb.append(", hideNavigationTabs=");
        return w.q(sb, z2, ")");
    }
}
