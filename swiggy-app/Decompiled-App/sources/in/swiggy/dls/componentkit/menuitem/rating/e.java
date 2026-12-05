package in.swiggy.dls.componentkit.menuitem.rating;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f81141a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f81143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f81144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f81145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f81146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f81147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f81148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f81149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f81150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f81151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f81152m;

    public /* synthetic */ e(float f2, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, b bVar, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, d dVar, a aVar, int i2) {
        this(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str, textColor, textColor2, textColor3, bVar, num, (i2 & 256) != 0 ? null : textStyleV2, (i2 & 512) != 0 ? null : textStyleV3, (i2 & 1024) != 0 ? null : dVar, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : aVar, (i2 & 4096) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f81141a, eVar.f81141a) == 0 && Float.compare(this.b, eVar.b) == 0 && Intrinsics.e(this.f81142c, eVar.f81142c) && this.f81143d == eVar.f81143d && this.f81144e == eVar.f81144e && this.f81145f == eVar.f81145f && Intrinsics.e(this.f81146g, eVar.f81146g) && Intrinsics.e(this.f81147h, eVar.f81147h) && this.f81148i == eVar.f81148i && this.f81149j == eVar.f81149j && Intrinsics.e(this.f81150k, eVar.f81150k) && Intrinsics.e(this.f81151l, eVar.f81151l) && this.f81152m == eVar.f81152m;
    }

    public final int hashCode() {
        int iC = a1.c(this.b, Float.hashCode(this.f81141a) * 31, 31);
        String str = this.f81142c;
        int iC2 = x0.c(this.f81145f, x0.c(this.f81144e, x0.c(this.f81143d, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        b bVar = this.f81146g;
        int iHashCode = (iC2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Integer num = this.f81147h;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f81148i;
        int iHashCode3 = (iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f81149j;
        int iHashCode4 = (iHashCode3 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        d dVar = this.f81150k;
        int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        a aVar = this.f81151l;
        return Boolean.hashCode(this.f81152m) + ((iHashCode5 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("MenuItemRatingDataModel(ratingValue=", this.f81141a, ", fallbackRatingValue=", this.b, ", ratingCount=");
        o6.y(sbT, this.f81142c, ", ratingIconColor=", this.f81143d, ", ratingTextColor=");
        x0.B(sbT, this.f81144e, ", ratingCountTextColor=", this.f81145f, ", backgroundGradient=");
        sbT.append(this.f81146g);
        sbT.append(", ratingIcon=");
        sbT.append(this.f81147h);
        sbT.append(", ratingFontStyle=");
        sbT.append(this.f81148i);
        sbT.append(", ratingCountFontStyle=");
        sbT.append(this.f81149j);
        sbT.append(", menuItemRatingConfig=");
        sbT.append(this.f81150k);
        sbT.append(", brandLabelPresentationConfig=");
        sbT.append(this.f81151l);
        sbT.append(", ratingTruncateDisabled=");
        return w.q(sbT, this.f81152m, ")");
    }

    public e(float f2, float f3, String str, TextColor textColor, TextColor textColor2, TextColor textColor3, b bVar, Integer num, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, d dVar, a aVar, boolean z) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        this.f81141a = f2;
        this.b = f3;
        this.f81142c = str;
        this.f81143d = textColor;
        this.f81144e = textColor2;
        this.f81145f = textColor3;
        this.f81146g = bVar;
        this.f81147h = num;
        this.f81148i = textStyleV2;
        this.f81149j = textStyleV3;
        this.f81150k = dVar;
        this.f81151l = aVar;
        this.f81152m = z;
    }
}
