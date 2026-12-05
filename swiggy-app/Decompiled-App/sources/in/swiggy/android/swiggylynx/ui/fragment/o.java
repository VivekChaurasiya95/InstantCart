package in.swiggy.android.swiggylynx.ui.fragment;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f65982a;

    public o(boolean z) {
        this.f65982a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f65982a == ((o) obj).f65982a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f65982a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Pop(popStack=", ")", this.f65982a);
    }
}
