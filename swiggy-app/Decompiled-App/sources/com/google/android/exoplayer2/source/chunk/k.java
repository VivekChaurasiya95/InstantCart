package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18237j;

    public k(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, int i2, Object obj, long j2, long j3, long j4) {
        super(jVar, mVar, 1, o0Var, i2, obj, j2, j3);
        o0Var.getClass();
        this.f18237j = j4;
    }

    public long a() {
        long j2 = this.f18237j;
        if (j2 != -1) {
            return j2 + 1;
        }
        return -1L;
    }

    public abstract boolean b();
}
