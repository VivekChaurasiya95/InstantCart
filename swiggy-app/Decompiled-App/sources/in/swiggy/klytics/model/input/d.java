package in.swiggy.klytics.model.input;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84631a;
    public final double b;

    public d(double d2, double d3) {
        this.f84631a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Double.compare(this.f84631a, dVar.f84631a) == 0 && Double.compare(this.b, dVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f84631a) * 31);
    }

    public final String toString() {
        return "Coordinate(latitude=" + this.f84631a + ", longitude=" + this.b + ')';
    }
}
