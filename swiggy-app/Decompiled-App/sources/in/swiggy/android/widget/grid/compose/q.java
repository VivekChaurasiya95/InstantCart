package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f71717a;

    public q(a0 a0Var) {
        a0Var.getClass();
        this.f71717a = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.e(this.f71717a, ((q) obj).f71717a);
    }

    public final int hashCode() {
        return this.f71717a.hashCode();
    }

    public final String toString() {
        return "Header(cta=" + this.f71717a + ")";
    }
}
