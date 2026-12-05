package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f18233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f18234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f18236m;

    public j(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, int i2, Object obj, d dVar) {
        super(jVar, mVar, 2, o0Var, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.f18233j = dVar;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.f18236m = true;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        if (this.f18235l == 0) {
            this.f18233j.a(this.f18234k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            com.google.android.exoplayer2.upstream.m mVarC = this.b.c(this.f18235l);
            com.google.android.exoplayer2.upstream.o0 o0Var = this.f18216i;
            com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(o0Var, mVarC.f19616f, o0Var.u(mVarC));
            while (!this.f18236m) {
                try {
                    int iF = this.f18233j.f18201a.f(gVar, d.f18200j);
                    boolean z = false;
                    com.google.android.exoplayer2.util.c.i(iF != 1);
                    if (iF == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f18235l = gVar.f17291d - this.b.f19616f;
                    throw th;
                }
            }
            this.f18235l = gVar.f17291d - this.b.f19616f;
            in.swiggy.android.dovoucher.di.a.g(this.f18216i);
        } catch (Throwable th2) {
            in.swiggy.android.dovoucher.di.a.g(this.f18216i);
            throw th2;
        }
    }
}
