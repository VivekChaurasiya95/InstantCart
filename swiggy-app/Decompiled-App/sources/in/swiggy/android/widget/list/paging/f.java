package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f74665a;
    public final int b;

    public f(in.swiggy.android.widget.compose.kit.h0 h0Var, int i2) {
        h0Var.getClass();
        this.f74665a = h0Var;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f74665a, fVar.f74665a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f74665a.hashCode() * 31);
    }

    public final String toString() {
        return "RetainedSlot(slot=" + this.f74665a + ", index=" + this.b + ")";
    }
}
