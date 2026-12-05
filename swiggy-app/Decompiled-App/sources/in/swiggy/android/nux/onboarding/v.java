package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.api.models.a f60912a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f60916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f60917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f60918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f60919i;

    public v(in.swiggy.android.tejas.commons.api.models.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f60912a = aVar;
        this.b = aVar2;
        this.f60913c = str;
        this.f60914d = str2;
        this.f60915e = str3;
        this.f60916f = z;
        this.f60917g = z2;
        this.f60918h = z3;
        this.f60919i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f60912a == vVar.f60912a && this.b.equals(vVar.b) && Intrinsics.e(this.f60913c, vVar.f60913c) && Intrinsics.e(this.f60914d, vVar.f60914d) && Intrinsics.e(this.f60915e, vVar.f60915e) && this.f60916f == vVar.f60916f && this.f60917g == vVar.f60917g && this.f60918h == vVar.f60918h && this.f60919i == vVar.f60919i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f60912a.hashCode() * 31)) * 31;
        String str = this.f60913c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f60914d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f60915e;
        return Boolean.hashCode(this.f60919i) + defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f60916f), 31, this.f60917g), 31, this.f60918h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnSuccessfulLogin(signInResponse=");
        sb.append(this.f60912a);
        sb.append(", user=");
        sb.append(this.b);
        sb.append(", phoneNumber=");
        androidx.compose.ui.unit.a.z(sb, this.f60913c, ", nameForAutofill=", this.f60914d, ", emailForAutofill=");
        androidx.compose.ui.unit.a.A(sb, this.f60915e, ", isSignupFlow=", this.f60916f, ", isLaunchFromReferral=");
        com.airbnb.lottie.compose.a.A(sb, this.f60917g, ", showBackButton=", this.f60918h, ", requestLocationOnInit=");
        return defpackage.w.q(sb, this.f60919i, ")");
    }
}
