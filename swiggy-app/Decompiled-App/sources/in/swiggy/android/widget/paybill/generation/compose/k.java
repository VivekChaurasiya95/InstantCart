package in.swiggy.android.widget.paybill.generation.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76102a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f76105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f76106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BillGenerationFloatingProgressButtonMode f76107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f76111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f76112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f76113m;
    public final int n;
    public final String o;
    public final int p;
    public final String q;
    public final BillGenerationSecondaryButtonStyle r;
    public final Float s;
    public final Integer t;
    public final Integer u;
    public final String v;
    public final String w;
    public final Float x;
    public final Float y;

    public k(float f2, int i2, int i3, String str, TextStyleV2 textStyleV2, TextColor textColor, BillGenerationFloatingProgressButtonMode billGenerationFloatingProgressButtonMode, int i4, String str2, boolean z, boolean z2, String str3, String str4, int i5, String str5, int i6, String str6, BillGenerationSecondaryButtonStyle billGenerationSecondaryButtonStyle, Float f3, Integer num, Integer num2, String str7, String str8, Float f4, Float f5) {
        billGenerationFloatingProgressButtonMode.getClass();
        billGenerationSecondaryButtonStyle.getClass();
        this.f76102a = f2;
        this.b = i2;
        this.f76103c = i3;
        this.f76104d = str;
        this.f76105e = textStyleV2;
        this.f76106f = textColor;
        this.f76107g = billGenerationFloatingProgressButtonMode;
        this.f76108h = i4;
        this.f76109i = str2;
        this.f76110j = z;
        this.f76111k = z2;
        this.f76112l = str3;
        this.f76113m = str4;
        this.n = i5;
        this.o = str5;
        this.p = i6;
        this.q = str6;
        this.r = billGenerationSecondaryButtonStyle;
        this.s = f3;
        this.t = num;
        this.u = num2;
        this.v = str7;
        this.w = str8;
        this.x = f4;
        this.y = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f76102a, kVar.f76102a) == 0 && this.b == kVar.b && this.f76103c == kVar.f76103c && Intrinsics.e(this.f76104d, kVar.f76104d) && this.f76105e == kVar.f76105e && this.f76106f == kVar.f76106f && this.f76107g == kVar.f76107g && this.f76108h == kVar.f76108h && Intrinsics.e(this.f76109i, kVar.f76109i) && this.f76110j == kVar.f76110j && this.f76111k == kVar.f76111k && Intrinsics.e(this.f76112l, kVar.f76112l) && Intrinsics.e(this.f76113m, kVar.f76113m) && this.n == kVar.n && Intrinsics.e(this.o, kVar.o) && this.p == kVar.p && Intrinsics.e(this.q, kVar.q) && this.r == kVar.r && Intrinsics.e(this.s, kVar.s) && Intrinsics.e(this.t, kVar.t) && Intrinsics.e(this.u, kVar.u) && Intrinsics.e(this.v, kVar.v) && Intrinsics.e(this.w, kVar.w) && Intrinsics.e(this.x, kVar.x) && Intrinsics.e(this.y, kVar.y);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f76103c, androidx.camera.camera2.internal.l.b(this.b, Float.hashCode(this.f76102a) * 31, 31), 31);
        String str = this.f76104d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f76105e;
        int iHashCode2 = (iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.f76106f;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f76108h, (this.f76107g.hashCode() + ((iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31)) * 31, 31);
        String str2 = this.f76109i;
        int iC = w.c(w.c((iB2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f76110j), 31, this.f76111k);
        String str3 = this.f76112l;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f76113m;
        int iB3 = androidx.camera.camera2.internal.l.b(this.n, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.o;
        int iB4 = androidx.camera.camera2.internal.l.b(this.p, (iB3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.q;
        int iHashCode4 = (this.r.hashCode() + ((iB4 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        Float f2 = this.s;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.t;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.u;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.v;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.w;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f3 = this.x;
        int iHashCode10 = (iHashCode9 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.y;
        return iHashCode10 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BillGenerationFloatingProgressButtonUi(timeSeconds=");
        sb.append(this.f76102a);
        sb.append(", minProgress=");
        sb.append(this.b);
        sb.append(", maxProgress=");
        androidx.compose.ui.unit.a.x(sb, this.f76103c, ", text=", this.f76104d, ", textStyle=");
        j4.s(this.f76106f, this.f76105e, ", textColor=", ", mode=", sb);
        sb.append(this.f76107g);
        sb.append(", diameter=");
        sb.append(this.f76108h);
        sb.append(", centerIconId=");
        androidx.compose.ui.unit.a.A(sb, this.f76109i, ", isDarkAsset=", this.f76110j, ", enableDarkAssetSuffix=");
        androidx.compose.ui.unit.a.B(sb, this.f76111k, ", strokeDefaultColor=", this.f76112l, ", strokeProgressColor=");
        androidx.compose.ui.unit.a.y(sb, this.f76113m, ", strokeWidth=", this.n, ", secondaryButtonText=");
        androidx.compose.ui.unit.a.y(sb, this.o, ", secondaryButtonCornerRadius=", this.p, ", secondaryButtonIconId=");
        sb.append(this.q);
        sb.append(", secondaryButtonStyle=");
        sb.append(this.r);
        sb.append(", secondaryButtonDismissDelaySeconds=");
        sb.append(this.s);
        sb.append(", containerHeightDp=");
        sb.append(this.t);
        sb.append(", containerCornerRadiusDp=");
        a1.y(this.u, ", containerBackgroundColor=", this.v, ", containerBorderColor=", sb);
        sb.append(this.w);
        sb.append(", containerBorderHeight=");
        sb.append(this.x);
        sb.append(", containerWidthFraction=");
        sb.append(this.y);
        sb.append(")");
        return sb.toString();
    }
}
