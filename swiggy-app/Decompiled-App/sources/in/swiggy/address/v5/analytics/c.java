package in.swiggy.address.v5.analytics;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28944a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f28945c;

    public /* synthetic */ c(int i2, String str, Double d2, Double d3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f28943a.getDescriptor());
            throw null;
        }
        this.f28944a = str;
        this.b = d2;
        this.f28945c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f28944a, cVar.f28944a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f28945c, cVar.f28945c);
    }

    public final int hashCode() {
        String str = this.f28944a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f28945c;
        return iHashCode2 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "AddressEventRequest(id=" + this.f28944a + ", lat=" + this.b + ", lng=" + this.f28945c + ")";
    }

    public c(String str, Double d2, Double d3) {
        this.f28944a = str;
        this.b = d2;
        this.f28945c = d3;
    }
}
