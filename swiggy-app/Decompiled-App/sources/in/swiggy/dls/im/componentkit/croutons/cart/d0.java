package in.swiggy.dls.im.componentkit.croutons.cart;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83488a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f83491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f83493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f83496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f83497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f83498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f83499m;

    public d0(String str, double d2, String str2, String str3, boolean z, boolean z2, String str4, String str5, String str6, Integer num, String str7, boolean z3, boolean z4) {
        this.f83488a = str;
        this.b = d2;
        this.f83489c = str2;
        this.f83490d = str3;
        this.f83491e = z;
        this.f83492f = z2;
        this.f83493g = str4;
        this.f83494h = str5;
        this.f83495i = str6;
        this.f83496j = num;
        this.f83497k = str7;
        this.f83498l = z3;
        this.f83499m = z4;
    }

    public final boolean a() {
        return this.f83492f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f83488a, d0Var.f83488a) && Double.compare(this.b, d0Var.b) == 0 && Intrinsics.e(this.f83489c, d0Var.f83489c) && this.f83490d.equals(d0Var.f83490d) && this.f83491e == d0Var.f83491e && this.f83492f == d0Var.f83492f && Intrinsics.e(this.f83493g, d0Var.f83493g) && Intrinsics.e(this.f83494h, d0Var.f83494h) && Intrinsics.e(this.f83495i, d0Var.f83495i) && Intrinsics.e(this.f83496j, d0Var.f83496j) && Intrinsics.e(this.f83497k, d0Var.f83497k) && this.f83498l == d0Var.f83498l && this.f83499m == d0Var.f83499m;
    }

    public final int hashCode() {
        String str = this.f83488a;
        int iB = a1.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f83489c;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f83490d), 31, this.f83491e), 31, this.f83492f);
        String str3 = this.f83493g;
        int iHashCode = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f83494h;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f83495i;
        int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f83496j;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.f83497k;
        return Boolean.hashCode(this.f83499m) + defpackage.w.c((iHashCode4 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.f83498l);
    }

    public final String toString() {
        StringBuilder sbL = com.appsflyer.internal.k.l("OfferData(offerId=", this.f83488a, this.b, ", progressBarPercent=");
        androidx.compose.ui.unit.a.z(sbL, ", offerCallouts=", this.f83489c, ", offerLogoId=", this.f83490d);
        sbL.append(", movCrossed=");
        sbL.append(this.f83491e);
        sbL.append(", showConfetti=");
        sbL.append(this.f83492f);
        androidx.compose.ui.unit.a.z(sbL, ", offerTextColor=", this.f83493g, ", offerBackgroundColor=", this.f83494h);
        sbL.append(", offerProgressiveBarColor=");
        sbL.append(this.f83495i);
        sbL.append(", timeout=");
        sbL.append(this.f83496j);
        sbL.append(", type=");
        sbL.append(this.f83497k);
        sbL.append(", maxSaverUnlocked=");
        sbL.append(this.f83498l);
        return com.airbnb.lottie.compose.a.q(sbL, ", maxSaverConfetti=", this.f83499m, ")");
    }
}
