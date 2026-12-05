package in.swiggy.android.compose.search.state;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37507a;

    public f(boolean z) {
        this.f37507a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f37507a == ((f) obj).f37507a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37507a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("VegModeVisibilityChanged(visible=", ")", this.f37507a);
    }
}
