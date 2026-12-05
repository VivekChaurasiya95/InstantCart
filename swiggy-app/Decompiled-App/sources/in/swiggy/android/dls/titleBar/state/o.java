package in.swiggy.android.dls.titleBar.state;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45308a;

    public o(boolean z) {
        this.f45308a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f45308a == ((o) obj).f45308a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45308a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ShadowState(isEnabled=", ")", this.f45308a);
    }
}
