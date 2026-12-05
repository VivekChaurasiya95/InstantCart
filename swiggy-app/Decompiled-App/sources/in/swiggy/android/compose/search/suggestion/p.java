package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37597a;
    public final h0 b;

    public p(long j2, h0 h0Var) {
        this.f37597a = j2;
        this.b = h0Var;
    }

    @Override // in.swiggy.android.compose.search.suggestion.q
    public final long a() {
        return this.f37597a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return this.f37597a == pVar.f37597a && this.b == pVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f37597a) * 31);
    }

    public final String toString() {
        return "Loading(generation=" + this.f37597a + ", slot=" + this.b + ")";
    }
}
