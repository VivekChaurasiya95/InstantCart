package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.b0 f36149a;
    public final in.swiggy.android.compose.search.result.a0 b;

    public v0(in.swiggy.android.compose.search.result.b0 b0Var, in.swiggy.android.compose.search.result.a0 a0Var) {
        b0Var.getClass();
        a0Var.getClass();
        this.f36149a = b0Var;
        this.b = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.e(this.f36149a, v0Var.f36149a) && Intrinsics.e(this.b, v0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36149a.hashCode() * 31);
    }

    public final String toString() {
        return "RedirectResult(request=" + this.f36149a + ", redirection=" + this.b + ")";
    }
}
