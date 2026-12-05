package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f3682a;
    public final long b;

    public y(androidx.compose.ui.layout.b2 b2Var, long j2) {
        this.f3682a = b2Var;
        this.b = j2;
    }

    @Override // androidx.compose.foundation.layout.v
    public final androidx.compose.ui.q a(androidx.compose.ui.q qVar, androidx.compose.ui.c cVar) {
        return qVar.then(new n(cVar, false, androidx.compose.ui.platform.t1.a()));
    }

    @Override // androidx.compose.foundation.layout.v
    public final androidx.compose.ui.q b(androidx.compose.ui.q qVar) {
        return new n(androidx.compose.ui.b.f6882e, true, androidx.compose.ui.platform.t1.a());
    }

    public final float c() {
        long j2 = this.b;
        if (!androidx.compose.ui.unit.b.d(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f3682a.n0(androidx.compose.ui.unit.b.h(j2));
    }

    public final float d() {
        long j2 = this.b;
        if (!androidx.compose.ui.unit.b.e(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f3682a.n0(androidx.compose.ui.unit.b.i(j2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f3682a, yVar.f3682a) && androidx.compose.ui.unit.b.c(this.b, yVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f3682a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f3682a + ", constraints=" + ((Object) androidx.compose.ui.unit.b.m(this.b)) + ')';
    }
}
