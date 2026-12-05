package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xh f34714a;
    public final long b;

    public c3(xh xhVar, long j2) {
        this.f34714a = xhVar;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return this.f34714a.equals(c3Var.f34714a) && this.b == c3Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f34714a.hashCode() * 31);
    }

    public final String toString() {
        return "Pending(delivery=" + this.f34714a + ", placedAtMillis=" + this.b + ")";
    }
}
