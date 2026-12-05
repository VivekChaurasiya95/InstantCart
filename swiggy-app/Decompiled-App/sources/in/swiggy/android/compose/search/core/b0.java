package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.b0 f36081a;
    public final int b;

    public b0(in.swiggy.android.compose.search.result.b0 b0Var, int i2) {
        b0Var.getClass();
        this.f36081a = b0Var;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f36081a, b0Var.f36081a) && this.b == b0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f36081a.hashCode() * 31);
    }

    public final String toString() {
        return "ResultFacetHeightChanged(request=" + this.f36081a + ", heightPx=" + this.b + ")";
    }
}
