package in.swiggy.android.permission;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f62161a;

    public f(c cVar) {
        this.f62161a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f62161a == ((f) obj).f62161a;
    }

    public final int hashCode() {
        return this.f62161a.hashCode();
    }

    public final String toString() {
        return "InitState(initAction=" + this.f62161a + ")";
    }
}
