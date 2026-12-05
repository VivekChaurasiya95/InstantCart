package in.swiggy.android.feature.print.model;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49738a;

    public f(boolean z) {
        this.f49738a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f49738a == ((f) obj).f49738a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f49738a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ChangeSideToPrint(printBothSides=", ")", this.f49738a);
    }
}
