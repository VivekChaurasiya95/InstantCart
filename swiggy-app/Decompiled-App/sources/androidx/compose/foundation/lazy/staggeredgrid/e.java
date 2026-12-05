package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.i1;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.o0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f4157a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f4158c;

    public e(w wVar, d dVar, o1 o1Var) {
        this.f4157a = wVar;
        this.b = dVar;
        this.f4158c = o1Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final Object a(int i2) {
        return this.b.g(i2);
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final int b() {
        return this.b.h().f4037a;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final int c(Object obj) {
        return this.f4158c.c(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final Object d(int i2) {
        Object objD = this.f4158c.d(i2);
        return objD == null ? this.b.i(i2) : objD;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final void e(int i2, Object obj, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(89098518);
        int i4 = 2;
        int i5 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.i(obj) ? 32 : 16) | (i0Var.g(this) ? 256 : 128);
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            l0.a(obj, i2, this.f4157a.s, androidx.compose.runtime.internal.g.d(608834466, new androidx.compose.foundation.lazy.m(this, i2, i4), i0Var), i0Var, ((i5 >> 3) & 14) | 3072 | ((i5 << 3) & 112));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(i2, i3, 5, this, obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return Intrinsics.e(this.b, ((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
