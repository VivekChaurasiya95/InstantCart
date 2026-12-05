package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84904a;
    public final double b;

    public /* synthetic */ f(int i2, double d2, double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.f84903a.getDescriptor());
            throw null;
        }
        this.f84904a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Double.compare(this.f84904a, fVar.f84904a) == 0 && Double.compare(this.b, fVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f84904a) * 31);
    }

    public final String toString() {
        return "LocationInfo(lat=" + this.f84904a + ", lng=" + this.b + ')';
    }

    public f(double d2, double d3) {
        this.f84904a = d2;
        this.b = d3;
    }
}
