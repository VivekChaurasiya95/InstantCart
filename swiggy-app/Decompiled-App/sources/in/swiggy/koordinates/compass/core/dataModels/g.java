package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f84862a;

    public g(a aVar) {
        this.f84862a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f84862a.equals(((g) obj).f84862a);
    }

    public final int hashCode() {
        return this.f84862a.hashCode();
    }

    public final String toString() {
        return "StaleLocation(lastKnownLocation=" + this.f84862a + ')';
    }
}
