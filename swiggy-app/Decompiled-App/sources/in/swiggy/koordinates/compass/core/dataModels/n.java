package in.swiggy.koordinates.compass.core.dataModels;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84870a;

    public n(double d2) {
        this.f84870a = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Double.compare(this.f84870a, ((n) obj).f84870a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f84870a);
    }

    public final String toString() {
        return "DeviceGps(accuracy=" + this.f84870a + ')';
    }
}
