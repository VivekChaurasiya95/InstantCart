package in.swiggy.android.tejas.im.itemscard.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final AnalyticsData analyticsData;
    private final CTA cta;
    private final boolean isSelected;
    private final String selectedBackgroundColor;
    private final String selectedBorderColor;
    private final String selectedImage;
    private final String selectedTextColor;

    @NotNull
    private final String title;
    private final String unselectedBackgroundColor;
    private final String unselectedBorderColor;
    private final String unselectedImage;
    private final String unselectedTextColor;

    public c(String str, CTA cta, AnalyticsData analyticsData, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        this.title = str;
        this.cta = cta;
        this.analyticsData = analyticsData;
        this.isSelected = z;
        this.selectedBackgroundColor = str2;
        this.unselectedBackgroundColor = str3;
        this.selectedTextColor = str4;
        this.unselectedTextColor = str5;
        this.selectedBorderColor = str6;
        this.unselectedBorderColor = str7;
        this.selectedImage = str8;
        this.unselectedImage = str9;
    }

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.selectedBackgroundColor;
    }

    public final String c() {
        return this.selectedBorderColor;
    }

    public final String d() {
        return this.selectedImage;
    }

    public final String e() {
        return this.selectedTextColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.cta, cVar.cta) && Intrinsics.e(this.analyticsData, cVar.analyticsData) && this.isSelected == cVar.isSelected && Intrinsics.e(this.selectedBackgroundColor, cVar.selectedBackgroundColor) && Intrinsics.e(this.unselectedBackgroundColor, cVar.unselectedBackgroundColor) && Intrinsics.e(this.selectedTextColor, cVar.selectedTextColor) && Intrinsics.e(this.unselectedTextColor, cVar.unselectedTextColor) && Intrinsics.e(this.selectedBorderColor, cVar.selectedBorderColor) && Intrinsics.e(this.unselectedBorderColor, cVar.unselectedBorderColor) && Intrinsics.e(this.selectedImage, cVar.selectedImage) && Intrinsics.e(this.unselectedImage, cVar.unselectedImage);
    }

    public final String f() {
        return this.title;
    }

    public final String g() {
        return this.unselectedBackgroundColor;
    }

    public final String h() {
        return this.unselectedBorderColor;
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iC = w.c((iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.isSelected);
        String str = this.selectedBackgroundColor;
        int iHashCode3 = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.unselectedBackgroundColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedTextColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unselectedTextColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectedBorderColor;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.unselectedBorderColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.selectedImage;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.unselectedImage;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String i() {
        return this.unselectedImage;
    }

    public final String j() {
        return this.unselectedTextColor;
    }

    public final boolean k() {
        return this.isSelected;
    }

    public final String toString() {
        String str = this.title;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        boolean z = this.isSelected;
        String str2 = this.selectedBackgroundColor;
        String str3 = this.unselectedBackgroundColor;
        String str4 = this.selectedTextColor;
        String str5 = this.unselectedTextColor;
        String str6 = this.selectedBorderColor;
        String str7 = this.unselectedBorderColor;
        String str8 = this.selectedImage;
        String str9 = this.unselectedImage;
        StringBuilder sb = new StringBuilder("ItemsCollectionTabUiData(title=");
        sb.append(str);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", selectedBackgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str2, ", unselectedBackgroundColor=", str3, ", selectedTextColor=");
        androidx.compose.ui.unit.a.z(sb, str4, ", unselectedTextColor=", str5, ", selectedBorderColor=");
        androidx.compose.ui.unit.a.z(sb, str6, ", unselectedBorderColor=", str7, ", selectedImage=");
        return l.w(sb, str8, ", unselectedImage=", str9, ")");
    }
}
