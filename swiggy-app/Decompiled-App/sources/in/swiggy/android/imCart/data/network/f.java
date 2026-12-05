package in.swiggy.android.imCart.data.network;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f52307a;

    public f(h hVar) {
        this.f52307a = hVar;
    }

    public final h a() {
        return this.f52307a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f52307a.equals(((f) obj).f52307a);
    }

    public final int hashCode() {
        return this.f52307a.hashCode();
    }

    public final String toString() {
        return "Success(cart=" + this.f52307a + ")";
    }
}
