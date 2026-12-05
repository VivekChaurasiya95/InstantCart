package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66858a;

    public d(boolean z) {
        this.f66858a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f66858a == ((d) obj).f66858a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66858a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("OrderCancellationInProgress(shouldShowProgressBar=", ")", this.f66858a);
    }
}
