package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f57689a;

    public u0(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        this.f57689a = d0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && Intrinsics.e(this.f57689a, ((u0) obj).f57689a);
    }

    public final int hashCode() {
        return this.f57689a.hashCode();
    }

    public final String toString() {
        return "StartPeriodicWorkers(viewModelScope=" + this.f57689a + ")";
    }
}
