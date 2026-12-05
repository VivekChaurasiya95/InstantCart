package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.models.a f52370a;

    public i0(in.swiggy.android.imCart.models.a aVar) {
        aVar.getClass();
        this.f52370a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i0) && Intrinsics.e(this.f52370a, ((i0) obj).f52370a);
    }

    public final int hashCode() {
        return this.f52370a.hashCode();
    }

    public final String toString() {
        return "PendingNavigation(request=" + this.f52370a + ")";
    }
}
