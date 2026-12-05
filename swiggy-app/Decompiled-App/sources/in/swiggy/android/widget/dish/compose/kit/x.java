package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70979a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f70983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f70987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f70988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f70989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f70990m;
    public final String n;
    public final boolean o;
    public final boolean p;

    public x(String str, String str2, String str3, String str4, String str5, Integer num, String str6, boolean z, String str7, String str8, String str9, String str10, String str11, String str12, boolean z2, boolean z3) {
        this.f70979a = str;
        this.b = str2;
        this.f70980c = str3;
        this.f70981d = str4;
        this.f70982e = str5;
        this.f70983f = num;
        this.f70984g = str6;
        this.f70985h = z;
        this.f70986i = str7;
        this.f70987j = str8;
        this.f70988k = str9;
        this.f70989l = str10;
        this.f70990m = str11;
        this.n = str12;
        this.o = z2;
        this.p = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f70979a.equals(xVar.f70979a) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f70980c, xVar.f70980c) && Intrinsics.e(this.f70981d, xVar.f70981d) && Intrinsics.e(this.f70982e, xVar.f70982e) && Intrinsics.e(this.f70983f, xVar.f70983f) && Intrinsics.e(this.f70984g, xVar.f70984g) && this.f70985h == xVar.f70985h && Intrinsics.e(this.f70986i, xVar.f70986i) && Intrinsics.e(this.f70987j, xVar.f70987j) && Intrinsics.e(this.f70988k, xVar.f70988k) && Intrinsics.e(this.f70989l, xVar.f70989l) && Intrinsics.e(this.f70990m, xVar.f70990m) && Intrinsics.e(this.n, xVar.n) && this.o == xVar.o && this.p == xVar.p;
    }

    public final int hashCode() {
        int iHashCode = this.f70979a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70980c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70981d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f70982e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f70983f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.f70984g;
        int iC = defpackage.w.c((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f70985h);
        String str6 = this.f70986i;
        int iHashCode7 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f70987j;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f70988k;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f70989l;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f70990m;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.n;
        return Boolean.hashCode(this.p) + defpackage.w.c((iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31, 31, this.o);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DishRestaurantInfoUi(name=", this.f70979a, ", cuisines=", this.b, ", area=");
        androidx.compose.ui.unit.a.z(sbW, this.f70980c, ", rating=", this.f70981d, ", ratingCount=");
        androidx.activity.a.y(this.f70983f, this.f70982e, ", deliveryTimeMinutes=", ", slaText=", sbW);
        androidx.compose.ui.unit.a.A(sbW, this.f70984g, ", isExpressSla=", this.f70985h, ", distance=");
        androidx.compose.ui.unit.a.z(sbW, this.f70986i, ", offerText=", this.f70987j, ", orderabilityText=");
        androidx.compose.ui.unit.a.z(sbW, this.f70988k, ", externalRatingsImageId=", this.f70989l, ", swiggyOneImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f70990m, ", pocketHeroText=", this.n, ", isPromoted=");
        return com.appsflyer.internal.k.k(sbW, this.o, ", showChevron=", this.p, ")");
    }
}
