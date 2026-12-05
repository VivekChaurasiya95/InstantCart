package in.swiggy.koordinates.addressDefaulting.models;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84782a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84784d;

    public a(double d2, double d3, int i2, int i3) {
        this.f84782a = d2;
        this.b = d3;
        this.f84783c = i2;
        this.f84784d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.f84782a, aVar.f84782a) == 0 && Double.compare(this.b, aVar.b) == 0 && this.f84783c == aVar.f84783c && this.f84784d == aVar.f84784d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84784d) + androidx.camera.camera2.internal.l.b(this.f84783c, a1.b(this.b, Double.hashCode(this.f84782a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DefaultingConfig(innerCircleRadius=");
        sb.append(this.f84782a);
        sb.append(", outerCircleRadius=");
        sb.append(this.b);
        sb.append(", activeAddressUpperBound=");
        sb.append(this.f84783c);
        sb.append(", recentActiveAddressUpperBound=");
        return w.o(sb, this.f84784d, ')');
    }
}
