package in.swiggy.dls.componentkit.textbanner;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82178a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f82179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f82180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f82181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f82183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f82185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f82186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f82187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f82188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget_item_textbanner.c f82189m;

    public d(String str, TextColor textColor, c cVar, a aVar, p pVar, boolean z, b bVar, String str2, String str3, Boolean bool, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, in.swiggy.android.widget_item_textbanner.c cVar2) {
        str.getClass();
        textColor.getClass();
        str2.getClass();
        str3.getClass();
        this.f82178a = str;
        this.b = textColor;
        this.f82179c = cVar;
        this.f82180d = aVar;
        this.f82181e = pVar;
        this.f82182f = z;
        this.f82183g = bVar;
        this.f82184h = str2;
        this.f82185i = str3;
        this.f82186j = bool;
        this.f82187k = textStyleV2;
        this.f82188l = textStyleV3;
        this.f82189m = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return Intrinsics.e(this.f82178a, dVar.f82178a) && this.b == dVar.b && Intrinsics.e(this.f82179c, dVar.f82179c) && this.f82180d.equals(dVar.f82180d) && this.f82181e.equals(dVar.f82181e) && this.f82182f == dVar.f82182f && Intrinsics.e(this.f82183g, dVar.f82183g) && Intrinsics.e(this.f82184h, dVar.f82184h) && Intrinsics.e(this.f82185i, dVar.f82185i) && Intrinsics.e(this.f82186j, dVar.f82186j) && this.f82187k == dVar.f82187k && this.f82188l == dVar.f82188l && this.f82189m == dVar.f82189m;
        }
        return false;
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f82178a.hashCode() * 31, 31);
        c cVar = this.f82179c;
        int iC2 = w.c((this.f82181e.hashCode() + ((this.f82180d.hashCode() + ((iC + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31)) * 31, 31, this.f82182f);
        b bVar = this.f82183g;
        int iB = w.b(w.b((iC2 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.f82184h), 31, this.f82185i);
        Boolean bool = this.f82186j;
        int iHashCode = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82187k;
        int iHashCode2 = (iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f82188l;
        return this.f82189m.hashCode() + ((iHashCode2 + (textStyleV3 != null ? textStyleV3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("TextBannerDataModel(title=", this.f82178a, ", titleColor=", this.b, ", subtext=");
        sbS.append(this.f82179c);
        sbS.append(", gradientColour=");
        sbS.append(this.f82180d);
        sbS.append(", borderColor=");
        sbS.append(this.f82181e);
        sbS.append(", showAction=");
        sbS.append(this.f82182f);
        sbS.append(", imageConfig=");
        sbS.append(this.f82183g);
        sbS.append(", accessibilityLabel=");
        sbS.append(this.f82184h);
        sbS.append(", accessibilityCtaLabel=");
        k.B(sbS, this.f82185i, ", hideChevron=", this.f82186j, ", titleFont=");
        sbS.append(this.f82187k);
        sbS.append(", subtitleFont=");
        sbS.append(this.f82188l);
        sbS.append(", onBannerClick=");
        sbS.append(this.f82189m);
        sbS.append(")");
        return sbS.toString();
    }
}
