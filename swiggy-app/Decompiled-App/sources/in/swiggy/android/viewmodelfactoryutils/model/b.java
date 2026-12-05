package in.swiggy.android.viewmodelfactoryutils.model;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b f68443a;

    public b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar) {
        this.f68443a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f68443a.equals(((b) obj).f68443a);
    }

    public final int hashCode() {
        return this.f68443a.hashCode();
    }

    public final String toString() {
        return "Success(clusterEntity=" + this.f68443a + ")";
    }
}
