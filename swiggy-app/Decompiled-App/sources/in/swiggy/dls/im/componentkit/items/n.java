package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83902a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f83903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f83904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f83906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f83907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f83908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f83909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f83910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f83911k;

    public /* synthetic */ n(String str, TextColor textColor, Integer num, TextStyleV2 textStyleV2, String str2, TextColor textColor2, TextStyleV2 textStyleV3, String str3, TextStyleV2 textStyleV4, int i2) {
        this(str, textColor, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : textColor2, null, (i2 & 128) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV3, (i2 & 256) != 0, (i2 & 512) != 0 ? null : str3, (i2 & 1024) != 0 ? TextStyleV2.CAPTION_NEUTRAL_BOLD : textStyleV4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f83902a, nVar.f83902a) && this.b == nVar.b && Intrinsics.e(this.f83903c, nVar.f83903c) && this.f83904d == nVar.f83904d && Intrinsics.e(this.f83905e, nVar.f83905e) && this.f83906f == nVar.f83906f && Intrinsics.e(this.f83907g, nVar.f83907g) && this.f83908h == nVar.f83908h && this.f83909i == nVar.f83909i && Intrinsics.e(this.f83910j, nVar.f83910j) && this.f83911k == nVar.f83911k;
    }

    public final int hashCode() {
        int iC = com.swiggy.assure.v1.x0.c(this.b, this.f83902a.hashCode() * 31, 31);
        Integer num = this.f83903c;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f83904d;
        int iC2 = com.swiggy.assure.v1.x0.c(this.f83906f, defpackage.w.b((iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f83905e), 31);
        Integer num2 = this.f83907g;
        int iHashCode2 = (iC2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f83908h;
        int iC3 = defpackage.w.c((iHashCode2 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31, 31, this.f83909i);
        String str = this.f83910j;
        int iHashCode3 = (iC3 + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV4 = this.f83911k;
        return iHashCode3 + (textStyleV4 != null ? textStyleV4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("FlippingTextData(firstText=", this.f83902a, ", firstTextColor=", this.b, ", firstCustomColor=");
        sbS.append(this.f83903c);
        sbS.append(", firstTextStyle=");
        sbS.append(this.f83904d);
        sbS.append(", secondText=");
        o6.y(sbS, this.f83905e, ", secondTextColor=", this.f83906f, ", secondCustomColor=");
        sbS.append(this.f83907g);
        sbS.append(", secondTextStyle=");
        sbS.append(this.f83908h);
        sbS.append(", isDottedLineVisible=");
        androidx.compose.ui.unit.a.B(sbS, this.f83909i, ", inventoryLeftItems=", this.f83910j, ", inventoryTextStyle=");
        sbS.append(this.f83911k);
        sbS.append(")");
        return sbS.toString();
    }

    public n(String str, TextColor textColor, Integer num, TextStyleV2 textStyleV2, String str2, TextColor textColor2, Integer num2, TextStyleV2 textStyleV3, boolean z, String str3, TextStyleV2 textStyleV4) {
        str.getClass();
        textColor.getClass();
        str2.getClass();
        textColor2.getClass();
        this.f83902a = str;
        this.b = textColor;
        this.f83903c = num;
        this.f83904d = textStyleV2;
        this.f83905e = str2;
        this.f83906f = textColor2;
        this.f83907g = num2;
        this.f83908h = textStyleV3;
        this.f83909i = z;
        this.f83910j = str3;
        this.f83911k = textStyleV4;
    }
}
