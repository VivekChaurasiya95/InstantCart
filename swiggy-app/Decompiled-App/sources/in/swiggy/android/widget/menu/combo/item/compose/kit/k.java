package in.swiggy.android.widget.menu.combo.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {
    public final m A;
    public final c B;
    public final String C;
    public final String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75010a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f75016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f75017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f75018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f75019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f75020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f75021m;
    public final int n;
    public final Float o;
    public final Float p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final int v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final String z;

    public k(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, int i3, int i4, int i5, Float f2, Float f3, boolean z2, boolean z3, boolean z4, boolean z5, String str10, int i6, boolean z6, boolean z7, boolean z8, String str11, m mVar, c cVar, String str12, String str13) {
        str.getClass();
        str2.getClass();
        this.f75010a = str;
        this.b = z;
        this.f75011c = str2;
        this.f75012d = str3;
        this.f75013e = str4;
        this.f75014f = str5;
        this.f75015g = str6;
        this.f75016h = str7;
        this.f75017i = str8;
        this.f75018j = str9;
        this.f75019k = i2;
        this.f75020l = i3;
        this.f75021m = i4;
        this.n = i5;
        this.o = f2;
        this.p = f3;
        this.q = z2;
        this.r = z3;
        this.s = z4;
        this.t = z5;
        this.u = str10;
        this.v = i6;
        this.w = z6;
        this.x = z7;
        this.y = z8;
        this.z = str11;
        this.A = mVar;
        this.B = cVar;
        this.C = str12;
        this.D = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f75010a, kVar.f75010a) && this.b == kVar.b && Intrinsics.e(this.f75011c, kVar.f75011c) && Intrinsics.e(this.f75012d, kVar.f75012d) && Intrinsics.e(this.f75013e, kVar.f75013e) && Intrinsics.e(this.f75014f, kVar.f75014f) && this.f75015g.equals(kVar.f75015g) && Intrinsics.e(this.f75016h, kVar.f75016h) && Intrinsics.e(this.f75017i, kVar.f75017i) && Intrinsics.e(this.f75018j, kVar.f75018j) && this.f75019k == kVar.f75019k && this.f75020l == kVar.f75020l && this.f75021m == kVar.f75021m && this.n == kVar.n && Intrinsics.e(this.o, kVar.o) && Intrinsics.e(this.p, kVar.p) && this.q == kVar.q && this.r == kVar.r && this.s == kVar.s && this.t == kVar.t && Intrinsics.e(this.u, kVar.u) && this.v == kVar.v && this.w == kVar.w && this.x == kVar.x && this.y == kVar.y && Intrinsics.e(this.z, kVar.z) && Intrinsics.e(this.A, kVar.A) && this.B.equals(kVar.B) && Intrinsics.e(this.C, kVar.C) && Intrinsics.e(this.D, kVar.D);
    }

    public final int hashCode() {
        int iB = w.b(w.c(this.f75010a.hashCode() * 31, 31, this.b), 31, this.f75011c);
        String str = this.f75012d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75013e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75014f;
        int iB2 = w.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f75015g);
        String str4 = this.f75016h;
        int iHashCode3 = (iB2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f75017i;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f75018j;
        int iB3 = androidx.camera.camera2.internal.l.b(this.n, androidx.camera.camera2.internal.l.b(this.f75021m, androidx.camera.camera2.internal.l.b(this.f75020l, androidx.camera.camera2.internal.l.b(this.f75019k, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31), 31), 31);
        Float f2 = this.o;
        int iHashCode5 = (iB3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.p;
        int iC = w.c(w.c(w.c(w.c((iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.q), 31, this.r), 31, this.s), 31, this.t);
        String str7 = this.u;
        int iC2 = w.c(w.c(w.c(androidx.camera.camera2.internal.l.b(this.v, (iC + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31, this.w), 31, this.x), 31, this.y);
        String str8 = this.z;
        int iHashCode6 = (iC2 + (str8 == null ? 0 : str8.hashCode())) * 31;
        m mVar = this.A;
        int iHashCode7 = (this.B.hashCode() + w.c((iHashCode6 + (mVar == null ? 0 : mVar.hashCode())) * 31, 31, true)) * 31;
        String str9 = this.C;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.D;
        return iHashCode8 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuComboItemUiData(name=", this.f75010a, ", isVeg=", this.b, ", price=");
        androidx.compose.ui.unit.a.z(sbR, this.f75011c, ", priceWithSuperscriptHtml=", this.f75012d, ", strikePrice=");
        androidx.compose.ui.unit.a.z(sbR, this.f75013e, ", savingText=", this.f75014f, ", itemInfoText=");
        androidx.compose.ui.unit.a.z(sbR, this.f75015g, ", imageUrl1=", this.f75016h, ", imageUrl2=");
        androidx.compose.ui.unit.a.z(sbR, this.f75017i, ", imageUrl3=", this.f75018j, ", imageWidthPx=");
        androidx.camera.camera2.internal.l.B(this.f75019k, this.f75020l, ", imageHeightPx=", ", imageSourceWidthPx=", sbR);
        androidx.camera.camera2.internal.l.B(this.f75021m, this.n, ", imageSourceHeightPx=", ", imageWidthFraction=", sbR);
        sbR.append(this.o);
        sbR.append(", imageHeightToWidthRatio=");
        sbR.append(this.p);
        sbR.append(", imageUsesBucketedWidth=");
        com.airbnb.lottie.compose.a.A(sbR, this.q, ", hasBigCard=", this.r, ", isToingApp=");
        com.airbnb.lottie.compose.a.A(sbR, this.s, ", isCustomisable=", this.t, ", customisationText=");
        androidx.compose.ui.unit.a.y(sbR, this.u, ", itemCount=", this.v, ", isAvailable=");
        com.airbnb.lottie.compose.a.A(sbR, this.w, ", isServiceable=", this.x, ", isRestaurantOpen=");
        androidx.compose.ui.unit.a.B(sbR, this.y, ", outOfStockMessage=", this.z, ", valueSaverCallout=");
        sbR.append(this.A);
        sbR.append(", showDivider=true, divider=");
        sbR.append(this.B);
        sbR.append(", dietaryContentDescription=");
        return androidx.camera.camera2.internal.l.w(sbR, this.C, ", priceContentDescription=", this.D, ")");
    }
}
