package in.swiggy.android.widget.stacked.widget.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78483a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f78488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f78489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f78491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f78492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f78493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78494m;
    public final TextStyleV2 n;
    public final TextColor o;
    public final IconColor p;

    public p(String str, String str2, float f2, float f3, float f4, float f5, TextStyleV2 textStyleV2, TextColor textColor, String str3, TextStyleV2 textStyleV3, TextColor textColor2, float f6, String str4, TextStyleV2 textStyleV4, TextColor textColor3, IconColor iconColor) {
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        textStyleV4.getClass();
        textColor3.getClass();
        iconColor.getClass();
        this.f78483a = str;
        this.b = str2;
        this.f78484c = f2;
        this.f78485d = f3;
        this.f78486e = f4;
        this.f78487f = f5;
        this.f78488g = textStyleV2;
        this.f78489h = textColor;
        this.f78490i = str3;
        this.f78491j = textStyleV3;
        this.f78492k = textColor2;
        this.f78493l = f6;
        this.f78494m = str4;
        this.n = textStyleV4;
        this.o = textColor3;
        this.p = iconColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f78483a.equals(pVar.f78483a) && Intrinsics.e(this.b, pVar.b) && Float.compare(this.f78484c, pVar.f78484c) == 0 && Float.compare(this.f78485d, pVar.f78485d) == 0 && Float.compare(this.f78486e, pVar.f78486e) == 0 && Float.compare(this.f78487f, pVar.f78487f) == 0 && this.f78488g == pVar.f78488g && this.f78489h == pVar.f78489h && Intrinsics.e(this.f78490i, pVar.f78490i) && this.f78491j == pVar.f78491j && this.f78492k == pVar.f78492k && Float.compare(this.f78493l, pVar.f78493l) == 0 && Intrinsics.e(this.f78494m, pVar.f78494m) && this.n == pVar.n && this.o == pVar.o && this.p == pVar.p;
    }

    public final int hashCode() {
        int iHashCode = this.f78483a.hashCode() * 31;
        String str = this.b;
        int iC = x0.c(this.f78489h, com.swiggy.gandalf.widgets.v2.h.b(this.f78488g, a1.c(this.f78487f, a1.c(this.f78486e, a1.c(this.f78485d, a1.c(this.f78484c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31);
        String str2 = this.f78490i;
        int iC2 = a1.c(this.f78493l, x0.c(this.f78492k, com.swiggy.gandalf.widgets.v2.h.b(this.f78491j, (iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        String str3 = this.f78494m;
        return this.p.hashCode() + x0.c(this.o, com.swiggy.gandalf.widgets.v2.h.b(this.n, (iC2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StackedWidgetHeaderUiModel(title=", this.f78483a, ", actionText=", this.b, ", paddingStartDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f78484c, ", paddingTopDp=", this.f78485d, ", paddingEndDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f78486e, ", paddingBottomDp=", this.f78487f, ", titleTextStyle=");
        j4.s(this.f78489h, this.f78488g, ", titleTextColor=", ", subtitle=", sbW);
        sbW.append(this.f78490i);
        sbW.append(", subtitleTextStyle=");
        sbW.append(this.f78491j);
        sbW.append(", subtitleTextColor=");
        sbW.append(this.f78492k);
        sbW.append(", subtitleTopPaddingDp=");
        sbW.append(this.f78493l);
        sbW.append(", iconAssetId=");
        sbW.append(this.f78494m);
        sbW.append(", actionTextStyle=");
        sbW.append(this.n);
        sbW.append(", actionTextColor=");
        sbW.append(this.o);
        sbW.append(", actionIconTint=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
