package in.swiggy.koordinates.addressDefaulting.models;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84785a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f84786c;

    public b(double d2, double d3, double d4) {
        this.f84785a = d2;
        this.b = d3;
        this.f84786c = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Double.compare(this.f84785a, bVar.f84785a) == 0 && Double.compare(this.b, bVar.b) == 0 && Double.compare(this.f84786c, bVar.f84786c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f84786c) + a1.b(this.b, Double.hashCode(this.f84785a) * 31, 31);
    }

    public final String toString() {
        return "DefaultingConfigV2(innerCircleRadius1=" + this.f84785a + ", innerCircleRadius2=" + this.b + ", outerCircleRadius=" + this.f84786c + ')';
    }
}
