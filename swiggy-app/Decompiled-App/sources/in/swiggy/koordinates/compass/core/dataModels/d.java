package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f84859a;

    public d(a aVar) {
        this.f84859a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f84859a.equals(((d) obj).f84859a);
    }

    public final int hashCode() {
        return this.f84859a.hashCode();
    }

    public final String toString() {
        return "InAccurateLocation(lastKnownLocation=" + this.f84859a + ')';
    }
}
