package in.swiggy.android.track.v4.repository.local;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f66979a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f66979a == ((a) obj).f66979a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66979a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("LocalWidgetStates(pnPermissionDismissed=", ")", this.f66979a);
    }
}
