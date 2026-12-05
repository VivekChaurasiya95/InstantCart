package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.u;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18195a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.i f18196c = new com.google.android.exoplayer2.extractor.i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o0 f18197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f18198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18199f;

    public c(int i2, int i3, o0 o0Var) {
        this.f18195a = i3;
        this.b = o0Var;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) {
        v vVar = this.f18198e;
        int i3 = x.f19759a;
        return vVar.d(gVar, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void b(o0 o0Var) {
        o0 o0Var2 = this.b;
        if (o0Var2 != null) {
            o0Var = o0Var.c(o0Var2);
        }
        this.f18197d = o0Var;
        v vVar = this.f18198e;
        int i2 = x.f19759a;
        vVar.b(o0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        v vVar = this.f18198e;
        int i3 = x.f19759a;
        vVar.c(i2, aVar);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void e(long j2, int i2, int i3, int i4, u uVar) {
        long j3 = this.f18199f;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            this.f18198e = this.f18196c;
        }
        v vVar = this.f18198e;
        int i5 = x.f19759a;
        vVar.e(j2, i2, i3, i4, uVar);
    }
}
