package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f53784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f53785d;

    public l(j jVar, a aVar) {
        this.f53784c = jVar;
        this.f53785d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f53784c.equals(lVar.f53784c) && this.f53785d.equals(lVar.f53785d);
    }

    public final int hashCode() {
        return this.f53785d.hashCode() + (this.f53784c.hashCode() * 31);
    }

    public final String toString() {
        return "Fetch(pane=" + this.f53784c + ", request=" + this.f53785d + ")";
    }
}
