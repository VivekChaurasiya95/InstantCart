package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class z1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70007a;

    public z1(boolean z) {
        this.f70007a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && this.f70007a == ((z1) obj).f70007a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70007a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("WindowFocusChanged(isFocused=", ")", this.f70007a);
    }
}
