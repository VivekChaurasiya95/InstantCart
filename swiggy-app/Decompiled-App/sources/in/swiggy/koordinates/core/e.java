package in.swiggy.koordinates.core;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f85061a;
    public final double b;

    public e(double d2, double d3) {
        this.f85061a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Double.compare(this.f85061a, eVar.f85061a) == 0 && Double.compare(this.b, eVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f85061a) * 31);
    }

    public final String toString() {
        return "LatLng(latitude=" + this.f85061a + ", longitude=" + this.b + ')';
    }
}
