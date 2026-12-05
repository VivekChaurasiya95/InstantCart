package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56073a;

    public k(boolean z) {
        this.f56073a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f56073a == ((k) obj).f56073a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56073a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("InflatePeriodicUrlLoadingLayout(shouldInflate=", ")", this.f56073a);
    }
}
