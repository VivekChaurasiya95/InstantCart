package in.swiggy.android.instamart.pdp;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f54037a;

    public i(k kVar) {
        this.f54037a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f54037a.equals(((i) obj).f54037a);
    }

    public final int hashCode() {
        return this.f54037a.hashCode();
    }

    public final String toString() {
        return "ShowSplitPageOverlay(event=" + this.f54037a + ")";
    }
}
