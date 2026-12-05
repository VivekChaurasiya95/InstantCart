package in.swiggy.android.tejas.feature.trackv4;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String addressId;
    private final double lat;

    /* JADX INFO: renamed from: long, reason: not valid java name */
    private final double f18long;

    public a(double d2, double d3, String str) {
        str.getClass();
        this.lat = d2;
        this.f18long = d3;
        this.addressId = str;
    }

    public final String a() {
        return this.addressId;
    }

    public final double b() {
        return this.lat;
    }

    public final double c() {
        return this.f18long;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.lat, aVar.lat) == 0 && Double.compare(this.f18long, aVar.f18long) == 0 && Intrinsics.e(this.addressId, aVar.addressId);
    }

    public final int hashCode() {
        return this.addressId.hashCode() + a1.b(this.f18long, Double.hashCode(this.lat) * 31, 31);
    }

    public final String toString() {
        double d2 = this.lat;
        double d3 = this.f18long;
        String str = this.addressId;
        StringBuilder sbP = a1.p("CrossSellMeta(lat=", ", long=", d2);
        sbP.append(d3);
        sbP.append(", addressId=");
        sbP.append(str);
        sbP.append(")");
        return sbP.toString();
    }
}
