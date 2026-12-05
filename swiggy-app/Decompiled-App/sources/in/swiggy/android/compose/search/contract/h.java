package in.swiggy.android.compose.search.contract;

import in.swiggy.android.compose.search.result.j0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f36061a;

    public h(j0 j0Var) {
        j0Var.getClass();
        this.f36061a = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f36061a, ((h) obj).f36061a);
    }

    public final int hashCode() {
        return this.f36061a.hashCode();
    }

    public final String toString() {
        return "ResultTabServerImpressed(analytics=" + this.f36061a + ")";
    }
}
