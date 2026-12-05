package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String cta;
    private final boolean defaultFacet;

    @NotNull
    private final FacetBehaviour facetBehaviour;

    @NotNull
    private final FacetSelectionBehaviour facetSelectionBehaviour;
    private final in.swiggy.android.tejas.commons.gradient.b gradient;

    @NotNull
    private final String id;
    private boolean isSelected;
    private final MediaItem mediaItem;
    private final String operator;

    @NotNull
    private final String query;
    private final in.swiggy.android.tejas.commons.gradient.b strokeGradient;

    @NotNull
    private final String tabBackgroundColor;

    @NotNull
    private final String tabStrokeColor;

    @NotNull
    private final String tabTextColour;
    private final PrimaryFacetTextInfoTag textInfoTag;

    @NotNull
    private final String title;

    @NotNull
    private final String unSelectedTabTextColor;

    public e(String str, String str2, String str3, boolean z, MediaItem mediaItem, FacetBehaviour facetBehaviour, String str4, FacetSelectionBehaviour facetSelectionBehaviour, boolean z2, String str5, String str6, String str7, String str8, in.swiggy.android.tejas.commons.gradient.b bVar, in.swiggy.android.tejas.commons.gradient.b bVar2, PrimaryFacetTextInfoTag primaryFacetTextInfoTag, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        facetBehaviour.getClass();
        facetSelectionBehaviour.getClass();
        androidx.compose.ui.unit.a.D(str5, str6, str7, str8);
        this.id = str;
        this.title = str2;
        this.query = str3;
        this.isSelected = z;
        this.mediaItem = mediaItem;
        this.facetBehaviour = facetBehaviour;
        this.cta = str4;
        this.facetSelectionBehaviour = facetSelectionBehaviour;
        this.defaultFacet = z2;
        this.tabTextColour = str5;
        this.tabBackgroundColor = str6;
        this.tabStrokeColor = str7;
        this.unSelectedTabTextColor = str8;
        this.gradient = bVar;
        this.strokeGradient = bVar2;
        this.textInfoTag = primaryFacetTextInfoTag;
        this.operator = str9;
    }

    public static e a(e eVar, boolean z) {
        String str = eVar.id;
        String str2 = eVar.title;
        String str3 = eVar.query;
        MediaItem mediaItem = eVar.mediaItem;
        FacetBehaviour facetBehaviour = eVar.facetBehaviour;
        String str4 = eVar.cta;
        FacetSelectionBehaviour facetSelectionBehaviour = eVar.facetSelectionBehaviour;
        boolean z2 = eVar.defaultFacet;
        String str5 = eVar.tabTextColour;
        String str6 = eVar.tabBackgroundColor;
        String str7 = eVar.tabStrokeColor;
        String str8 = eVar.unSelectedTabTextColor;
        in.swiggy.android.tejas.commons.gradient.b bVar = eVar.gradient;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = eVar.strokeGradient;
        PrimaryFacetTextInfoTag primaryFacetTextInfoTag = eVar.textInfoTag;
        String str9 = eVar.operator;
        str.getClass();
        str2.getClass();
        str3.getClass();
        facetBehaviour.getClass();
        str4.getClass();
        facetSelectionBehaviour.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        return new e(str, str2, str3, z, mediaItem, facetBehaviour, str4, facetSelectionBehaviour, z2, str5, str6, str7, str8, bVar, bVar2, primaryFacetTextInfoTag, str9);
    }

    public final String b() {
        return this.cta;
    }

    public final boolean c() {
        return this.defaultFacet;
    }

    public final FacetBehaviour d() {
        return this.facetBehaviour;
    }

    public final FacetSelectionBehaviour e() {
        return this.facetSelectionBehaviour;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.id, eVar.id) && Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.query, eVar.query) && this.isSelected == eVar.isSelected && Intrinsics.e(this.mediaItem, eVar.mediaItem) && this.facetBehaviour == eVar.facetBehaviour && Intrinsics.e(this.cta, eVar.cta) && this.facetSelectionBehaviour == eVar.facetSelectionBehaviour && this.defaultFacet == eVar.defaultFacet && Intrinsics.e(this.tabTextColour, eVar.tabTextColour) && Intrinsics.e(this.tabBackgroundColor, eVar.tabBackgroundColor) && Intrinsics.e(this.tabStrokeColor, eVar.tabStrokeColor) && Intrinsics.e(this.unSelectedTabTextColor, eVar.unSelectedTabTextColor) && Intrinsics.e(this.gradient, eVar.gradient) && Intrinsics.e(this.strokeGradient, eVar.strokeGradient) && Intrinsics.e(this.textInfoTag, eVar.textInfoTag) && Intrinsics.e(this.operator, eVar.operator);
    }

    public final in.swiggy.android.tejas.commons.gradient.b f() {
        return this.gradient;
    }

    public final String g() {
        return this.id;
    }

    public final MediaItem h() {
        return this.mediaItem;
    }

    public final int hashCode() {
        int iC = w.c(w.b(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.query), 31, this.isSelected);
        MediaItem mediaItem = this.mediaItem;
        int iB = w.b(w.b(w.b(w.b(w.c((this.facetSelectionBehaviour.hashCode() + w.b((this.facetBehaviour.hashCode() + ((iC + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31)) * 31, 31, this.cta)) * 31, 31, this.defaultFacet), 31, this.tabTextColour), 31, this.tabBackgroundColor), 31, this.tabStrokeColor), 31, this.unSelectedTabTextColor);
        in.swiggy.android.tejas.commons.gradient.b bVar = this.gradient;
        int iHashCode = (iB + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.strokeGradient;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        PrimaryFacetTextInfoTag primaryFacetTextInfoTag = this.textInfoTag;
        int iHashCode3 = (iHashCode2 + (primaryFacetTextInfoTag == null ? 0 : primaryFacetTextInfoTag.hashCode())) * 31;
        String str = this.operator;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String i() {
        return this.operator;
    }

    public final String j() {
        return this.query;
    }

    public final in.swiggy.android.tejas.commons.gradient.b k() {
        return this.strokeGradient;
    }

    public final String l() {
        return this.tabTextColour;
    }

    public final PrimaryFacetTextInfoTag m() {
        return this.textInfoTag;
    }

    public final String n() {
        return this.title;
    }

    public final String o() {
        return this.unSelectedTabTextColor;
    }

    public final boolean p() {
        return this.isSelected;
    }

    public final void q(boolean z) {
        this.isSelected = z;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.query;
        boolean z = this.isSelected;
        MediaItem mediaItem = this.mediaItem;
        FacetBehaviour facetBehaviour = this.facetBehaviour;
        String str4 = this.cta;
        FacetSelectionBehaviour facetSelectionBehaviour = this.facetSelectionBehaviour;
        boolean z2 = this.defaultFacet;
        String str5 = this.tabTextColour;
        String str6 = this.tabBackgroundColor;
        String str7 = this.tabStrokeColor;
        String str8 = this.unSelectedTabTextColor;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.gradient;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.strokeGradient;
        PrimaryFacetTextInfoTag primaryFacetTextInfoTag = this.textInfoTag;
        String str9 = this.operator;
        StringBuilder sbW = w.w("PrimaryFilterItem(id=", str, ", title=", str2, ", query=");
        androidx.compose.ui.unit.a.A(sbW, str3, ", isSelected=", z, ", mediaItem=");
        sbW.append(mediaItem);
        sbW.append(", facetBehaviour=");
        sbW.append(facetBehaviour);
        sbW.append(", cta=");
        sbW.append(str4);
        sbW.append(", facetSelectionBehaviour=");
        sbW.append(facetSelectionBehaviour);
        sbW.append(", defaultFacet=");
        androidx.compose.ui.unit.a.B(sbW, z2, ", tabTextColour=", str5, ", tabBackgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", tabStrokeColor=", str7, ", unSelectedTabTextColor=");
        sbW.append(str8);
        sbW.append(", gradient=");
        sbW.append(bVar);
        sbW.append(", strokeGradient=");
        sbW.append(bVar2);
        sbW.append(", textInfoTag=");
        sbW.append(primaryFacetTextInfoTag);
        sbW.append(", operator=");
        return l.v(sbW, str9, ")");
    }

    public /* synthetic */ e(String str, String str2, MediaItem mediaItem, FacetBehaviour facetBehaviour, FacetSelectionBehaviour facetSelectionBehaviour, String str3, String str4, String str5) {
        this(str, str2, "", false, mediaItem, facetBehaviour, "", facetSelectionBehaviour, false, str3, str4, "", str5, null, null, null, null);
    }
}
