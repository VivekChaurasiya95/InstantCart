package in.swiggy.android.widget.text.info.widget.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f78831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f78832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f78833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f78835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f78836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f78837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78839m;
    public final String n;
    public final Double o;
    public final Double p;
    public final boolean q;
    public final boolean r;
    public final ThemeColorMode s;
    public final in.swiggy.android.widget.griddishfirst.view.di.a t;
    public final in.swiggy.android.widget.griddishfirst.view.di.a u;

    public b(String str, String str2, TextColor textColor, TextStyleV2 textStyleV2, boolean z, String str3, TextColor textColor2, TextStyleV2 textStyleV3, boolean z2, String str4, String str5, String str6, Double d2, Double d3, boolean z3, boolean z4, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        str2.getClass();
        textColor.getClass();
        str3.getClass();
        textColor2.getClass();
        themeColorMode.getClass();
        this.f78829c = str;
        this.f78830d = str2;
        this.f78831e = textColor;
        this.f78832f = textStyleV2;
        this.f78833g = z;
        this.f78834h = str3;
        this.f78835i = textColor2;
        this.f78836j = textStyleV3;
        this.f78837k = z2;
        this.f78838l = str4;
        this.f78839m = str5;
        this.n = str6;
        this.o = d2;
        this.p = d3;
        this.q = z3;
        this.r = z4;
        this.s = themeColorMode;
        this.t = k2Var;
        this.u = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78829c, bVar.f78829c) && Intrinsics.e(this.f78830d, bVar.f78830d) && this.f78831e == bVar.f78831e && this.f78832f == bVar.f78832f && this.f78833g == bVar.f78833g && Intrinsics.e(this.f78834h, bVar.f78834h) && this.f78835i == bVar.f78835i && this.f78836j == bVar.f78836j && this.f78837k == bVar.f78837k && Intrinsics.e(this.f78838l, bVar.f78838l) && Intrinsics.e(this.f78839m, bVar.f78839m) && Intrinsics.e(this.n, bVar.n) && Intrinsics.e(this.o, bVar.o) && Intrinsics.e(this.p, bVar.p) && this.q == bVar.q && this.r == bVar.r && this.s == bVar.s && Intrinsics.e(this.t, bVar.t) && Intrinsics.e(this.u, bVar.u);
    }

    public final int hashCode() {
        int iC = x0.c(this.f78831e, w.b(this.f78829c.hashCode() * 31, 31, this.f78830d), 31);
        TextStyleV2 textStyleV2 = this.f78832f;
        int iC2 = x0.c(this.f78835i, w.b(w.c((iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f78833g), 31, this.f78834h), 31);
        TextStyleV2 textStyleV3 = this.f78836j;
        int iC3 = w.c((iC2 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31, 31, this.f78837k);
        String str = this.f78838l;
        int iHashCode = (iC3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78839m;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.n;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d2 = this.o;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.p;
        return this.u.hashCode() + h.c(this.t, (this.s.hashCode() + w.c(w.c((iHashCode4 + (d3 != null ? d3.hashCode() : 0)) * 31, 31, this.q), 31, this.r)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_text_info_widget";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.u;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78829c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.t;
    }

    public final String toString() {
        StringBuilder sbW = w.w("TextInfoWidgetUiItem(id=", this.f78829c, ", title=", this.f78830d, ", titleColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f78831e, this.f78832f, ", titleStyle=", ", showTitle=", sbW);
        androidx.compose.ui.unit.a.B(sbW, this.f78833g, ", description=", this.f78834h, ", descriptionColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f78835i, this.f78836j, ", descriptionStyle=", ", showDescription=", sbW);
        androidx.compose.ui.unit.a.B(sbW, this.f78837k, ", iconUrl=", this.f78838l, ", ctaLink=");
        androidx.compose.ui.unit.a.z(sbW, this.f78839m, ", backgroundColorHex=", this.n, ", latitude=");
        sbW.append(this.o);
        sbW.append(", longitude=");
        sbW.append(this.p);
        sbW.append(", showMap=");
        com.airbnb.lottie.compose.a.A(sbW, this.q, ", hideSeparator=", this.r, ", themeColorMode=");
        sbW.append(this.s);
        sbW.append(", widthDimension=");
        sbW.append(this.t);
        sbW.append(", heightDimension=");
        sbW.append(this.u);
        sbW.append(")");
        return sbW.toString();
    }
}
