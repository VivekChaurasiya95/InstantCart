package in.swiggy.android.partialcart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61659a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61660c;

    public b0(String str, String str2, String str3) {
        this.f61659a = str;
        this.b = str2;
        this.f61660c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f61659a.equals(b0Var.f61659a) && Intrinsics.e(this.b, b0Var.b) && Intrinsics.e(this.f61660c, b0Var.f61660c);
    }

    public final int hashCode() {
        int iHashCode = this.f61659a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61660c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("QuickCheckoutBridgeUpdate(cartUpdateStatus=", this.f61659a, ", cartResponseJson=", this.b, ", lastUpdatedTimestamp="), this.f61660c, ")");
    }
}
