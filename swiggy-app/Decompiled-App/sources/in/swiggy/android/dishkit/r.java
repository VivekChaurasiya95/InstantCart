package in.swiggy.android.dishkit;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dish.pdp.viewmodels.f f43894a;

    public r(in.swiggy.android.dish.pdp.viewmodels.f fVar) {
        this.f43894a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f43894a == ((r) obj).f43894a;
    }

    public final int hashCode() {
        return this.f43894a.hashCode();
    }

    public final String toString() {
        return "IsMenuServiceableAfterCartReject(action=" + this.f43894a + ")";
    }
}
