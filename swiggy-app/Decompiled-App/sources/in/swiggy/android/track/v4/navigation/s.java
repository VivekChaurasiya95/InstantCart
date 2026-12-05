package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66897a;

    public s(boolean z) {
        this.f66897a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f66897a == ((s) obj).f66897a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66897a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("InstamartClearCartPopupVisible(visible=", ")", this.f66897a);
    }
}
