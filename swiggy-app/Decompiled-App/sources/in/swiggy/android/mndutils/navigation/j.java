package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57303a;

    public j(boolean z) {
        this.f57303a = z;
    }

    public final boolean a() {
        return this.f57303a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f57303a == ((j) obj).f57303a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57303a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ChangeStatusBarColor(isRefreshing=", ")", this.f57303a);
    }
}
