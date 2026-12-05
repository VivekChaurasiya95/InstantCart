package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57577a;

    public g1(boolean z) {
        this.f57577a = z;
    }

    public final boolean a() {
        return this.f57577a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && this.f57577a == ((g1) obj).f57577a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57577a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("OnPageSkeletonCallFinished(hadHomePage=", ")", this.f57577a);
    }
}
