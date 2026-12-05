package in.swiggy.android.imCart.quantity;

import in.swiggy.android.imCart.data.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f52440a;

    public b(l lVar) {
        this.f52440a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f52440a.equals(((b) obj).f52440a);
    }

    public final int hashCode() {
        return this.f52440a.hashCode();
    }

    public final String toString() {
        return "Decrement(cartItem=" + this.f52440a + ")";
    }
}
