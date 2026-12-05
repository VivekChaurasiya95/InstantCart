package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class x1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35855a;

    public x1(boolean z) {
        this.f35855a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x1) && this.f35855a == ((x1) obj).f35855a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35855a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetComparisonChromeVisible(visible=", ")", this.f35855a);
    }
}
