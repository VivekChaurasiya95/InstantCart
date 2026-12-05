package in.swiggy.android.imCart.quantity;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f52442a;

    public d(a aVar) {
        this.f52442a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f52442a.equals(((d) obj).f52442a);
    }

    public final int hashCode() {
        return this.f52442a.hashCode();
    }

    public final String toString() {
        return "Increment(increment=" + this.f52442a + ")";
    }
}
