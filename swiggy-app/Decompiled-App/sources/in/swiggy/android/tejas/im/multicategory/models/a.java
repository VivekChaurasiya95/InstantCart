package in.swiggy.android.tejas.im.multicategory.models;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String imageId;
    private final Float imageOverlap;
    private final ItemStyle itemStyle;
    private final String name;
    private final String secondaryImageId;
    private final String subtitle;
    private final String title;

    public a(String str, String str2, String str3, String str4, String str5, ItemStyle itemStyle, Float f2) {
        this.name = str;
        this.title = str2;
        this.subtitle = str3;
        this.imageId = str4;
        this.secondaryImageId = str5;
        this.itemStyle = itemStyle;
        this.imageOverlap = f2;
    }

    public final String a() {
        return this.imageId;
    }

    public final Float b() {
        return this.imageOverlap;
    }

    public final ItemStyle c() {
        return this.itemStyle;
    }

    public final String d() {
        return this.secondaryImageId;
    }

    public final String e() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.name, aVar.name) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.secondaryImageId, aVar.secondaryImageId) && Intrinsics.e(this.itemStyle, aVar.itemStyle) && Intrinsics.e(this.imageOverlap, aVar.imageOverlap);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryImageId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode6 = (iHashCode5 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        Float f2 = this.imageOverlap;
        return iHashCode6 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.imageId;
        String str5 = this.secondaryImageId;
        ItemStyle itemStyle = this.itemStyle;
        Float f2 = this.imageOverlap;
        StringBuilder sbW = w.w("CategoryInfo(name=", str, ", title=", str2, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", secondaryImageId=");
        sbW.append(str5);
        sbW.append(", itemStyle=");
        sbW.append(itemStyle);
        sbW.append(", imageOverlap=");
        sbW.append(f2);
        sbW.append(")");
        return sbW.toString();
    }

    public a() {
        this(null, null, null, null, null, null, null);
    }
}
