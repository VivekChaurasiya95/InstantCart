package in.swiggy.android.track.v4.data.trackactions;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66704a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f66706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f66708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f66709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f66710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f66711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f66712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f66713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f66714l;

    public d(String str, TextColor textColor, String str2, TextColor textColor2, String str3, TextColor textColor3, boolean z, boolean z2, boolean z3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextStyleV2 textStyleV4) {
        str.getClass();
        str2.getClass();
        this.f66704a = str;
        this.b = textColor;
        this.f66705c = str2;
        this.f66706d = textColor2;
        this.f66707e = str3;
        this.f66708f = textColor3;
        this.f66709g = z;
        this.f66710h = z2;
        this.f66711i = z3;
        this.f66712j = textStyleV2;
        this.f66713k = textStyleV3;
        this.f66714l = textStyleV4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66704a, dVar.f66704a) && this.b == dVar.b && Intrinsics.e(this.f66705c, dVar.f66705c) && this.f66706d == dVar.f66706d && Intrinsics.e(this.f66707e, dVar.f66707e) && this.f66708f == dVar.f66708f && this.f66709g == dVar.f66709g && this.f66710h == dVar.f66710h && this.f66711i == dVar.f66711i && this.f66712j == dVar.f66712j && this.f66713k == dVar.f66713k && this.f66714l == dVar.f66714l;
    }

    public final int hashCode() {
        int iHashCode = this.f66704a.hashCode() * 31;
        TextColor textColor = this.b;
        int iB = w.b((iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31, 31, this.f66705c);
        TextColor textColor2 = this.f66706d;
        int iHashCode2 = (iB + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        String str = this.f66707e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor3 = this.f66708f;
        int iC = w.c(w.c(w.c((iHashCode3 + (textColor3 == null ? 0 : textColor3.hashCode())) * 31, 31, this.f66709g), 31, this.f66710h), 31, this.f66711i);
        TextStyleV2 textStyleV2 = this.f66712j;
        int iHashCode4 = (iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f66713k;
        int iHashCode5 = (iHashCode4 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        TextStyleV2 textStyleV4 = this.f66714l;
        return iHashCode5 + (textStyleV4 != null ? textStyleV4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("BillingLineItemUIState(label=", this.f66704a, ", labelColor=", this.b, ", value=");
        o6.y(sbS, this.f66705c, ", valueColor=", this.f66706d, ", intermediateText=");
        o6.y(sbS, this.f66707e, ", intermediateColor=", this.f66708f, ", isLabelStrikethrough=");
        com.airbnb.lottie.compose.a.A(sbS, this.f66709g, ", isIntermediateStrikethrough=", this.f66710h, ", isValueStrikethrough=");
        sbS.append(this.f66711i);
        sbS.append(", labelStyle=");
        sbS.append(this.f66712j);
        sbS.append(", intermediateStyle=");
        sbS.append(this.f66713k);
        sbS.append(", valueStyle=");
        sbS.append(this.f66714l);
        sbS.append(")");
        return sbS.toString();
    }
}
