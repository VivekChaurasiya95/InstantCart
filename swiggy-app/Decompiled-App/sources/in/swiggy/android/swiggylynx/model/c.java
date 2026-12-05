package in.swiggy.android.swiggylynx.model;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64909a;

    public c(boolean z) {
        this.f64909a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f64909a == ((c) obj).f64909a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f64909a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ToggleSearchBarEvent(shouldShow=", ")", this.f64909a);
    }
}
