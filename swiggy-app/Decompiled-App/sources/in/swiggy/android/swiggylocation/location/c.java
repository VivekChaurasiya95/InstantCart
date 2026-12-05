package in.swiggy.android.swiggylocation.location;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f64764e = Math.toRadians(-90.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f64765f = Math.toRadians(90.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final double f64766g = Math.toRadians(-180.0d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final double f64767h = Math.toRadians(180.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f64768a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f64769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f64770d;

    public c(double d2, double d3, boolean z) {
        if (z) {
            this.f64768a = d2;
            this.b = d3;
            this.f64769c = Math.toDegrees(d2);
            this.f64770d = Math.toDegrees(d3);
        } else {
            this.f64768a = Math.toRadians(d2);
            this.b = Math.toRadians(d3);
            this.f64769c = d2;
            this.f64770d = d3;
        }
        double d4 = this.f64768a;
        if (d4 >= f64764e && d4 <= f64765f) {
            double d5 = this.b;
            if (d5 >= f64766g && d5 <= f64767h) {
                return;
            }
        }
        kotlinx.io.a.w();
        throw null;
    }

    public final c a(double d2, double d3, GeoDistanceUnit geoDistanceUnit) {
        double km = geoDistanceUnit.toKm(d2) / 6371.01d;
        double radians = Math.toRadians(d3);
        double d4 = this.f64768a;
        double dAsin = Math.asin((Math.cos(radians) * Math.sin(km) * Math.cos(d4)) + (Math.cos(km) * Math.sin(d4)));
        return new c(dAsin, (((Math.atan2(Math.cos(d4) * (Math.sin(km) * Math.sin(radians)), Math.cos(km) - (Math.sin(dAsin) * Math.sin(d4))) + this.b) + 9.42477796076938d) % 6.283185307179586d) - 3.141592653589793d, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Double.compare(cVar.f64769c, this.f64769c) == 0 && Double.compare(cVar.f64770d, this.f64770d) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f64769c);
        int i2 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f64770d);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f64769c);
        sb.append("°, ");
        sb.append(this.f64770d);
        sb.append("°) = (");
        sb.append(this.f64768a);
        sb.append(" rad, ");
        return com.airbnb.lottie.compose.a.p(sb, this.b, " rad)");
    }
}
