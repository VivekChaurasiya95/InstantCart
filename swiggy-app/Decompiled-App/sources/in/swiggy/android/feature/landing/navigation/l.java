package in.swiggy.android.feature.landing.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.landing.viewmodel.s f49280a;

    public l(in.swiggy.android.feature.landing.viewmodel.s sVar) {
        this.f49280a = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f49280a == ((l) obj).f49280a;
    }

    public final int hashCode() {
        return this.f49280a.hashCode();
    }

    public final String toString() {
        return "IsBottomBarVisible(callback=" + this.f49280a + ")";
    }
}
