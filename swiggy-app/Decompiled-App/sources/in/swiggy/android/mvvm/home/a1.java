package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f57554a;

    public a1(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        this.f57554a = d0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && Intrinsics.e(this.f57554a, ((a1) obj).f57554a);
    }

    public final int hashCode() {
        return this.f57554a.hashCode();
    }

    public final String toString() {
        return "TrackAccessibilitySession(viewModelScope=" + this.f57554a + ")";
    }
}
