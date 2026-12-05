package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f66895a;

    public r(boolean z) {
        this.f66895a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f66895a == ((r) obj).f66895a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66895a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("InstamartCartCroutonVisible(visible=", ")", this.f66895a);
    }
}
