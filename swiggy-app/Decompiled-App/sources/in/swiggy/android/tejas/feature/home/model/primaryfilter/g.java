package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final FacetBehaviour facetBehaviour;

    @NotNull
    private final c halfCardDetails;

    @NotNull
    private final String id;

    @NotNull
    private final String label;
    private final MediaItem mediaDetails;

    @NotNull
    private final String tabBackgroundColor;

    @NotNull
    private final String tabTextColour;

    @NotNull
    private final String unselectedTabTextColour;

    public g(String str, String str2, MediaItem mediaItem, FacetBehaviour facetBehaviour, String str3, String str4, c cVar, String str5) {
        str.getClass();
        str2.getClass();
        facetBehaviour.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.label = str;
        this.id = str2;
        this.mediaDetails = mediaItem;
        this.facetBehaviour = facetBehaviour;
        this.tabTextColour = str3;
        this.tabBackgroundColor = str4;
        this.halfCardDetails = cVar;
        this.unselectedTabTextColour = str5;
    }

    public final c a() {
        return this.halfCardDetails;
    }

    public final String b() {
        return this.id;
    }

    public final String c() {
        return this.label;
    }

    public final MediaItem d() {
        return this.mediaDetails;
    }

    public final String e() {
        return this.tabBackgroundColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.label, gVar.label) && Intrinsics.e(this.id, gVar.id) && Intrinsics.e(this.mediaDetails, gVar.mediaDetails) && this.facetBehaviour == gVar.facetBehaviour && Intrinsics.e(this.tabTextColour, gVar.tabTextColour) && Intrinsics.e(this.tabBackgroundColor, gVar.tabBackgroundColor) && Intrinsics.e(this.halfCardDetails, gVar.halfCardDetails) && Intrinsics.e(this.unselectedTabTextColour, gVar.unselectedTabTextColour);
    }

    public final String f() {
        return this.tabTextColour;
    }

    public final String g() {
        return this.unselectedTabTextColour;
    }

    public final int hashCode() {
        int iB = w.b(this.label.hashCode() * 31, 31, this.id);
        MediaItem mediaItem = this.mediaDetails;
        return this.unselectedTabTextColour.hashCode() + ((this.halfCardDetails.hashCode() + w.b(w.b((this.facetBehaviour.hashCode() + ((iB + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31)) * 31, 31, this.tabTextColour), 31, this.tabBackgroundColor)) * 31);
    }

    public final String toString() {
        String str = this.label;
        String str2 = this.id;
        MediaItem mediaItem = this.mediaDetails;
        FacetBehaviour facetBehaviour = this.facetBehaviour;
        String str3 = this.tabTextColour;
        String str4 = this.tabBackgroundColor;
        c cVar = this.halfCardDetails;
        String str5 = this.unselectedTabTextColour;
        StringBuilder sbW = w.w("SeeAllFacetConfigs(label=", str, ", id=", str2, ", mediaDetails=");
        sbW.append(mediaItem);
        sbW.append(", facetBehaviour=");
        sbW.append(facetBehaviour);
        sbW.append(", tabTextColour=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", tabBackgroundColor=", str4, ", halfCardDetails=");
        sbW.append(cVar);
        sbW.append(", unselectedTabTextColour=");
        sbW.append(str5);
        sbW.append(")");
        return sbW.toString();
    }
}
