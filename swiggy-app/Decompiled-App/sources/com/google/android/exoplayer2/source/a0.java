package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends c2 {
    public final com.google.android.exoplayer2.x0 b;

    public a0(com.google.android.exoplayer2.x0 x0Var) {
        this.b = x0Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int b(Object obj) {
        return obj == z.f18965e ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        a2Var.h(z ? 0 : null, z ? z.f18965e : null, 0, -9223372036854775807L, 0L, com.google.android.exoplayer2.source.ads.b.f18165f, true);
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final Object l(int i2) {
        return z.f18965e;
    }

    @Override // com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        b2Var.b(b2.r, this.b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        b2Var.f17103l = true;
        return b2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return 1;
    }
}
