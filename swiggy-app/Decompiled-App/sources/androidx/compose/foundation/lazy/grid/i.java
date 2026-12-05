package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.i1;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.o0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f3814a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f3815c;

    public i(y yVar, h hVar, o1 o1Var) {
        this.f3814a = yVar;
        this.b = hVar;
        this.f3815c = o1Var;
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
        return this.f3815c.c(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final Object d(int i2) {
        Object objD = this.f3815c.d(i2);
        return objD == null ? this.b.i(i2) : objD;
    }

    @Override // androidx.compose.foundation.lazy.layout.o0
    public final void e(int i2, Object obj, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1493551140);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.i(obj) ? 32 : 16) | (i0Var.g(this) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            l0.a(obj, i2, this.f3814a.q, androidx.compose.runtime.internal.g.d(726189336, new androidx.compose.foundation.lazy.m(this, i2, 1), i0Var), i0Var, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(i2, i3, 3, this, obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return Intrinsics.e(this.b, ((i) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
