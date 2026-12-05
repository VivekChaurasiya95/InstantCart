package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public interface j0 {
    com.google.android.exoplayer2.x0 a();

    void b(e0 e0Var);

    e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2);

    void d();

    default boolean e() {
        return !(this instanceof o);
    }

    default c2 f() {
        return null;
    }
}
