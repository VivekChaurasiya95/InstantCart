package in.swiggy.android.widget.clustercard.itemwidget.usecase;

import in.swiggy.android.instamart.models.j;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69423a;
    public final j b;

    public f(String str, j jVar) {
        this.f69423a = str;
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f69423a.equals(fVar.f69423a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f69423a.hashCode() * 31);
    }

    public final String toString() {
        return "RupeeXTabRequest(enrichedEndpoint=" + this.f69423a + ", body=" + this.b + ")";
    }
}
