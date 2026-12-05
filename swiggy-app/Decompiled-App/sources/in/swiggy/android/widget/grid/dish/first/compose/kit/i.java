package in.swiggy.android.widget.grid.dish.first.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f72180a;

    public i(boolean z) {
        this.f72180a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f72180a == ((i) obj).f72180a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f72180a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("PriceComparisonVisibilityChanged(isVisible=", ")", this.f72180a);
    }
}
