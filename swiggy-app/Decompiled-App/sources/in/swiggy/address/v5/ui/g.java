package in.swiggy.address.v5.ui;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29054a;

    public g(boolean z) {
        this.f29054a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f29054a == ((g) obj).f29054a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29054a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ConfirmLocationCTAState(visible=", ")", this.f29054a);
    }
}
