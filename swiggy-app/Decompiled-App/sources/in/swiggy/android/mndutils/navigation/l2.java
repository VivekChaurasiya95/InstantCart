package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57322a;

    public l2(boolean z) {
        this.f57322a = z;
    }

    public final boolean a() {
        return this.f57322a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l2) && this.f57322a == ((l2) obj).f57322a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57322a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("PathwayScrollEvent(isScrolled=", ")", this.f57322a);
    }
}
