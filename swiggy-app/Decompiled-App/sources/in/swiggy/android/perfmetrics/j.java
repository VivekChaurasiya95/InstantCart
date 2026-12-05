package in.swiggy.android.perfmetrics;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62130a;
    public final d b;

    public j(long j2, d dVar) {
        this.f62130a = j2;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f62130a == jVar.f62130a && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f62130a) * 31);
    }

    public final String toString() {
        return "CustomEventWrapper(time=" + this.f62130a + ", event=" + this.b + ")";
    }
}
