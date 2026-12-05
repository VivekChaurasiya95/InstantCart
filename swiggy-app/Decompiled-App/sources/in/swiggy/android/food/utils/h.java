package in.swiggy.android.food.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f51090a;

    public h(boolean z) {
        this.f51090a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f51090a == ((h) obj).f51090a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f51090a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SmartFilterSelectionContext(isSelected=", ")", this.f51090a);
    }
}
