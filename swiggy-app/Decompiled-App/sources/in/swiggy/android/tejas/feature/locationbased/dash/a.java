package in.swiggy.android.tejas.feature.locationbased.dash;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.tejas.feature.locationbased.b {
    private final boolean available;

    public a(boolean z) {
        this.available = z;
    }

    public final boolean a() {
        return this.available;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.available == ((a) obj).available;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.available);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("FeatureDashAvailability(available=", ")", this.available);
    }
}
