package in.swiggy.koordinates.compass.directions.dataSource.storage;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f84930a;
    public final double b;

    public /* synthetic */ d(int i2, double d2, double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, b.f84929a.getDescriptor());
            throw null;
        }
        this.f84930a = d2;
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
        return Double.compare(this.f84930a, dVar.f84930a) == 0 && Double.compare(this.b, dVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f84930a) * 31);
    }

    public final String toString() {
        return "SerialisedLatLng(latitude=" + this.f84930a + ", longitude=" + this.b + ')';
    }

    public d(double d2, double d3) {
        this.f84930a = d2;
        this.b = d3;
    }
}
