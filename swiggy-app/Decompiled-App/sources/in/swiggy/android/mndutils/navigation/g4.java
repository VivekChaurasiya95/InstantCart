package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class g4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57286a;

    public g4(boolean z) {
        this.f57286a = z;
    }

    public final boolean a() {
        return this.f57286a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g4) && this.f57286a == ((g4) obj).f57286a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57286a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ShowStickyToolBar(show=", ")", this.f57286a);
    }
}
