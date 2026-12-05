package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83828a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f83829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f83830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f83831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f83832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f83833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f83834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f83838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f83839m;
    public final VariationOfferCalloutType n;
    public final Integer o;

    public /* synthetic */ g0(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, TextColor textColor2, TextStyleV2 textStyleV3, String str3, Function1 function1, int i2) {
        this(str, str2, textColor, (i2 & 8) != 0 ? TextStyleV2.CAPTION_NEUTRAL_BOLD : textStyleV2, textColor2, (i2 & 32) != 0 ? TextStyleV2.CAPTION_NEUTRAL_MEDIUM : textStyleV3, str3, function1, null, null, null, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f83828a, g0Var.f83828a) && Intrinsics.e(this.b, g0Var.b) && this.f83829c == g0Var.f83829c && this.f83830d == g0Var.f83830d && this.f83831e == g0Var.f83831e && this.f83832f == g0Var.f83832f && Intrinsics.e(this.f83833g, g0Var.f83833g) && Intrinsics.e(this.f83834h, g0Var.f83834h) && Intrinsics.e(this.f83835i, g0Var.f83835i) && Intrinsics.e(this.f83836j, g0Var.f83836j) && Intrinsics.e(this.f83837k, g0Var.f83837k) && Intrinsics.e(this.f83838l, g0Var.f83838l) && Intrinsics.e(this.f83839m, g0Var.f83839m) && this.n == g0Var.n && Intrinsics.e(this.o, g0Var.o);
    }

    public final int hashCode() {
        String str = this.f83828a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextColor textColor = this.f83829c;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f83830d;
        int iHashCode4 = (iHashCode3 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor2 = this.f83831e;
        int iHashCode5 = (iHashCode4 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f83832f;
        int iHashCode6 = (iHashCode5 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        String str3 = this.f83833g;
        int iB = androidx.activity.a.b((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f83834h);
        String str4 = this.f83835i;
        int iHashCode7 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f83836j;
        int iHashCode8 = (iHashCode7 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f83837k;
        int iHashCode9 = (iHashCode8 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.h hVar = this.f83838l;
        int iHashCode10 = (iHashCode9 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str5 = this.f83839m;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        VariationOfferCalloutType variationOfferCalloutType = this.n;
        int iHashCode12 = (iHashCode11 + (variationOfferCalloutType == null ? 0 : variationOfferCalloutType.hashCode())) * 31;
        Integer num = this.o;
        return iHashCode12 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OfferCallout(text=", this.f83828a, ", subText=", this.b, ", textColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f83829c, this.f83830d, ", textStyle=", ", subTextColor=", sbW);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f83831e, this.f83832f, ", subTextStyle=", ", ctaLink=", sbW);
        sbW.append(this.f83833g);
        sbW.append(", onCtaClicked=");
        sbW.append(this.f83834h);
        sbW.append(", imageId=");
        sbW.append(this.f83835i);
        sbW.append(", imageData=");
        sbW.append(this.f83836j);
        sbW.append(", backgroundImageData=");
        sbW.append(this.f83837k);
        sbW.append(", calloutPresentationImageUrlBuilder=");
        sbW.append(this.f83838l);
        sbW.append(", offerId=");
        sbW.append(this.f83839m);
        sbW.append(", type=");
        sbW.append(this.n);
        sbW.append(", customTextColor=");
        return androidx.appcompat.widget.a1.l(sbW, this.o, ")");
    }

    public g0(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, TextColor textColor2, TextStyleV2 textStyleV3, String str3, Function1 function1, String str4, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, in.swiggy.android.dls.imageloading.h hVar, String str5, VariationOfferCalloutType variationOfferCalloutType, Integer num) {
        function1.getClass();
        this.f83828a = str;
        this.b = str2;
        this.f83829c = textColor;
        this.f83830d = textStyleV2;
        this.f83831e = textColor2;
        this.f83832f = textStyleV3;
        this.f83833g = str3;
        this.f83834h = function1;
        this.f83835i = str4;
        this.f83836j = eVar;
        this.f83837k = eVar2;
        this.f83838l = hVar;
        this.f83839m = str5;
        this.n = variationOfferCalloutType;
        this.o = num;
    }
}
