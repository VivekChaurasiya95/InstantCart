package in.swiggy.android.imCart;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.i f52017a;

    public c0(in.swiggy.android.imCart.data.i iVar) {
        this.f52017a = iVar;
    }

    public final in.swiggy.android.imCart.data.i a() {
        return this.f52017a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f52017a.equals(((c0) obj).f52017a);
    }

    public final int hashCode() {
        return this.f52017a.hashCode();
    }

    public final String toString() {
        return "Initialised(cartData=" + this.f52017a + ")";
    }
}
