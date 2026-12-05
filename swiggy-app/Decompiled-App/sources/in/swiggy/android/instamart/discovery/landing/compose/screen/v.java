package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends com.payu.otpparser.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f53900d;

    public v(j jVar) {
        this.f53900d = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f53900d.equals(((v) obj).f53900d);
    }

    public final int hashCode() {
        return this.f53900d.hashCode();
    }

    public final String toString() {
        return "ShowCached(pane=" + this.f53900d + ")";
    }
}
