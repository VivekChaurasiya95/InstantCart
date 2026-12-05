package in.swiggy.android.imPdp.viewmodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.f f52865a;
    public final boolean b;

    public g0(in.swiggy.android.tejas.f fVar, boolean z) {
        fVar.getClass();
        this.f52865a = fVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f52865a, g0Var.f52865a) && this.b == g0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + defpackage.w.c(this.f52865a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "PDPHeldResponse(response=" + this.f52865a + ", isRefresh=" + this.b + ", isRetry=false)";
    }
}
