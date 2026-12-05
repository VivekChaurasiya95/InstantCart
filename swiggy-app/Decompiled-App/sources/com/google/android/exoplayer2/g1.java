package com.google.android.exoplayer2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.b0 f17819a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17822e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17820c = new ArrayList();
    public final Object b = new Object();

    public g1(com.google.android.exoplayer2.source.j0 j0Var, boolean z) {
        this.f17819a = new com.google.android.exoplayer2.source.b0(j0Var, z);
    }

    @Override // com.google.android.exoplayer2.d1
    public final Object a() {
        return this.b;
    }

    @Override // com.google.android.exoplayer2.d1
    public final c2 b() {
        return this.f17819a.o;
    }
}
