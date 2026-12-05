package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38291a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f38298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f38299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f38300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f38301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f38302m;
    public final in.swiggy.android.referral.h0 n;
    public final in.swiggy.android.referral.h0 o;

    public v0(String str, String str2, String str3, int i2, String str4, int i3, String str5, int i4, String str6, String str7, String str8, String str9, String str10, in.swiggy.android.referral.h0 h0Var, in.swiggy.android.referral.h0 h0Var2) {
        str.getClass();
        this.f38291a = str;
        this.b = str2;
        this.f38292c = str3;
        this.f38293d = i2;
        this.f38294e = str4;
        this.f38295f = i3;
        this.f38296g = str5;
        this.f38297h = i4;
        this.f38298i = str6;
        this.f38299j = str7;
        this.f38300k = str8;
        this.f38301l = str9;
        this.f38302m = str10;
        this.n = h0Var;
        this.o = h0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            return Intrinsics.e(this.f38291a, v0Var.f38291a) && Intrinsics.e(this.b, v0Var.b) && Intrinsics.e(this.f38292c, v0Var.f38292c) && this.f38293d == v0Var.f38293d && Intrinsics.e(this.f38294e, v0Var.f38294e) && this.f38295f == v0Var.f38295f && Intrinsics.e(this.f38296g, v0Var.f38296g) && this.f38297h == v0Var.f38297h && Intrinsics.e(this.f38298i, v0Var.f38298i) && Intrinsics.e(this.f38299j, v0Var.f38299j) && Intrinsics.e(this.f38300k, v0Var.f38300k) && Intrinsics.e(this.f38301l, v0Var.f38301l) && Intrinsics.e(this.f38302m, v0Var.f38302m) && this.n == v0Var.n && this.o == v0Var.o;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f38291a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38292c;
        int iB = androidx.camera.camera2.internal.l.b(this.f38293d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f38294e;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f38295f, (iB + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.f38296g;
        int iB3 = androidx.camera.camera2.internal.l.b(this.f38297h, (iB2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.f38298i;
        int iHashCode3 = (iB3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f38299j;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f38300k;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f38301l;
        int iHashCode6 = (iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f38302m;
        return this.o.hashCode() + ((this.n.hashCode() + ((iHashCode6 + (str9 != null ? str9.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ReferralTrackerState(type=", this.f38291a, ", claimedRewards=", this.b, ", claimedRewardsLabel=");
        androidx.compose.ui.unit.a.y(sbW, this.f38292c, ", activeOffers=", this.f38293d, ", activeOffersLabel=");
        androidx.compose.ui.unit.a.y(sbW, this.f38294e, ", totalReferrals=", this.f38295f, ", totalReferralsLabel=");
        androidx.compose.ui.unit.a.y(sbW, this.f38296g, ", successfulReferrals=", this.f38297h, ", successfulReferralsLabel=");
        androidx.compose.ui.unit.a.z(sbW, this.f38298i, ", backgroundImageId=", this.f38299j, ", headerImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f38300k, ", appLogoId=", this.f38301l, ", totalRewardsBackgroundImageId=");
        sbW.append(this.f38302m);
        sbW.append(", logReferralTrackerImpressionEvent=");
        sbW.append(this.n);
        sbW.append(", logReferralTrackerClickEvent=");
        sbW.append(this.o);
        sbW.append(")");
        return sbW.toString();
    }
}
