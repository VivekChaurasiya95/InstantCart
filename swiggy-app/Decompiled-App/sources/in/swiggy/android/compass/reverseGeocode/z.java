package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z {

    @NotNull
    public static final y Companion = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f33112a;
    public final Double b;

    public /* synthetic */ z(int i2, Double d2, Double d3) {
        if ((i2 & 1) == 0) {
            this.f33112a = null;
        } else {
            this.f33112a = d2;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = d3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f33112a, zVar.f33112a) && Intrinsics.e(this.b, zVar.b);
    }

    public final int hashCode() {
        Double d2 = this.f33112a;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.b;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "RgLocation(lat=" + this.f33112a + ", lng=" + this.b + ")";
    }
}
