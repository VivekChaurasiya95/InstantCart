package com.google.android.exoplayer2;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 {
    public static final com.google.android.exoplayer2.source.h0 t = new com.google.android.exoplayer2.source.h0(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f17848a;
    public final com.google.android.exoplayer2.source.h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f17852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.m1 f17854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.x f17855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f17856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.h0 f17857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f17859m;
    public final j1 n;
    public final boolean o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public i1(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var, long j2, long j3, int i2, ExoPlaybackException exoPlaybackException, boolean z, com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.x xVar, List list, com.google.android.exoplayer2.source.h0 h0Var2, boolean z2, int i3, j1 j1Var, long j4, long j5, long j6, boolean z3, boolean z4) {
        this.f17848a = c2Var;
        this.b = h0Var;
        this.f17849c = j2;
        this.f17850d = j3;
        this.f17851e = i2;
        this.f17852f = exoPlaybackException;
        this.f17853g = z;
        this.f17854h = m1Var;
        this.f17855i = xVar;
        this.f17856j = list;
        this.f17857k = h0Var2;
        this.f17858l = z2;
        this.f17859m = i3;
        this.n = j1Var;
        this.q = j4;
        this.r = j5;
        this.s = j6;
        this.o = z3;
        this.p = z4;
    }

    public static i1 i(com.google.android.exoplayer2.trackselection.x xVar) {
        com.google.android.exoplayer2.source.m1 m1Var = com.google.android.exoplayer2.source.m1.f18638d;
        ImmutableList immutableListM = ImmutableList.m();
        j1 j1Var = j1.f17873d;
        z1 z1Var = c2.f17121a;
        com.google.android.exoplayer2.source.h0 h0Var = t;
        return new i1(z1Var, h0Var, -9223372036854775807L, 0L, 1, null, false, m1Var, xVar, immutableListM, h0Var, false, 0, j1Var, 0L, 0L, 0L, false, false);
    }

    public final i1 a(com.google.android.exoplayer2.source.h0 h0Var) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, this.f17851e, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, h0Var, this.f17858l, this.f17859m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final i1 b(com.google.android.exoplayer2.source.h0 h0Var, long j2, long j3, long j4, long j5, com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.x xVar, List list) {
        return new i1(this.f17848a, h0Var, j3, j4, this.f17851e, this.f17852f, this.f17853g, m1Var, xVar, list, this.f17857k, this.f17858l, this.f17859m, this.n, this.q, j5, j2, this.o, this.p);
    }

    public final i1 c(boolean z) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, this.f17851e, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, this.f17858l, this.f17859m, this.n, this.q, this.r, this.s, z, this.p);
    }

    public final i1 d(int i2, boolean z) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, this.f17851e, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, z, i2, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final i1 e(ExoPlaybackException exoPlaybackException) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, this.f17851e, exoPlaybackException, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, this.f17858l, this.f17859m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final i1 f(j1 j1Var) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, this.f17851e, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, this.f17858l, this.f17859m, j1Var, this.q, this.r, this.s, this.o, this.p);
    }

    public final i1 g(int i2) {
        return new i1(this.f17848a, this.b, this.f17849c, this.f17850d, i2, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, this.f17858l, this.f17859m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final i1 h(c2 c2Var) {
        return new i1(c2Var, this.b, this.f17849c, this.f17850d, this.f17851e, this.f17852f, this.f17853g, this.f17854h, this.f17855i, this.f17856j, this.f17857k, this.f17858l, this.f17859m, this.n, this.q, this.r, this.s, this.o, this.p);
    }
}
