package in.swiggy.android.mndutils.interfaces;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f57137a;

    public f(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar) {
        this.f57137a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f57137a.equals(((f) obj).f57137a);
    }

    public final int hashCode() {
        return this.f57137a.hashCode();
    }

    public final String toString() {
        return "ShowDynamicWidget(homePopUpWidget=" + this.f57137a + ")";
    }
}
