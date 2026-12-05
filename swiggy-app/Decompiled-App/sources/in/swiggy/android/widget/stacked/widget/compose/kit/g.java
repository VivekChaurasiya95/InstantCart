package in.swiggy.android.widget.stacked.widget.compose.kit;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78464a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f78466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f78467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f78468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f78469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f78470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f78471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f78472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f78473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f78475m;
    public final TextColor n;
    public final String o;
    public final String p;

    public g(String str, String str2, String str3, TextColor textColor, TextColor textColor2, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextStyleV2 textStyleV4, TextStyleV2 textStyleV5, boolean z, String str4, String str5, TextColor textColor3, TextColor textColor4, String str6, String str7, int i2) {
        str3 = (i2 & 4) != 0 ? null : str3;
        TextStyleV2 textStyleV6 = (i2 & 128) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BLACK : textStyleV4;
        TextStyleV2 textStyleV7 = (i2 & 256) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BLACK : textStyleV5;
        String str8 = (i2 & 1024) != 0 ? null : str4;
        String str9 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str5;
        String str10 = (i2 & 262144) == 0 ? str6 : null;
        str.getClass();
        str2.getClass();
        textColor.getClass();
        textColor2.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        textStyleV6.getClass();
        textStyleV7.getClass();
        textColor3.getClass();
        this.f78464a = str;
        this.b = str2;
        this.f78465c = str3;
        this.f78466d = textColor;
        this.f78467e = textColor2;
        this.f78468f = textStyleV2;
        this.f78469g = textStyleV3;
        this.f78470h = textStyleV6;
        this.f78471i = textStyleV7;
        this.f78472j = z;
        this.f78473k = str8;
        this.f78474l = str9;
        this.f78475m = textColor3;
        this.n = textColor4;
        this.o = str10;
        this.p = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f78464a, gVar.f78464a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f78465c, gVar.f78465c) && this.f78466d == gVar.f78466d && this.f78467e == gVar.f78467e && this.f78468f == gVar.f78468f && this.f78469g == gVar.f78469g && this.f78470h == gVar.f78470h && this.f78471i == gVar.f78471i && this.f78472j == gVar.f78472j && Intrinsics.e(this.f78473k, gVar.f78473k) && Intrinsics.e(this.f78474l, gVar.f78474l) && this.f78475m == gVar.f78475m && this.n == gVar.n && Intrinsics.e(this.o, gVar.o) && Intrinsics.e(this.p, gVar.p);
    }

    public final int hashCode() {
        int iB = w.b(this.f78464a.hashCode() * 31, 31, this.b);
        String str = this.f78465c;
        int iC = w.c(com.swiggy.gandalf.widgets.v2.h.b(this.f78471i, com.swiggy.gandalf.widgets.v2.h.b(this.f78470h, com.swiggy.gandalf.widgets.v2.h.b(this.f78469g, com.swiggy.gandalf.widgets.v2.h.b(this.f78468f, x0.c(this.f78467e, x0.c(this.f78466d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31, this.f78472j);
        String str2 = this.f78473k;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78474l;
        int iC2 = x0.c(this.f78475m, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 29791, 31);
        TextColor textColor = this.n;
        int iHashCode2 = (iC2 + (textColor == null ? 0 : textColor.hashCode())) * 29791;
        String str4 = this.o;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.p;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StackedTabUiModel(id=", this.f78464a, ", title=", this.b, ", subtitle=");
        o6.y(sbW, this.f78465c, ", selectedTextColor=", this.f78466d, ", unselectedTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f78467e, this.f78468f, ", selectedTextStyle=", ", unselectedTextStyle=", sbW);
        sbW.append(this.f78469g);
        sbW.append(", selectedSubtitleTextStyle=");
        sbW.append(this.f78470h);
        sbW.append(", unselectedSubtitleTextStyle=");
        sbW.append(this.f78471i);
        sbW.append(", showMedia=");
        sbW.append(this.f78472j);
        sbW.append(", selectedImageAssetId=");
        androidx.compose.ui.unit.a.z(sbW, this.f78473k, ", unselectedImageAssetId=", this.f78474l, ", selectedBgColorHex=null, unselectedBgColorHex=null, selectedBgColorToken=");
        x0.B(sbW, this.f78475m, ", unselectedBgColorToken=", this.n, ", selectedBorderColorHex=null, unselectedBorderColorHex=null, imageUrl=");
        return androidx.camera.camera2.internal.l.w(sbW, this.o, ", parentBackgroundColorHex=", this.p, ")");
    }
}
