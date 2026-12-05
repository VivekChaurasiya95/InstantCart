package in.swiggy.android.widget.entity.masthead.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71312a;

    public g(boolean z) {
        this.f71312a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f71312a == ((g) obj).f71312a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f71312a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("VideoMuteToggle(muted=", ")", this.f71312a);
    }
}
