package in.swiggy.android.compose.search.result;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f37167a;

    public u(t tVar) {
        this.f37167a = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f37167a.equals(((u) obj).f37167a);
    }

    public final int hashCode() {
        return this.f37167a.hashCode();
    }

    public final String toString() {
        return "Failure(failure=" + this.f37167a + ")";
    }
}
