package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57849a;
    public final in.swiggy.android.payment.utility.placeorder.f b;

    public k(boolean z, in.swiggy.android.payment.utility.placeorder.f fVar) {
        fVar.getClass();
        this.f57849a = z;
        this.b = fVar;
    }

    public final in.swiggy.android.payment.utility.placeorder.f a() {
        return this.b;
    }

    public final boolean b() {
        return this.f57849a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f57849a == kVar.f57849a && Intrinsics.e(this.b, kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f57849a) * 31);
    }

    public final String toString() {
        return "PendingJuspayInitialisation(isRelogin=" + this.f57849a + ", placeOrderUtility=" + this.b + ")";
    }
}
