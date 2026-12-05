package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.r1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83866a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f83867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f83869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f83871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f83872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f83874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f83875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f83876l;

    public k(String str, TextColor textColor, in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar, String str2, TextColor textColor2, String str3, r1 r1Var) {
        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        in.swiggy.android.widget.stackedDiscovery.utils.b bVar = new in.swiggy.android.widget.stackedDiscovery.utils.b(18);
        in.swiggy.android.widget.stackedDiscovery.utils.b bVar2 = new in.swiggy.android.widget.stackedDiscovery.utils.b(19);
        this.f83866a = str;
        this.b = textColor;
        this.f83867c = textStyleV2;
        this.f83868d = true;
        this.f83869e = eVar;
        this.f83870f = str2;
        this.f83871g = textColor2;
        this.f83872h = textStyleV3;
        this.f83873i = str3;
        this.f83874j = r1Var;
        this.f83875k = bVar;
        this.f83876l = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f83866a, kVar.f83866a) && this.b == kVar.b && this.f83867c == kVar.f83867c && this.f83868d == kVar.f83868d && Intrinsics.e(this.f83869e, kVar.f83869e) && Intrinsics.e(this.f83870f, kVar.f83870f) && this.f83871g == kVar.f83871g && this.f83872h == kVar.f83872h && Intrinsics.e(this.f83873i, kVar.f83873i) && Intrinsics.e(this.f83874j, kVar.f83874j) && Intrinsics.e(this.f83875k, kVar.f83875k) && Intrinsics.e(this.f83876l, kVar.f83876l);
    }

    public final int hashCode() {
        String str = this.f83866a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f83867c;
        int iB = androidx.activity.a.b(defpackage.w.c((iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31, 31, this.f83868d), 31, this.f83869e);
        String str2 = this.f83870f;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextColor textColor2 = this.f83871g;
        int iHashCode4 = (iHashCode3 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f83872h;
        int iHashCode5 = (iHashCode4 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 29791;
        String str3 = this.f83873i;
        return this.f83876l.hashCode() + androidx.activity.a.e(this.f83875k, androidx.activity.a.b((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f83874j), 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("EmiInfoDataModel(text=", this.f83866a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f83867c);
        sbS.append(", underlineVisible=");
        sbS.append(this.f83868d);
        sbS.append(", underlineTint=");
        sbS.append(this.f83869e);
        sbS.append(", subText=");
        sbS.append(this.f83870f);
        sbS.append(", subTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f83871g, this.f83872h, ", subTextStyle=", ", offerIcon=null, banksLogo=null, ctaLink=", sbS);
        sbS.append(this.f83873i);
        sbS.append(", onCtaClick=");
        sbS.append(this.f83874j);
        sbS.append(", impressionEventCallback=");
        sbS.append(this.f83875k);
        sbS.append(", clickEventCallback=");
        sbS.append(this.f83876l);
        sbS.append(")");
        return sbS.toString();
    }
}
