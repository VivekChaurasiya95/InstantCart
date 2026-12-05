package in.swiggy.android.compose.search.contract;

import in.swiggy.android.compose.search.result.j0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f36060a;

    public g(j0 j0Var) {
        j0Var.getClass();
        this.f36060a = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f36060a, ((g) obj).f36060a);
    }

    public final int hashCode() {
        return this.f36060a.hashCode();
    }

    public final String toString() {
        return "ResultTabServerClicked(analytics=" + this.f36060a + ")";
    }
}
