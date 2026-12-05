package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s extends c2 {
    public final c2 b;

    public s(c2 c2Var) {
        this.b = c2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int a(boolean z) {
        return this.b.a(z);
    }

    @Override // com.google.android.exoplayer2.c2
    public int b(Object obj) {
        return this.b.b(obj);
    }

    @Override // com.google.android.exoplayer2.c2
    public final int c(boolean z) {
        return this.b.c(z);
    }

    @Override // com.google.android.exoplayer2.c2
    public int e(int i2, int i3, boolean z) {
        return this.b.e(i2, i3, z);
    }

    @Override // com.google.android.exoplayer2.c2
    public a2 f(int i2, a2 a2Var, boolean z) {
        return this.b.f(i2, a2Var, z);
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return this.b.h();
    }

    @Override // com.google.android.exoplayer2.c2
    public int k(int i2, int i3, boolean z) {
        return this.b.k(i2, i3, z);
    }

    @Override // com.google.android.exoplayer2.c2
    public Object l(int i2) {
        return this.b.l(i2);
    }

    @Override // com.google.android.exoplayer2.c2
    public b2 m(int i2, b2 b2Var, long j2) {
        return this.b.m(i2, b2Var, j2);
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return this.b.o();
    }
}
