package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72135a;
    public final GridDishFirstDietaryType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f72138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f72139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f72140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f72141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f72142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f72144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f72145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f72146m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final String t;
    public final kotlinx.coroutines.flow.e0 u;
    public final kotlinx.coroutines.flow.e0 v;

    public c0(String str, GridDishFirstDietaryType gridDishFirstDietaryType, String str2, String str3, p pVar, float f2, Float f3, boolean z, Float f4, String str4, String str5, String str6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str7, kotlinx.coroutines.flow.e0 e0Var, kotlinx.coroutines.flow.e0 e0Var2) {
        gridDishFirstDietaryType.getClass();
        this.f72135a = str;
        this.b = gridDishFirstDietaryType;
        this.f72136c = str2;
        this.f72137d = str3;
        this.f72138e = pVar;
        this.f72139f = f2;
        this.f72140g = f3;
        this.f72141h = z;
        this.f72142i = f4;
        this.f72143j = str4;
        this.f72144k = str5;
        this.f72145l = str6;
        this.f72146m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = z6;
        this.r = z7;
        this.s = z8;
        this.t = str7;
        this.u = e0Var;
        this.v = e0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            return this.f72135a.equals(c0Var.f72135a) && this.b == c0Var.b && Intrinsics.e(this.f72136c, c0Var.f72136c) && Intrinsics.e(this.f72137d, c0Var.f72137d) && Intrinsics.e(this.f72138e, c0Var.f72138e) && Float.compare(this.f72139f, c0Var.f72139f) == 0 && Intrinsics.e(this.f72140g, c0Var.f72140g) && this.f72141h == c0Var.f72141h && Intrinsics.e(this.f72142i, c0Var.f72142i) && Intrinsics.e(this.f72143j, c0Var.f72143j) && Intrinsics.e(this.f72144k, c0Var.f72144k) && Intrinsics.e(this.f72145l, c0Var.f72145l) && this.f72146m == c0Var.f72146m && this.n == c0Var.n && this.o == c0Var.o && this.p == c0Var.p && this.q == c0Var.q && this.r == c0Var.r && this.s == c0Var.s && Intrinsics.e(this.t, c0Var.t) && this.u == c0Var.u && this.v == c0Var.v;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f72135a.hashCode() * 31)) * 31;
        String str = this.f72136c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72137d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        p pVar = this.f72138e;
        int iC = a1.c(this.f72139f, (iHashCode3 + (pVar == null ? 0 : pVar.hashCode())) * 31, 31);
        Float f2 = this.f72140g;
        int iC2 = defpackage.w.c((iC + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.f72141h);
        Float f3 = this.f72142i;
        int iHashCode4 = (iC2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str3 = this.f72143j;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f72144k;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f72145l;
        int iC3 = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f72146m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s);
        String str6 = this.t;
        return this.v.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.u, (iC3 + (str6 != null ? str6.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridDishFirstToingUiData(title=");
        sb.append(this.f72135a);
        sb.append(", dietaryType=");
        sb.append(this.b);
        sb.append(", imageId=");
        androidx.compose.ui.unit.a.z(sb, this.f72136c, ", imageOverlayId=", this.f72137d, ", imageBadge=");
        sb.append(this.f72138e);
        sb.append(", imageHeightToWidthRatio=");
        sb.append(this.f72139f);
        sb.append(", absoluteImageHeightDp=");
        sb.append(this.f72140g);
        sb.append(", useLegacyDefaultFixedImageHeight=");
        sb.append(this.f72141h);
        sb.append(", ratingValue=");
        sb.append(this.f72142i);
        sb.append(", ratingCountText=");
        sb.append(this.f72143j);
        sb.append(", restaurantName=");
        androidx.compose.ui.unit.a.z(sb, this.f72144k, ", slaText=", this.f72145l, ", isDarkTheme=");
        com.airbnb.lottie.compose.a.A(sb, this.f72146m, ", isBoldTitle=", this.n, ", shouldReserveRatingHeight=");
        com.airbnb.lottie.compose.a.A(sb, this.o, ", shouldReserveRestaurantNameHeight=", this.p, ", shouldReserveSlaHeight=");
        com.airbnb.lottie.compose.a.A(sb, this.q, ", shouldReserveDiscountPriceHeight=", this.r, ", isUnavailable=");
        androidx.compose.ui.unit.a.B(sb, this.s, ", outOfStockText=", this.t, ", quantity=");
        sb.append(this.u);
        sb.append(", pricing=");
        sb.append(this.v);
        sb.append(")");
        return sb.toString();
    }
}
