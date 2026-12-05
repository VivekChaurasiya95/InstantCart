package in.swiggy.android.instamart.discovery.landing.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends com.payu.otpparser.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f53886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f53887e;

    public t(j jVar, a aVar) {
        this.f53886d = jVar;
        this.f53887e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f53886d.equals(tVar.f53886d) && this.f53887e.equals(tVar.f53887e);
    }

    public final int hashCode() {
        return this.f53887e.hashCode() + defpackage.w.c(this.f53886d.hashCode() * 31, 31, true);
    }

    public final String toString() {
        return "Fetch(pane=" + this.f53886d + ", showFilters=true, request=" + this.f53887e + ")";
    }
}
