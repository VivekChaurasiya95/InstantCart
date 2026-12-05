package in.swiggy.android.splashcommon.models;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64532a;

    public f(boolean z) {
        this.f64532a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f64532a == ((f) obj).f64532a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Boolean.hashCode(this.f64532a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("DismissSplash(moveToStartingDeeplinkIfNotCalled=", ", logPerfEvents=true)", this.f64532a);
    }
}
