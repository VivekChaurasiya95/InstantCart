package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81898a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81899c;

    public n(String str, String str2, String str3) {
        this.f81898a = str;
        this.b = str2;
        this.f81899c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f81898a, nVar.f81898a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f81899c, nVar.f81899c);
    }

    public final int hashCode() {
        String str = this.f81898a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f81899c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("RestaurantListInactiveStateInfo(title=", this.f81898a, ", subtext=", this.b, ", description="), this.f81899c, ")");
    }
}
