package in.swiggy.android.docombinedinventory.analytics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f45694a;
    public final int b;

    public a(int i2, double d2) {
        this.f45694a = d2;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.f45694a, aVar.f45694a) == 0 && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Double.hashCode(this.f45694a) * 31);
    }

    public final String toString() {
        return "CheckoutAnalyticsData(saving=" + this.f45694a + ", itemsCount=" + this.b + ")";
    }
}
