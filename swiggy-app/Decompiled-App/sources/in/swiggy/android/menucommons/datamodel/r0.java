package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56092a;

    public r0(boolean z) {
        this.f56092a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f56092a == ((r0) obj).f56092a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56092a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ShouldEnableTouch(isTouchDisabled=", ")", this.f56092a);
    }
}
