package in.swiggy.android.compose.search.contract;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f36073a;
    public final double b;

    public n(double d2, double d3) {
        this.f36073a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Double.compare(this.f36073a, nVar.f36073a) == 0 && Double.compare(this.b, nVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f36073a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.p(a1.p("SearchRequestLocation(latitude=", ", longitude=", this.f36073a), this.b, ")");
    }
}
