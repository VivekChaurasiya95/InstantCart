package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f18190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f18191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f18192m;
    public int[] n;

    public a(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, int i2, Object obj, long j2, long j3, long j4, long j5, long j6) {
        super(jVar, mVar, o0Var, i2, obj, j2, j3, j6);
        this.f18190k = j4;
        this.f18191l = j5;
    }

    public final int c(int i2) {
        int[] iArr = this.n;
        com.google.android.exoplayer2.util.c.j(iArr);
        return iArr[i2];
    }
}
