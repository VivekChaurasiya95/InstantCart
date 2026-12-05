package in.swiggy.android.perfkit;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IllegalStateException f61835a;

    public b(IllegalStateException illegalStateException) {
        this.f61835a = illegalStateException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f61835a.equals(((b) obj).f61835a);
    }

    public final int hashCode() {
        return this.f61835a.hashCode();
    }

    public final String toString() {
        return "ErrorRetrievingAppLaunchData(throwable=" + this.f61835a + ")";
    }
}
