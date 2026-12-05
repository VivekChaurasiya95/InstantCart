package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77805a;

    public s1(boolean z) {
        this.f77805a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1) && this.f77805a == ((s1) obj).f77805a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f77805a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("RigToingCardShellUiModel(isPartOfCollection=", ")", this.f77805a);
    }
}
