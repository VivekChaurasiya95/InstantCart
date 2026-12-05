package in.swiggy.android.feature.collection.navigation;

import in.swiggy.android.feature.collection.c0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f48098a;

    public i(c0 c0Var) {
        this.f48098a = c0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f48098a == ((i) obj).f48098a;
    }

    public final int hashCode() {
        return this.f48098a.hashCode();
    }

    public final String toString() {
        return "IsBottomBarVisible(callback=" + this.f48098a + ")";
    }
}
