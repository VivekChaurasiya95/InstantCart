package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57402a;

    public v(boolean z) {
        this.f57402a = z;
    }

    public final boolean a() {
        return this.f57402a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f57402a == ((v) obj).f57402a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57402a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("EnableSearchBarThemeVariant(isThemeDropAvailable=", ")", this.f57402a);
    }
}
