package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36084a;
    public final in.swiggy.android.compose.search.result.filters.g0 b;

    public c0(in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.g0 g0Var) {
        i0Var.getClass();
        g0Var.getClass();
        this.f36084a = i0Var;
        this.b = g0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f36084a, c0Var.f36084a) && Intrinsics.e(this.b, c0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36084a.hashCode() * 31);
    }

    public final String toString() {
        return "ResultFilterChanged(filters=" + this.f36084a + ", action=" + this.b + ")";
    }
}
