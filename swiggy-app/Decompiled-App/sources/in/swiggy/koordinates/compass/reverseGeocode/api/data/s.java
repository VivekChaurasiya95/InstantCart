package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class s {

    @NotNull
    public static final r Companion = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f85035a;
    public final Double b;

    public /* synthetic */ s(int i2, Double d2, Double d3) {
        if ((i2 & 1) == 0) {
            this.f85035a = null;
        } else {
            this.f85035a = d2;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = d3;
        }
    }

    public final Double a() {
        return this.f85035a;
    }

    public final Double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f85035a, sVar.f85035a) && Intrinsics.e(this.b, sVar.b);
    }

    public final int hashCode() {
        Double d2 = this.f85035a;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.b;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "RgLocation(lat=" + this.f85035a + ", lng=" + this.b + ')';
    }
}
