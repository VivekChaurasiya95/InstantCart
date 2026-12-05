package in.swiggy.android.imCart.data.network;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f52304a;

    public c(h hVar) {
        this.f52304a = hVar;
    }

    public final h a() {
        return this.f52304a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f52304a.equals(((c) obj).f52304a);
    }

    public final int hashCode() {
        return this.f52304a.hashCode();
    }

    public final String toString() {
        return "ClearCartNudge(cart=" + this.f52304a + ")";
    }
}
