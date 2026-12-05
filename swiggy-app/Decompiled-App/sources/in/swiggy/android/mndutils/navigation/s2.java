package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class s2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.i f57378a;

    public s2(in.swiggy.android.mndutils.model.i iVar) {
        this.f57378a = iVar;
    }

    public final in.swiggy.android.mndutils.model.i a() {
        return this.f57378a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s2) && this.f57378a.equals(((s2) obj).f57378a);
    }

    public final int hashCode() {
        return this.f57378a.hashCode();
    }

    public final String toString() {
        return "SetHeaderLottie(headerLottieConfig=" + this.f57378a + ")";
    }
}
