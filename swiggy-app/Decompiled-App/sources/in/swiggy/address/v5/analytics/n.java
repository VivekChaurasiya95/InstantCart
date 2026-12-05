package in.swiggy.address.v5.analytics;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class n {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28963a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f28964c;

    public /* synthetic */ n(String str, int i2, double d2, double d3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, l.f28962a.getDescriptor());
            throw null;
        }
        this.f28963a = str;
        this.b = d2;
        this.f28964c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f28963a, nVar.f28963a) && Double.compare(this.b, nVar.b) == 0 && Double.compare(this.f28964c, nVar.f28964c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28964c) + a1.b(this.b, this.f28963a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbL = com.appsflyer.internal.k.l("PolygonInfo(name=", this.f28963a, this.b, ", lat=");
        sbL.append(", lng=");
        sbL.append(this.f28964c);
        sbL.append(")");
        return sbL.toString();
    }

    public n(double d2, double d3, String str) {
        str.getClass();
        this.f28963a = str;
        this.b = d2;
        this.f28964c = d3;
    }
}
