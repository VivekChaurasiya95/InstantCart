package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.b0 f36110a;

    public h(in.swiggy.android.compose.search.result.b0 b0Var) {
        b0Var.getClass();
        this.f36110a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f36110a, ((h) obj).f36110a);
    }

    public final int hashCode() {
        return this.f36110a.hashCode();
    }

    public final String toString() {
        return "BackToTopClicked(request=" + this.f36110a + ")";
    }
}
