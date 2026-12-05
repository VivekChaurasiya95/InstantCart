package in.swiggy.android.compose.search.core;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36120a;

    public m(boolean z) {
        this.f36120a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f36120a == ((m) obj).f36120a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36120a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ContextualTriggerMotionRunningChanged(running=", ")", this.f36120a);
    }
}
