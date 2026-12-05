package in.swiggy.android.widget.quick.item.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76550a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final QuickRestaurantCommsKind f76555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f76557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f76559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f76560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f76561m;
    public final QuickOneBadge n;
    public final String o;
    public final ArrayList p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final TextColor u;
    public final TextColor v;
    public final String w;
    public final String x;
    public final String y;

    public l(float f2, String str, String str2, String str3, String str4, String str5, QuickRestaurantCommsKind quickRestaurantCommsKind, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, QuickOneBadge quickOneBadge, String str6, ArrayList arrayList, String str7, String str8, String str9, String str10, TextColor textColor, TextColor textColor2, String str11, String str12, String str13) {
        str5.getClass();
        quickRestaurantCommsKind.getClass();
        quickOneBadge.getClass();
        textColor.getClass();
        textColor2.getClass();
        str11.getClass();
        this.f76550a = f2;
        this.b = str;
        this.f76551c = str2;
        this.f76552d = str3;
        this.f76553e = str4;
        this.f76554f = str5;
        this.f76555g = quickRestaurantCommsKind;
        this.f76556h = z;
        this.f76557i = z2;
        this.f76558j = z3;
        this.f76559k = z4;
        this.f76560l = z5;
        this.f76561m = z6;
        this.n = quickOneBadge;
        this.o = str6;
        this.p = arrayList;
        this.q = str7;
        this.r = str8;
        this.s = str9;
        this.t = str10;
        this.u = textColor;
        this.v = textColor2;
        this.w = str11;
        this.x = str12;
        this.y = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f76550a, lVar.f76550a) == 0 && this.b.equals(lVar.b) && this.f76551c.equals(lVar.f76551c) && this.f76552d.equals(lVar.f76552d) && this.f76553e.equals(lVar.f76553e) && Intrinsics.e(this.f76554f, lVar.f76554f) && this.f76555g == lVar.f76555g && this.f76556h == lVar.f76556h && this.f76557i == lVar.f76557i && this.f76558j == lVar.f76558j && this.f76559k == lVar.f76559k && this.f76560l == lVar.f76560l && this.f76561m == lVar.f76561m && this.n == lVar.n && this.o.equals(lVar.o) && this.p.equals(lVar.p) && Intrinsics.e(this.q, lVar.q) && Intrinsics.e(this.r, lVar.r) && Intrinsics.e(this.s, lVar.s) && Intrinsics.e(this.t, lVar.t) && this.u == lVar.u && this.v == lVar.v && Intrinsics.e(this.w, lVar.w) && this.x.equals(lVar.x) && Intrinsics.e(this.y, lVar.y);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.p, w.b((this.n.hashCode() + w.c(w.c(w.c(w.c(w.c(w.c((this.f76555g.hashCode() + w.b(w.b(w.b(w.b(w.b(Float.hashCode(this.f76550a) * 31, 31, this.b), 31, this.f76551c), 31, this.f76552d), 31, this.f76553e), 31, this.f76554f)) * 31, 31, this.f76556h), 31, this.f76557i), 31, this.f76558j), 31, this.f76559k), 31, this.f76560l), 31, this.f76561m)) * 31, 31, this.o), 31);
        String str = this.q;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.r;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.s;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.t;
        int iB = w.b(w.b(x0.c(this.v, x0.c(this.u, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31, this.w), 31, this.x);
        String str5 = this.y;
        return iB + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickItemUiData(horizontalMarginDp=");
        sb.append(this.f76550a);
        sb.append(", restaurantId=");
        sb.append(this.b);
        sb.append(", restaurantName=");
        androidx.compose.ui.unit.a.z(sb, this.f76551c, ", restaurantImageId=", this.f76552d, ", restaurantSla=");
        androidx.compose.ui.unit.a.z(sb, this.f76553e, ", restaurantComms=", this.f76554f, ", restaurantCommsKind=");
        sb.append(this.f76555g);
        sb.append(", isRestaurantOpen=");
        sb.append(this.f76556h);
        sb.append(", isPromoted=");
        com.airbnb.lottie.compose.a.A(sb, this.f76557i, ", isFavourite=", this.f76558j, ", showFavourite=");
        com.airbnb.lottie.compose.a.A(sb, this.f76559k, ", showExpressSla=", this.f76560l, ", useOneBlackSlaColor=");
        sb.append(this.f76561m);
        sb.append(", oneBadge=");
        sb.append(this.n);
        sb.append(", oneBenefitText=");
        sb.append(this.o);
        sb.append(", dishes=");
        sb.append(this.p);
        sb.append(", unavailableTitle=");
        androidx.compose.ui.unit.a.z(sb, this.q, ", showMoreText=", this.r, ", socialCommsText=");
        androidx.compose.ui.unit.a.z(sb, this.s, ", socialCommsImageId=", this.t, ", socialCommsTextColor=");
        x0.B(sb, this.u, ", socialCommsIconColor=", this.v, ", headerContentDescription=");
        androidx.compose.ui.unit.a.z(sb, this.w, ", favouriteContentDescription=", this.x, ", showMoreContentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.y, ")");
    }
}
