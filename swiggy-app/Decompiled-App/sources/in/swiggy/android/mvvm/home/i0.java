package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57582a;
    public final String b;

    public i0(String str, String str2) {
        this.f57582a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.f57582a, i0Var.f57582a) && Intrinsics.e(this.b, i0Var.b);
    }

    public final int hashCode() {
        String str = this.f57582a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + 1250030070;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("OnPaymentSuccessFull(orderJson=", this.f57582a, ", dashOrders=", this.b, ", source=HomeActivityViewModel)");
    }
}
