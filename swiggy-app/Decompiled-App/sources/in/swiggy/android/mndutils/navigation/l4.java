package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class l4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57324a;

    public l4(boolean z) {
        this.f57324a = z;
    }

    public final boolean a() {
        return this.f57324a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l4) && this.f57324a == ((l4) obj).f57324a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57324a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ToggleBetweenFoodDarkTheme(isGourmetTheme=", ")", this.f57324a);
    }
}
