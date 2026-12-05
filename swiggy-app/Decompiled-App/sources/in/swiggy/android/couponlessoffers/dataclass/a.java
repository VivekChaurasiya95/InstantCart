package in.swiggy.android.couponlessoffers.dataclass;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39098a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f39100d;

    public a(String str, String str2, String str3, Boolean bool) {
        this.f39098a = str;
        this.b = str2;
        this.f39099c = str3;
        this.f39100d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f39098a, aVar.f39098a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f39099c, aVar.f39099c) && this.f39100d.equals(aVar.f39100d);
    }

    public final int hashCode() {
        String str = this.f39098a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f39099c;
        return this.f39100d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CouponLessOfferSuccessPopupUiState(title=", this.f39098a, ", description=", this.b, ", imageUrl=");
        sbW.append(this.f39099c);
        sbW.append(", showConfetti=");
        sbW.append(this.f39100d);
        sbW.append(")");
        return sbW.toString();
    }
}
