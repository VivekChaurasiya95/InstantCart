package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.t f36113a;
    public final String b;

    public i0(androidx.compose.foundation.lazy.staggeredgrid.t tVar, String str) {
        tVar.getClass();
        str.getClass();
        this.f36113a = tVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.f36113a, i0Var.f36113a) && Intrinsics.e(this.b, i0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36113a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectResultTab(navigation=" + this.f36113a + ", tabId=" + this.b + ")";
    }
}
