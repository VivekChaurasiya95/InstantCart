package in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OfferType f82790a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f82791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f82793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f82794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f82795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f82796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f82797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f82798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f82799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f82800l;

    public b(OfferType offerType, String str, e eVar, String str2, TextColor textColor, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor2, TextColor textColor3, String str3, String str4, TextColor textColor4, int i2) {
        textColor4 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : textColor4;
        offerType.getClass();
        this.f82790a = offerType;
        this.b = str;
        this.f82791c = eVar;
        this.f82792d = str2;
        this.f82793e = textColor;
        this.f82794f = textStyleV2;
        this.f82795g = textStyleV3;
        this.f82796h = textColor2;
        this.f82797i = textColor3;
        this.f82798j = str3;
        this.f82799k = str4;
        this.f82800l = textColor4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82790a == bVar.f82790a && this.b.equals(bVar.b) && Intrinsics.e(this.f82791c, bVar.f82791c) && Intrinsics.e(this.f82792d, bVar.f82792d) && this.f82793e == bVar.f82793e && this.f82794f == bVar.f82794f && this.f82795g == bVar.f82795g && this.f82796h == bVar.f82796h && this.f82797i == bVar.f82797i && Intrinsics.e(this.f82798j, bVar.f82798j) && Intrinsics.e(this.f82799k, bVar.f82799k) && this.f82800l == bVar.f82800l;
    }

    public final int hashCode() {
        int iB = w.b(this.f82790a.hashCode() * 31, 31, this.b);
        e eVar = this.f82791c;
        int iHashCode = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str = this.f82792d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor = this.f82793e;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82794f;
        int iHashCode4 = (iHashCode3 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f82795g;
        int iHashCode5 = (iHashCode4 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        TextColor textColor2 = this.f82796h;
        int iHashCode6 = (iHashCode5 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        TextColor textColor3 = this.f82797i;
        int iHashCode7 = (iHashCode6 + (textColor3 == null ? 0 : textColor3.hashCode())) * 31;
        String str2 = this.f82798j;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82799k;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextColor textColor4 = this.f82800l;
        return (iHashCode9 + (textColor4 != null ? textColor4.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutRestaurantOfferModel(offerType=");
        sb.append(this.f82790a);
        sb.append(", primaryText=");
        sb.append(this.b);
        sb.append(", primaryBadge=");
        sb.append(this.f82791c);
        sb.append(", secondaryText=");
        sb.append(this.f82792d);
        sb.append(", secondaryTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f82793e, this.f82794f, ", secondaryTextStyle=", ", textStyle=", sb);
        j4.s(this.f82796h, this.f82795g, ", textColour=", ", offerBGColor=", sb);
        sb.append(this.f82797i);
        sb.append(", specialOfferText=");
        sb.append(this.f82798j);
        sb.append(", offerLogoImage=");
        sb.append(this.f82799k);
        sb.append(", offerTextColor=");
        sb.append(this.f82800l);
        sb.append(", icon=null)");
        return sb.toString();
    }
}
