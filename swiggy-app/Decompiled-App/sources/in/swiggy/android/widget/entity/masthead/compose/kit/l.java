package in.swiggy.android.widget.entity.masthead.compose.kit;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71335a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f71339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f71342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f71343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f71344k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f71346m;
    public final String n;
    public final boolean o;
    public final TextStyleV2 p;
    public final TextColor q;
    public final TextStyleV2 r;
    public final TextColor s;
    public final TextStyleV2 t;
    public final TextColor u;
    public final TextStyleV2 v;
    public final TextColor w;
    public final TextStyleV2 x;
    public final TextColor y;

    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, boolean z3, String str10, String str11, boolean z4, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, TextStyleV2 textStyleV4, TextColor textColor3, TextStyleV2 textStyleV5, TextColor textColor4, TextStyleV2 textStyleV6, TextColor textColor5) {
        this.f71335a = str;
        this.b = str2;
        this.f71336c = str3;
        this.f71337d = str4;
        this.f71338e = str5;
        this.f71339f = str6;
        this.f71340g = str7;
        this.f71341h = str8;
        this.f71342i = str9;
        this.f71343j = z;
        this.f71344k = z2;
        this.f71345l = z3;
        this.f71346m = str10;
        this.n = str11;
        this.o = z4;
        this.p = textStyleV2;
        this.q = textColor;
        this.r = textStyleV3;
        this.s = textColor2;
        this.t = textStyleV4;
        this.u = textColor3;
        this.v = textStyleV5;
        this.w = textColor4;
        this.x = textStyleV6;
        this.y = textColor5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f71335a.equals(lVar.f71335a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f71336c, lVar.f71336c) && Intrinsics.e(this.f71337d, lVar.f71337d) && Intrinsics.e(this.f71338e, lVar.f71338e) && Intrinsics.e(this.f71339f, lVar.f71339f) && Intrinsics.e(this.f71340g, lVar.f71340g) && Intrinsics.e(this.f71341h, lVar.f71341h) && Intrinsics.e(this.f71342i, lVar.f71342i) && this.f71343j == lVar.f71343j && this.f71344k == lVar.f71344k && this.f71345l == lVar.f71345l && Intrinsics.e(this.f71346m, lVar.f71346m) && Intrinsics.e(this.n, lVar.n) && this.o == lVar.o && this.p == lVar.p && this.q == lVar.q && this.r == lVar.r && this.s == lVar.s && this.t == lVar.t && this.u == lVar.u && this.v == lVar.v && this.w == lVar.w && this.x == lVar.x && this.y == lVar.y;
    }

    public final int hashCode() {
        int iHashCode = this.f71335a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f71336c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71337d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71338e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f71339f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f71340g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f71341h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f71342i;
        int iC = w.c(w.c(w.c((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.f71343j), 31, this.f71344k), 31, this.f71345l);
        String str9 = this.f71346m;
        int iHashCode9 = (iC + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iC2 = w.c((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.o);
        TextStyleV2 textStyleV2 = this.p;
        int iHashCode10 = (iC2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.q;
        int iHashCode11 = (iHashCode10 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.r;
        int iHashCode12 = (iHashCode11 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        TextColor textColor2 = this.s;
        int iHashCode13 = (iHashCode12 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        TextStyleV2 textStyleV4 = this.t;
        int iHashCode14 = (iHashCode13 + (textStyleV4 == null ? 0 : textStyleV4.hashCode())) * 31;
        TextColor textColor3 = this.u;
        int iHashCode15 = (iHashCode14 + (textColor3 == null ? 0 : textColor3.hashCode())) * 31;
        TextStyleV2 textStyleV5 = this.v;
        int iHashCode16 = (iHashCode15 + (textStyleV5 == null ? 0 : textStyleV5.hashCode())) * 31;
        TextColor textColor4 = this.w;
        int iHashCode17 = (iHashCode16 + (textColor4 == null ? 0 : textColor4.hashCode())) * 31;
        TextStyleV2 textStyleV6 = this.x;
        int iHashCode18 = (iHashCode17 + (textStyleV6 == null ? 0 : textStyleV6.hashCode())) * 31;
        TextColor textColor5 = this.y;
        return iHashCode18 + (textColor5 != null ? textColor5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MastheadEventInfoUi(title=", this.f71335a, ", dateIconUrl=", this.b, ", dateText=");
        androidx.compose.ui.unit.a.z(sbW, this.f71336c, ", dateSubText=", this.f71337d, ", dateCtaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f71338e, ", locationIconUrl=", this.f71339f, ", locationText=");
        androidx.compose.ui.unit.a.z(sbW, this.f71340g, ", locationSubText=", this.f71341h, ", locationCtaText=");
        androidx.compose.ui.unit.a.A(sbW, this.f71342i, ", showLocation=", this.f71343j, ", showDirectionIcon=");
        com.airbnb.lottie.compose.a.A(sbW, this.f71344k, ", showCallIcon=", this.f71345l, ", directionIconUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f71346m, ", callIconUrl=", this.n, ", centeredTitle=");
        sbW.append(this.o);
        sbW.append(", titleStyle=");
        sbW.append(this.p);
        sbW.append(", titleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.q, this.r, ", dateTextStyle=", ", dateTextColor=", sbW);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.s, this.t, ", dateSubTextStyle=", ", dateSubTextColor=", sbW);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.u, this.v, ", locationTextStyle=", ", locationTextColor=", sbW);
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.w, this.x, ", locationSubTextStyle=", ", locationSubTextColor=", sbW);
        return o6.p(sbW, this.y, ")");
    }
}
