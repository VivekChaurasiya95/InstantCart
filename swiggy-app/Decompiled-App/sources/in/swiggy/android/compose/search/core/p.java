package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36125a;

    public p(boolean z) {
        this.f36125a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f36125a == ((p) obj).f36125a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36125a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("FocusChanged(isFocused=", ")", this.f36125a);
    }
}
