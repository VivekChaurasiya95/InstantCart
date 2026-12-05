package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f71687a;

    public o(a0 a0Var) {
        a0Var.getClass();
        this.f71687a = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f71687a, ((o) obj).f71687a);
    }

    public final int hashCode() {
        return this.f71687a.hashCode();
    }

    public final String toString() {
        return "Footer(cta=" + this.f71687a + ")";
    }
}
