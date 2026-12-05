package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.usecases.a0 f57427a;

    public y(in.swiggy.android.discovery.usecases.a0 a0Var) {
        this.f57427a = a0Var;
    }

    public final Function1 a() {
        return this.f57427a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f57427a == ((y) obj).f57427a;
    }

    public final int hashCode() {
        return this.f57427a.hashCode();
    }

    public final String toString() {
        return "FindLastVisibleItem(lastItemCallback=" + this.f57427a + ")";
    }
}
