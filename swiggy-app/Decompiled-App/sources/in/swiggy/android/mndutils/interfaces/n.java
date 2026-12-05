package in.swiggy.android.mndutils.interfaces;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57152a;
    public final String b;

    public n(String str, String str2) {
        this.f57152a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f57152a, nVar.f57152a) && Intrinsics.e(this.b, nVar.b);
    }

    public final int hashCode() {
        String str = this.f57152a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("LaunchVoucherHalfCard(voucherId=", this.f57152a, ", brandId=", this.b, ")");
    }
}
