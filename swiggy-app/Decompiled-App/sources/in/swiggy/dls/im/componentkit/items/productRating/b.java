package in.swiggy.dls.im.componentkit.items.productRating;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f83962a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f83964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f83965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f83966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f83967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f83968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f83969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f83970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f83971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f83972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f83973m;
    public final boolean n;

    public /* synthetic */ b(float f2, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, a aVar, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, Integer num2, Integer num3, int i2) {
        this(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str, textColor, textColor2, textColor3, aVar, num, textStyleV2, textStyleV3, (i2 & 1024) != 0 ? null : num2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : num3, in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f83962a, bVar.f83962a) == 0 && Float.compare(this.b, bVar.b) == 0 && Intrinsics.e(this.f83963c, bVar.f83963c) && this.f83964d == bVar.f83964d && this.f83965e == bVar.f83965e && this.f83966f == bVar.f83966f && Intrinsics.e(this.f83967g, bVar.f83967g) && Intrinsics.e(this.f83968h, bVar.f83968h) && this.f83969i == bVar.f83969i && this.f83970j == bVar.f83970j && Intrinsics.e(this.f83971k, bVar.f83971k) && Intrinsics.e(this.f83972l, bVar.f83972l) && this.f83973m == bVar.f83973m && this.n == bVar.n;
    }

    public final int hashCode() {
        int iC = a1.c(this.b, Float.hashCode(this.f83962a) * 31, 31);
        String str = this.f83963c;
        int iC2 = x0.c(this.f83966f, x0.c(this.f83965e, x0.c(this.f83964d, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        a aVar = this.f83967g;
        int iHashCode = (iC2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Integer num = this.f83968h;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f83969i;
        int iHashCode3 = (iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f83970j;
        int iHashCode4 = (iHashCode3 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        Integer num2 = this.f83971k;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f83972l;
        return Boolean.hashCode(this.n) + l.b(this.f83973m, (iHashCode5 + (num3 != null ? num3.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("ProductRatingDataModel(ratingValue=", this.f83962a, ", fallbackRatingValue=", this.b, ", ratingCount=");
        o6.y(sbT, this.f83963c, ", ratingIconColor=", this.f83964d, ", ratingTextColor=");
        x0.B(sbT, this.f83965e, ", ratingCountTextColor=", this.f83966f, ", backgroundGradient=");
        sbT.append(this.f83967g);
        sbT.append(", ratingIcon=");
        sbT.append(this.f83968h);
        sbT.append(", ratingFontStyle=");
        sbT.append(this.f83969i);
        sbT.append(", ratingCountFontStyle=");
        sbT.append(this.f83970j);
        sbT.append(", ratingHeight=");
        a1.A(sbT, this.f83971k, ", ratingIconSize=", this.f83972l, ", cornerRadius=");
        sbT.append(this.f83973m);
        sbT.append(", enableRatingGradient=");
        sbT.append(this.n);
        sbT.append(")");
        return sbT.toString();
    }

    public b(float f2, float f3, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, a aVar, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, Integer num2, Integer num3, int i2, boolean z) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        this.f83962a = f2;
        this.b = f3;
        this.f83963c = str;
        this.f83964d = textColor;
        this.f83965e = textColor2;
        this.f83966f = textColor3;
        this.f83967g = aVar;
        this.f83968h = num;
        this.f83969i = textStyleV2;
        this.f83970j = textStyleV3;
        this.f83971k = num2;
        this.f83972l = num3;
        this.f83973m = i2;
        this.n = z;
    }
}
