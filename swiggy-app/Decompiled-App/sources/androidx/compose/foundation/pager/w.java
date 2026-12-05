package androidx.compose.foundation.pager;

import androidx.compose.animation.core.i1;
import androidx.compose.foundation.lazy.layout.o0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.runtime.y1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f4426a;
    public final androidx.compose.foundation.lazy.layout.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f4427c;

    public w(f0 f0Var, v vVar, o1 o1Var) {
        this.f4426a = f0Var;
        this.b = vVar;
        this.f4427c = o1Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final int b() {
        return this.b.h().f4037a;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final int c(Object obj) {
        return this.f4427c.c(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final Object d(int i2) {
        Object objD = this.f4427c.d(i2);
        return objD == null ? this.b.i(i2) : objD;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final void e(int i2, Object obj, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1201380429);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.i(obj) ? 32 : 16) | (i0Var.g(this) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.foundation.lazy.layout.l0.a(obj, i2, this.f4426a.A, androidx.compose.runtime.internal.g.d(1142237095, new androidx.compose.foundation.lazy.m(this, i2, 3), i0Var), i0Var, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(i2, i3, 6, this, obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        return Intrinsics.e(this.b, ((w) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
