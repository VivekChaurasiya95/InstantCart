package in.swiggy.android.apputils.appUpdate;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f30279a;

    public b(Exception exc) {
        this.f30279a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f30279a.equals(((b) obj).f30279a);
    }

    public final int hashCode() {
        return this.f30279a.hashCode();
    }

    public final String toString() {
        return "UpdateError(exception=" + this.f30279a + ")";
    }
}
