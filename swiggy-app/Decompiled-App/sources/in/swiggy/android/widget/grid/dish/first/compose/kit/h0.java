package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72168a;
    public final GridDishFirstDietaryType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f72171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f72172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f72173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f72174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f72175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f72176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f72177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f72178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f72179m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final String q;
    public final kotlinx.coroutines.flow.e0 r;
    public final kotlinx.coroutines.flow.e0 s;
    public final f0 t;
    public final kotlinx.coroutines.flow.e0 u;

    public h0(String str, GridDishFirstDietaryType gridDishFirstDietaryType, String str2, String str3, p pVar, float f2, float f3, float f4, String str4, TextColor textColor, TextColor textColor2, String str5, String str6, boolean z, boolean z2, String str7, String str8, kotlinx.coroutines.flow.e0 e0Var, kotlinx.coroutines.flow.e0 e0Var2, f0 f0Var, kotlinx.coroutines.flow.e0 e0Var3) {
        gridDishFirstDietaryType.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f72168a = str;
        this.b = gridDishFirstDietaryType;
        this.f72169c = str2;
        this.f72170d = str3;
        this.f72171e = pVar;
        this.f72172f = f2;
        this.f72173g = f3;
        this.f72174h = f4;
        this.f72175i = str4;
        this.f72176j = textColor;
        this.f72177k = textColor2;
        this.f72178l = str5;
        this.f72179m = str6;
        this.n = z;
        this.o = z2;
        this.p = str7;
        this.q = str8;
        this.r = e0Var;
        this.s = e0Var2;
        this.t = f0Var;
        this.u = e0Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            return this.f72168a.equals(h0Var.f72168a) && this.b == h0Var.b && Intrinsics.e(this.f72169c, h0Var.f72169c) && Intrinsics.e(this.f72170d, h0Var.f72170d) && Intrinsics.e(this.f72171e, h0Var.f72171e) && Float.compare(this.f72172f, h0Var.f72172f) == 0 && Float.compare(this.f72173g, h0Var.f72173g) == 0 && Float.compare(this.f72174h, h0Var.f72174h) == 0 && Intrinsics.e(this.f72175i, h0Var.f72175i) && this.f72176j == h0Var.f72176j && this.f72177k == h0Var.f72177k && Intrinsics.e(this.f72178l, h0Var.f72178l) && Intrinsics.e(this.f72179m, h0Var.f72179m) && this.n == h0Var.n && this.o == h0Var.o && this.p.equals(h0Var.p) && Intrinsics.e(this.q, h0Var.q) && this.r == h0Var.r && this.s == h0Var.s && Intrinsics.e(this.t, h0Var.t) && this.u == h0Var.u;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f72168a.hashCode() * 31)) * 31;
        String str = this.f72169c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f72170d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        p pVar = this.f72171e;
        int iC = a1.c(this.f72174h, a1.c(this.f72173g, a1.c(this.f72172f, (iHashCode3 + (pVar == null ? 0 : pVar.hashCode())) * 31, 31), 31), 31);
        String str3 = this.f72175i;
        int iC2 = x0.c(this.f72177k, x0.c(this.f72176j, (iC + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        String str4 = this.f72178l;
        int iHashCode4 = (iC2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f72179m;
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.c((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n), 31, this.o), 31, this.p);
        String str6 = this.q;
        int iE = com.swiggy.gandalf.widgets.v2.h.e(this.s, com.swiggy.gandalf.widgets.v2.h.e(this.r, (iB + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31);
        f0 f0Var = this.t;
        return this.u.hashCode() + ((iE + (f0Var != null ? f0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridDishFirstToingV2UiData(title=");
        sb.append(this.f72168a);
        sb.append(", dietaryType=");
        sb.append(this.b);
        sb.append(", imageId=");
        androidx.compose.ui.unit.a.z(sb, this.f72169c, ", imageBadgeId=", this.f72170d, ", imageBadge=");
        sb.append(this.f72171e);
        sb.append(", imageHeightToWidthRatio=");
        sb.append(this.f72172f);
        sb.append(", detailsMinHeightDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f72173g, ", ratingValue=", this.f72174h, ", ratingCountText=");
        o6.y(sb, this.f72175i, ", ratingTextColor=", this.f72176j, ", ratingCountTextColor=");
        sb.append(this.f72177k);
        sb.append(", restaurantName=");
        sb.append(this.f72178l);
        sb.append(", slaText=");
        androidx.compose.ui.unit.a.A(sb, this.f72179m, ", isUnavailable=", this.n, ", showAddButton=");
        androidx.compose.ui.unit.a.B(sb, this.o, ", addButtonText=", this.p, ", outOfStockText=");
        sb.append(this.q);
        sb.append(", quantity=");
        sb.append(this.r);
        sb.append(", pricing=");
        sb.append(this.s);
        sb.append(", priceComparison=");
        sb.append(this.t);
        sb.append(", playPriceComparison=");
        sb.append(this.u);
        sb.append(")");
        return sb.toString();
    }
}
