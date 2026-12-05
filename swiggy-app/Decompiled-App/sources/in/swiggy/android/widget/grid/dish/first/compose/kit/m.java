package in.swiggy.android.widget.grid.dish.first.compose.kit;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72207a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridDishFirstDietaryType f72210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f72214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f72215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GradientDrawable.Orientation f72216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f72217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f72218m;
    public final TextColor n;
    public final TextStyleV2 o;
    public final TextStyleV2 p;
    public final boolean q;
    public final String r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final String w;
    public final p0 x;
    public final int y;

    public m(String str, String str2, String str3, String str4, GridDishFirstDietaryType gridDishFirstDietaryType, String str5, String str6, String str7, String str8, List list, GradientDrawable.Orientation orientation, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, boolean z, String str9, boolean z2, boolean z3, boolean z4, boolean z5, String str10, p0 p0Var, int i2) {
        gridDishFirstDietaryType.getClass();
        list.getClass();
        orientation.getClass();
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f72207a = str;
        this.b = str2;
        this.f72208c = str3;
        this.f72209d = str4;
        this.f72210e = gridDishFirstDietaryType;
        this.f72211f = str5;
        this.f72212g = str6;
        this.f72213h = str7;
        this.f72214i = str8;
        this.f72215j = list;
        this.f72216k = orientation;
        this.f72217l = textColor;
        this.f72218m = textColor2;
        this.n = textColor3;
        this.o = textStyleV2;
        this.p = textStyleV3;
        this.q = z;
        this.r = str9;
        this.s = z2;
        this.t = z3;
        this.u = z4;
        this.v = z5;
        this.w = str10;
        this.x = p0Var;
        this.y = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f72207a.equals(mVar.f72207a) && this.b.equals(mVar.b) && this.f72208c.equals(mVar.f72208c) && Intrinsics.e(this.f72209d, mVar.f72209d) && this.f72210e == mVar.f72210e && Intrinsics.e(this.f72211f, mVar.f72211f) && Intrinsics.e(this.f72212g, mVar.f72212g) && Intrinsics.e(this.f72213h, mVar.f72213h) && Intrinsics.e(this.f72214i, mVar.f72214i) && Intrinsics.e(this.f72215j, mVar.f72215j) && this.f72216k == mVar.f72216k && this.f72217l == mVar.f72217l && this.f72218m == mVar.f72218m && this.n == mVar.n && this.o == mVar.o && this.p == mVar.p && this.q == mVar.q && Intrinsics.e(this.r, mVar.r) && this.s == mVar.s && this.t == mVar.t && this.u == mVar.u && this.v == mVar.v && Intrinsics.e(this.w, mVar.w) && this.x.equals(mVar.x) && this.y == mVar.y;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f72207a.hashCode() * 31, 31, this.b), 31, this.f72208c);
        String str = this.f72209d;
        int iHashCode = (this.f72210e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f72211f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72212g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f72213h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f72214i;
        int iC = defpackage.w.c(com.swiggy.gandalf.widgets.v2.h.b(this.p, com.swiggy.gandalf.widgets.v2.h.b(this.o, x0.c(this.n, x0.c(this.f72218m, x0.c(this.f72217l, (this.f72216k.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f72215j)) * 31, 31), 31), 31), 31), 31), 31, this.q);
        String str6 = this.r;
        int iC2 = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c((iC + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.s), 31, this.t), 31, this.u), 31, this.v);
        String str7 = this.w;
        return Integer.hashCode(this.y) + ((this.x.hashCode() + defpackage.w.c(defpackage.w.c((iC2 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, false), 31, false)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstCompactUiData(title=", this.f72207a, ", price=", this.b, ", priceWithSuperscriptHtml=");
        androidx.compose.ui.unit.a.z(sbW, this.f72208c, ", struckThroughPrice=", this.f72209d, ", dietaryType=");
        sbW.append(this.f72210e);
        sbW.append(", imageId=");
        sbW.append(this.f72211f);
        sbW.append(", imageOverlayText=");
        androidx.compose.ui.unit.a.z(sbW, this.f72212g, ", ratingText=", this.f72213h, ", ratingCountText=");
        androidx.activity.a.A(sbW, this.f72214i, ", ratingBackgroundGradient=", this.f72215j, ", ratingGradientOrientation=");
        sbW.append(this.f72216k);
        sbW.append(", ratingIconColor=");
        sbW.append(this.f72217l);
        sbW.append(", ratingTextColor=");
        x0.B(sbW, this.f72218m, ", ratingCountTextColor=", this.n, ", ratingTextStyle=");
        sbW.append(this.o);
        sbW.append(", ratingCountTextStyle=");
        sbW.append(this.p);
        sbW.append(", usesPresentationRating=");
        androidx.compose.ui.unit.a.B(sbW, this.q, ", restaurantName=", this.r, ", hasSectionRating=");
        com.airbnb.lottie.compose.a.A(sbW, this.s, ", isUnavailable=", this.t, ", showAddButton=");
        com.airbnb.lottie.compose.a.A(sbW, this.u, ", isQuickCheckout=", this.v, ", outOfStockText=");
        sbW.append(this.w);
        sbW.append(", isDealRush=false, isEnlarged=false, quantity=");
        sbW.append(this.x);
        sbW.append(", addButtonMarginDp=");
        return androidx.camera.camera2.internal.l.r(sbW, this.y, ")");
    }
}
