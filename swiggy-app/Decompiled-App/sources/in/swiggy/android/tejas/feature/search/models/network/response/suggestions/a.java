package in.swiggy.android.tejas.feature.search.models.network.response.suggestions;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String type = null;
    private final String text = null;
    private final String highlightedText = null;
    private final String metaData = null;
    private final String tagToDisplay = null;
    private final String tagToDisplayColor = null;
    private final String category = null;
    private final String categoryColor = null;
    private final String subCategory = null;
    private final String subCategoryColor = null;
    private final String cloudinaryId = null;
    private final c.b communication = null;
    private final c.C0122c orderability = null;
    private final boolean disabled = false;
    private CTA cta = null;

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.metaData;
    }

    public final String c() {
        return this.tagToDisplay;
    }

    public final String d() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.type, aVar.type) && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.highlightedText, aVar.highlightedText) && Intrinsics.e(this.metaData, aVar.metaData) && Intrinsics.e(this.tagToDisplay, aVar.tagToDisplay) && Intrinsics.e(this.tagToDisplayColor, aVar.tagToDisplayColor) && Intrinsics.e(this.category, aVar.category) && Intrinsics.e(this.categoryColor, aVar.categoryColor) && Intrinsics.e(this.subCategory, aVar.subCategory) && Intrinsics.e(this.subCategoryColor, aVar.subCategoryColor) && Intrinsics.e(this.cloudinaryId, aVar.cloudinaryId) && Intrinsics.e(this.communication, aVar.communication) && Intrinsics.e(this.orderability, aVar.orderability) && this.disabled == aVar.disabled && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.highlightedText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metaData;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagToDisplay;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tagToDisplayColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.category;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.categoryColor;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subCategory;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.subCategoryColor;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cloudinaryId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        c.b bVar = this.communication;
        int iHashCode12 = (iHashCode11 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        c.C0122c c0122c = this.orderability;
        int iC = w.c((iHashCode12 + (c0122c == null ? 0 : c0122c.hashCode())) * 31, 31, this.disabled);
        CTA cta = this.cta;
        return iC + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.text;
        String str3 = this.highlightedText;
        String str4 = this.metaData;
        String str5 = this.tagToDisplay;
        String str6 = this.tagToDisplayColor;
        String str7 = this.category;
        String str8 = this.categoryColor;
        String str9 = this.subCategory;
        String str10 = this.subCategoryColor;
        String str11 = this.cloudinaryId;
        c.b bVar = this.communication;
        c.C0122c c0122c = this.orderability;
        boolean z = this.disabled;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("SearchSuggestion(type=", str, ", text=", str2, ", highlightedText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", metaData=", str4, ", tagToDisplay=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", tagToDisplayColor=", str6, ", category=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", categoryColor=", str8, ", subCategory=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", subCategoryColor=", str10, ", cloudinaryId=");
        sbW.append(str11);
        sbW.append(", communication=");
        sbW.append(bVar);
        sbW.append(", orderability=");
        sbW.append(c0122c);
        sbW.append(", disabled=");
        sbW.append(z);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
