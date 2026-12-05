package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class t1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchRoute f35599a;

    public t1(SearchRoute searchRoute) {
        this.f35599a = searchRoute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t1) && this.f35599a.equals(((t1) obj).f35599a);
    }

    public final int hashCode() {
        return this.f35599a.hashCode();
    }

    public final String toString() {
        return "DeliverWarmLaunch(route=" + this.f35599a + ")";
    }
}
