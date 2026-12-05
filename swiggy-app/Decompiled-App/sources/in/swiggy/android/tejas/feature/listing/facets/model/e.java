package in.swiggy.android.tejas.feature.listing.facets.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final boolean canUserSearch;
    private final String defaultSelection;

    @NotNull
    private final MultiLevelFacetType facetType;

    @NotNull
    private final List<d> facets;
    private final boolean filterAnimate;
    private final g filterToolTip;
    private final String highlightColor;
    private final String icon;

    @NotNull
    private final String id;

    @NotNull
    private final String label;
    private final String lottieUrl;
    private final boolean openFilter;
    private final l range;
    private final int ranking;
    private final String selectedIcon;
    private final String selectedTextColor;

    @NotNull
    private final FacetSelectionType selectionType;
    private final String shadowColor;
    private final String subLabel;
    private final String toolTipText;
    private final String unselectedTextColor;

    @NotNull
    private final FacetViewType viewType;

    public e(String str, List list, FacetSelectionType facetSelectionType, String str2, FacetViewType facetViewType, boolean z, boolean z2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z3, String str11, String str12, MultiLevelFacetType multiLevelFacetType, l lVar, g gVar, int i2) {
        str.getClass();
        list.getClass();
        facetSelectionType.getClass();
        str2.getClass();
        facetViewType.getClass();
        multiLevelFacetType.getClass();
        this.id = str;
        this.facets = list;
        this.selectionType = facetSelectionType;
        this.label = str2;
        this.viewType = facetViewType;
        this.canUserSearch = z;
        this.openFilter = z2;
        this.subLabel = str3;
        this.icon = str4;
        this.selectedIcon = str5;
        this.toolTipText = str6;
        this.defaultSelection = str7;
        this.lottieUrl = str8;
        this.shadowColor = str9;
        this.highlightColor = str10;
        this.filterAnimate = z3;
        this.selectedTextColor = str11;
        this.unselectedTextColor = str12;
        this.facetType = multiLevelFacetType;
        this.range = lVar;
        this.filterToolTip = gVar;
        this.ranking = i2;
    }

    public static e a(e eVar, ArrayList arrayList, l lVar, int i2) {
        String str = eVar.id;
        List<d> list = (i2 & 2) != 0 ? eVar.facets : arrayList;
        FacetSelectionType facetSelectionType = eVar.selectionType;
        String str2 = eVar.label;
        FacetViewType facetViewType = eVar.viewType;
        boolean z = eVar.canUserSearch;
        boolean z2 = eVar.openFilter;
        String str3 = eVar.subLabel;
        String str4 = eVar.icon;
        String str5 = eVar.selectedIcon;
        String str6 = eVar.toolTipText;
        String str7 = eVar.defaultSelection;
        String str8 = eVar.lottieUrl;
        String str9 = eVar.shadowColor;
        String str10 = eVar.highlightColor;
        boolean z3 = eVar.filterAnimate;
        String str11 = eVar.selectedTextColor;
        String str12 = eVar.unselectedTextColor;
        MultiLevelFacetType multiLevelFacetType = eVar.facetType;
        l lVar2 = (i2 & 524288) != 0 ? eVar.range : lVar;
        g gVar = eVar.filterToolTip;
        int i3 = eVar.ranking;
        str.getClass();
        list.getClass();
        facetSelectionType.getClass();
        str2.getClass();
        facetViewType.getClass();
        multiLevelFacetType.getClass();
        return new e(str, list, facetSelectionType, str2, facetViewType, z, z2, str3, str4, str5, str6, str7, str8, str9, str10, z3, str11, str12, multiLevelFacetType, lVar2, gVar, i3);
    }

    public final boolean b() {
        return this.canUserSearch;
    }

    public final String c() {
        return this.defaultSelection;
    }

    public final MultiLevelFacetType d() {
        return this.facetType;
    }

    public final List e() {
        return this.facets;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.id, eVar.id) && Intrinsics.e(this.facets, eVar.facets) && this.selectionType == eVar.selectionType && Intrinsics.e(this.label, eVar.label) && this.viewType == eVar.viewType && this.canUserSearch == eVar.canUserSearch && this.openFilter == eVar.openFilter && Intrinsics.e(this.subLabel, eVar.subLabel) && Intrinsics.e(this.icon, eVar.icon) && Intrinsics.e(this.selectedIcon, eVar.selectedIcon) && Intrinsics.e(this.toolTipText, eVar.toolTipText) && Intrinsics.e(this.defaultSelection, eVar.defaultSelection) && Intrinsics.e(this.lottieUrl, eVar.lottieUrl) && Intrinsics.e(this.shadowColor, eVar.shadowColor) && Intrinsics.e(this.highlightColor, eVar.highlightColor) && this.filterAnimate == eVar.filterAnimate && Intrinsics.e(this.selectedTextColor, eVar.selectedTextColor) && Intrinsics.e(this.unselectedTextColor, eVar.unselectedTextColor) && this.facetType == eVar.facetType && Intrinsics.e(this.range, eVar.range) && Intrinsics.e(this.filterToolTip, eVar.filterToolTip) && this.ranking == eVar.ranking;
    }

    public final boolean f() {
        return this.filterAnimate;
    }

    public final g g() {
        return this.filterToolTip;
    }

    public final String h() {
        return this.highlightColor;
    }

    public final int hashCode() {
        int iC = w.c(w.c((this.viewType.hashCode() + w.b((this.selectionType.hashCode() + androidx.camera.camera2.internal.l.d(this.id.hashCode() * 31, 31, this.facets)) * 31, 31, this.label)) * 31, 31, this.canUserSearch), 31, this.openFilter);
        String str = this.subLabel;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.toolTipText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.defaultSelection;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lottieUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shadowColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.highlightColor;
        int iC2 = w.c((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.filterAnimate);
        String str9 = this.selectedTextColor;
        int iHashCode8 = (iC2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.unselectedTextColor;
        int iHashCode9 = (this.facetType.hashCode() + ((iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31)) * 31;
        l lVar = this.range;
        int iHashCode10 = (iHashCode9 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        g gVar = this.filterToolTip;
        return Integer.hashCode(this.ranking) + ((iHashCode10 + (gVar != null ? gVar.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.icon;
    }

    public final String j() {
        return this.id;
    }

    public final String k() {
        return this.label;
    }

    public final String l() {
        return this.lottieUrl;
    }

    public final boolean m() {
        return this.openFilter;
    }

    public final l n() {
        return this.range;
    }

    public final int o() {
        return this.ranking;
    }

    public final String p() {
        return this.selectedIcon;
    }

    public final String q() {
        return this.selectedTextColor;
    }

    public final FacetSelectionType r() {
        return this.selectionType;
    }

    public final String s() {
        return this.shadowColor;
    }

    public final String t() {
        return this.subLabel;
    }

    public final String toString() {
        String str = this.id;
        List<d> list = this.facets;
        FacetSelectionType facetSelectionType = this.selectionType;
        String str2 = this.label;
        FacetViewType facetViewType = this.viewType;
        boolean z = this.canUserSearch;
        boolean z2 = this.openFilter;
        String str3 = this.subLabel;
        String str4 = this.icon;
        String str5 = this.selectedIcon;
        String str6 = this.toolTipText;
        String str7 = this.defaultSelection;
        String str8 = this.lottieUrl;
        String str9 = this.shadowColor;
        String str10 = this.highlightColor;
        boolean z3 = this.filterAnimate;
        String str11 = this.selectedTextColor;
        String str12 = this.unselectedTextColor;
        MultiLevelFacetType multiLevelFacetType = this.facetType;
        l lVar = this.range;
        g gVar = this.filterToolTip;
        int i2 = this.ranking;
        StringBuilder sbQ = a1.q("FacetGroup(id=", str, ", facets=", list, ", selectionType=");
        sbQ.append(facetSelectionType);
        sbQ.append(", label=");
        sbQ.append(str2);
        sbQ.append(", viewType=");
        sbQ.append(facetViewType);
        sbQ.append(", canUserSearch=");
        sbQ.append(z);
        sbQ.append(", openFilter=");
        androidx.compose.ui.unit.a.B(sbQ, z2, ", subLabel=", str3, ", icon=");
        androidx.compose.ui.unit.a.z(sbQ, str4, ", selectedIcon=", str5, ", toolTipText=");
        androidx.compose.ui.unit.a.z(sbQ, str6, ", defaultSelection=", str7, ", lottieUrl=");
        androidx.compose.ui.unit.a.z(sbQ, str8, ", shadowColor=", str9, ", highlightColor=");
        androidx.compose.ui.unit.a.A(sbQ, str10, ", filterAnimate=", z3, ", selectedTextColor=");
        androidx.compose.ui.unit.a.z(sbQ, str11, ", unselectedTextColor=", str12, ", facetType=");
        sbQ.append(multiLevelFacetType);
        sbQ.append(", range=");
        sbQ.append(lVar);
        sbQ.append(", filterToolTip=");
        sbQ.append(gVar);
        sbQ.append(", ranking=");
        sbQ.append(i2);
        sbQ.append(")");
        return sbQ.toString();
    }

    public final String u() {
        return this.toolTipText;
    }

    public final String v() {
        return this.unselectedTextColor;
    }

    public final FacetViewType w() {
        return this.viewType;
    }
}
