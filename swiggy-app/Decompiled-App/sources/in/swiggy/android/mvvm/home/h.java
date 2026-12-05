package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57578a;

    public h(boolean z) {
        this.f57578a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f57578a == ((h) obj).f57578a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57578a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("DismissForceOptionalUpdateActivity(followUx4Flow=", ")", this.f57578a);
    }
}
