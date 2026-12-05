package in.swiggy.android.tejas.im.featuredproducts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final in.swiggy.android.tejas.commons.gradient.b background;
    private final String itemType;
    private final String loaderTextColor;
    private final String shimmerColor;
    private final String subTextColor;
    private final in.swiggy.android.tejas.commons.gradient.b textBackground;
    private final String textColor;

    public a(String str, String str2, String str3, String str4, in.swiggy.android.tejas.commons.gradient.b bVar, in.swiggy.android.tejas.commons.gradient.b bVar2, String str5) {
        this.textColor = str;
        this.subTextColor = str2;
        this.shimmerColor = str3;
        this.loaderTextColor = str4;
        this.background = bVar;
        this.textBackground = bVar2;
        this.itemType = str5;
    }

    public final in.swiggy.android.tejas.commons.gradient.b a() {
        return this.background;
    }

    public final String b() {
        return this.itemType;
    }

    public final String c() {
        return this.subTextColor;
    }

    public final in.swiggy.android.tejas.commons.gradient.b d() {
        return this.textBackground;
    }

    public final String e() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.textColor, aVar.textColor) && Intrinsics.e(this.subTextColor, aVar.subTextColor) && Intrinsics.e(this.shimmerColor, aVar.shimmerColor) && Intrinsics.e(this.loaderTextColor, aVar.loaderTextColor) && Intrinsics.e(this.background, aVar.background) && Intrinsics.e(this.textBackground, aVar.textBackground) && Intrinsics.e(this.itemType, aVar.itemType);
    }

    public final int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTextColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shimmerColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loaderTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.background;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.textBackground;
        int iHashCode6 = (iHashCode5 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        String str5 = this.itemType;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.textColor;
        String str2 = this.subTextColor;
        String str3 = this.shimmerColor;
        String str4 = this.loaderTextColor;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.background;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.textBackground;
        String str5 = this.itemType;
        StringBuilder sbW = w.w("FeaturedProductsCardStyling(textColor=", str, ", subTextColor=", str2, ", shimmerColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", loaderTextColor=", str4, ", background=");
        sbW.append(bVar);
        sbW.append(", textBackground=");
        sbW.append(bVar2);
        sbW.append(", itemType=");
        return l.v(sbW, str5, ")");
    }
}
