package in.swiggy.android.swiggylocation.location;

/* JADX INFO: loaded from: classes7.dex */
public enum GeoDistanceUnit {
    METERS(1000.0d),
    MILES(0.6213727366498067d),
    KILOMETERS(1.0d);

    private final double factor;

    GeoDistanceUnit(double d2) {
        this.factor = d2;
    }

    public double fromKm(double d2) {
        return d2 * this.factor;
    }

    public double toKm(double d2) {
        return d2 / this.factor;
    }
}
