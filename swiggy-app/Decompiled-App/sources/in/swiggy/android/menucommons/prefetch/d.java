package in.swiggy.android.menucommons.prefetch;

import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f56145a;
    public final long b;

    public d(j0 j0Var, long j2) {
        this.f56145a = j0Var;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f56145a.equals(dVar.f56145a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f56145a.hashCode() * 31);
    }

    public final String toString() {
        return "Entry(value=" + this.f56145a + ", expiresAtMillis=" + this.b + ")";
    }
}
