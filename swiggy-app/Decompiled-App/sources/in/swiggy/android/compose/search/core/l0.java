package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.b0 f36119a;

    public l0(in.swiggy.android.compose.search.result.b0 b0Var) {
        b0Var.getClass();
        this.f36119a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && Intrinsics.e(this.f36119a, ((l0) obj).f36119a);
    }

    public final int hashCode() {
        return this.f36119a.hashCode();
    }

    public final String toString() {
        return "SmartFilterPMMDismissed(request=" + this.f36119a + ")";
    }
}
