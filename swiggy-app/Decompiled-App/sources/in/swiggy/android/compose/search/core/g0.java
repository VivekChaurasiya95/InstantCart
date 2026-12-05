package in.swiggy.android.compose.search.core;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.t f36109a;
    public final List b;

    public g0(androidx.compose.foundation.lazy.staggeredgrid.t tVar, kotlinx.collections.immutable.b bVar) {
        tVar.getClass();
        bVar.getClass();
        this.f36109a = tVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f36109a, g0Var.f36109a) && Intrinsics.e(this.b, g0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36109a.hashCode() * 31);
    }

    public final String toString() {
        return "ResultTabsVisible(navigation=" + this.f36109a + ", tabIds=" + this.b + ")";
    }
}
