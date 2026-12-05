package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {
    public final float A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70904a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuCategoryHeaderKind f70906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f70910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f70911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f70912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f70915m;
    public final boolean n;
    public final TextStyleV2 o;
    public final TextColor p;
    public final TextStyleV2 q;
    public final TextColor r;
    public final float s;
    public final IconColor t;
    public final f0 u;
    public final i0 v;
    public final e0 w;
    public final String x;
    public final int y;
    public final String z;

    public j0(String str, String str2, String str3, MenuCategoryHeaderKind menuCategoryHeaderKind, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2, boolean z3, boolean z4, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, float f8, IconColor iconColor, f0 f0Var, i0 i0Var, e0 e0Var, String str4, int i2, String str5, float f9) {
        str.getClass();
        menuCategoryHeaderKind.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        iconColor.getClass();
        this.f70904a = str;
        this.b = str2;
        this.f70905c = str3;
        this.f70906d = menuCategoryHeaderKind;
        this.f70907e = f2;
        this.f70908f = f3;
        this.f70909g = f4;
        this.f70910h = f5;
        this.f70911i = f6;
        this.f70912j = f7;
        this.f70913k = z;
        this.f70914l = z2;
        this.f70915m = z3;
        this.n = z4;
        this.o = textStyleV2;
        this.p = textColor;
        this.q = textStyleV3;
        this.r = textColor2;
        this.s = f8;
        this.t = iconColor;
        this.u = f0Var;
        this.v = i0Var;
        this.w = e0Var;
        this.x = str4;
        this.y = i2;
        this.z = str5;
        this.A = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f70904a, j0Var.f70904a) && Intrinsics.e(this.b, j0Var.b) && Intrinsics.e(this.f70905c, j0Var.f70905c) && this.f70906d == j0Var.f70906d && Float.compare(this.f70907e, j0Var.f70907e) == 0 && Float.compare(this.f70908f, j0Var.f70908f) == 0 && Float.compare(this.f70909g, j0Var.f70909g) == 0 && Float.compare(this.f70910h, j0Var.f70910h) == 0 && Float.compare(this.f70911i, j0Var.f70911i) == 0 && Float.compare(this.f70912j, j0Var.f70912j) == 0 && this.f70913k == j0Var.f70913k && this.f70914l == j0Var.f70914l && this.f70915m == j0Var.f70915m && this.n == j0Var.n && this.o == j0Var.o && this.p == j0Var.p && this.q == j0Var.q && this.r == j0Var.r && Float.compare(this.s, j0Var.s) == 0 && this.t == j0Var.t && this.u.equals(j0Var.u) && Intrinsics.e(this.v, j0Var.v) && Intrinsics.e(this.w, j0Var.w) && this.x.equals(j0Var.x) && this.y == j0Var.y && Intrinsics.e(this.z, j0Var.z) && Float.compare(this.A, j0Var.A) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.f70904a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70905c;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(a1.c(this.f70912j, a1.c(this.f70911i, a1.c(this.f70910h, a1.c(this.f70909g, a1.c(this.f70908f, a1.c(this.f70907e, (this.f70906d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31, this.f70913k), 31, this.f70914l), 31, this.f70915m), 31, this.n);
        TextStyleV2 textStyleV2 = this.o;
        int iHashCode3 = (iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.p;
        int iHashCode4 = (this.u.hashCode() + ((this.t.hashCode() + a1.c(this.s, x0.c(this.r, com.swiggy.gandalf.widgets.v2.h.b(this.q, (iHashCode3 + (textColor == null ? 0 : textColor.hashCode())) * 31, 31), 31), 31)) * 31)) * 31;
        i0 i0Var = this.v;
        int iHashCode5 = (iHashCode4 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        e0 e0Var = this.w;
        int iB = androidx.camera.camera2.internal.l.b(this.y, defpackage.w.b((iHashCode5 + (e0Var == null ? 0 : e0Var.hashCode())) * 31, 31, this.x), 31);
        String str3 = this.z;
        return Float.hashCode(this.A) + ((iB + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuCategoryHeaderUiData(title=", this.f70904a, ", subtitle=", this.b, ", subtitleActionText=");
        sbW.append(this.f70905c);
        sbW.append(", kind=");
        sbW.append(this.f70906d);
        sbW.append(", topPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f70907e, ", bottomPaddingDp=", this.f70908f, ", horizontalPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f70909g, ", startPaddingDp=", this.f70910h, ", endPaddingDp=");
        com.google.android.gms.internal.ads.a.x(sbW, this.f70911i, ", subtitleTopPaddingDp=", this.f70912j, ", showTopSeparator=");
        com.airbnb.lottie.compose.a.A(sbW, this.f70913k, ", showBottomDivider=", this.f70914l, ", showChevron=");
        com.airbnb.lottie.compose.a.A(sbW, this.f70915m, ", isExpanded=", this.n, ", titleTextStyle=");
        j4.s(this.p, this.o, ", titleTextColor=", ", subtitleTextStyle=", sbW);
        j4.s(this.r, this.q, ", subtitleTextColor=", ", chevronSizeDp=", sbW);
        sbW.append(this.s);
        sbW.append(", chevronTint=");
        sbW.append(this.t);
        sbW.append(", separator=");
        sbW.append(this.u);
        sbW.append(", titleCreative=");
        sbW.append(this.v);
        sbW.append(", subtitleCreative=");
        sbW.append(this.w);
        sbW.append(", categoryName=");
        sbW.append(this.x);
        sbW.append(", itemCount=");
        androidx.compose.ui.unit.a.x(sbW, this.y, ", scrollIdentifier=", this.z, ", stickyTopOffsetDp=");
        return androidx.activity.a.h(this.A, ")", sbW);
    }
}
