package in.swiggy.android.overlays;

/* JADX INFO: loaded from: classes.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61426a;

    public j(boolean z) {
        this.f61426a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f61426a == ((j) obj).f61426a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61426a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Hide(animate=", ")", this.f61426a);
    }
}
