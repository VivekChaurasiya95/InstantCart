package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.commonapp.search.compose.suggestion.g0;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f37616a;

    public x(g0 g0Var) {
        this.f37616a = g0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f37616a.equals(((x) obj).f37616a);
    }

    public final int hashCode() {
        return this.f37616a.f31777a.hashCode();
    }

    public final String toString() {
        return "Success(payload=" + this.f37616a + ")";
    }
}
