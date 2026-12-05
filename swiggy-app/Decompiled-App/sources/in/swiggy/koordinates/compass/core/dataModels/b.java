package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f84855a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f84856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f84857d;

    public b(long j2, int i2, long j3, double d2) {
        this.f84855a = j2;
        this.b = i2;
        this.f84856c = j3;
        this.f84857d = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f84855a == bVar.f84855a && this.b == bVar.b && this.f84856c == bVar.f84856c && Double.compare(this.f84857d, bVar.f84857d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f84857d) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.b, Long.hashCode(this.f84855a) * 31, 31), 31, this.f84856c);
    }

    public final String toString() {
        return "GpsLocationRequest(timeOut=" + this.f84855a + ", retryCount=" + this.b + ", staleness=" + this.f84856c + ", accuracy=" + this.f84857d + ')';
    }
}
