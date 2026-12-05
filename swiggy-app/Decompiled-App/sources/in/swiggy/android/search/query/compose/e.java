package in.swiggy.android.search.query.compose;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63443a;

    public e(boolean z) {
        this.f63443a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f63443a == ((e) obj).f63443a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f63443a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("FocusChanged(focused=", ")", this.f63443a);
    }
}
