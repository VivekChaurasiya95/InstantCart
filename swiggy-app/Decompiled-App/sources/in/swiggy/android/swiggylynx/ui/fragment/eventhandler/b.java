package in.swiggy.android.swiggylynx.ui.fragment.eventhandler;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigation.internal.f f65964a;

    public b(androidx.navigation.internal.f fVar) {
        this.f65964a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f65964a == ((b) obj).f65964a;
    }

    public final int hashCode() {
        return this.f65964a.hashCode();
    }

    public final String toString() {
        return "GetBottomBarHeight(callback=" + this.f65964a + ")";
    }
}
