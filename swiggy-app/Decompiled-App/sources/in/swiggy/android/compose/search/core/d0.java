package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36087a;
    public final String b;

    public d0(in.swiggy.android.compose.search.result.filters.i0 i0Var, String str) {
        i0Var.getClass();
        str.getClass();
        this.f36087a = i0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f36087a, d0Var.f36087a) && Intrinsics.e(this.b, d0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36087a.hashCode() * 31);
    }

    public final String toString() {
        return "ResultFilterVisible(filters=" + this.f36087a + ", chipId=" + this.b + ")";
    }
}
