package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2697a;
    public final long b;

    public y0(b0 b0Var, long j2) {
        this.f2697a = b0Var;
        this.b = j2;
    }

    @Override // androidx.compose.animation.core.i
    public final y1 a(x1 x1Var) {
        return new z0(this.f2697a.a(x1Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return y0Var.b == this.b && Intrinsics.e(y0Var.f2697a, this.f2697a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f2697a.hashCode() * 31);
    }
}
