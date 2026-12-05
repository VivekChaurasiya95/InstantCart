package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.f0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18209a = u.f18918d.getAndIncrement();
    public final com.google.android.exoplayer2.upstream.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f18211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f18213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.o0 f18216i;

    public e(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, int i2, o0 o0Var, int i3, Object obj, long j2, long j3) {
        this.f18216i = new com.google.android.exoplayer2.upstream.o0(jVar);
        this.b = mVar;
        this.f18210c = i2;
        this.f18211d = o0Var;
        this.f18212e = i3;
        this.f18213f = obj;
        this.f18214g = j2;
        this.f18215h = j3;
    }
}
