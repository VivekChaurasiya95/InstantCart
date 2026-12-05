package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y1 f2698a;
    public final long b;

    public z0(y1 y1Var, long j2) {
        this.f2698a = y1Var;
        this.b = j2;
    }

    @Override // androidx.compose.animation.core.y1
    public final boolean a() {
        return this.f2698a.a();
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(o oVar, o oVar2, o oVar3) {
        return this.f2698a.b(oVar, oVar2, oVar3) + this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return z0Var.b == this.b && Intrinsics.e(z0Var.f2698a, this.f2698a);
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        long j3 = this.b;
        return j2 < j3 ? oVar3 : this.f2698a.f(j2 - j3, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        long j3 = this.b;
        return j2 < j3 ? oVar : this.f2698a.g(j2 - j3, oVar, oVar2, oVar3);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f2698a.hashCode() * 31);
    }
}
