package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.google.android.exoplayer2.upstream.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18716a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.b0 f18717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.l f18718d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f18720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f18721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f18722h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile long f18724j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f18719e = com.google.android.exoplayer2.util.x.l(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f18723i = -9223372036854775807L;

    public f(int i2, t tVar, androidx.camera.core.b0 b0Var, com.google.android.exoplayer2.extractor.l lVar, d dVar) {
        this.f18716a = i2;
        this.b = tVar;
        this.f18717c = b0Var;
        this.f18718d = lVar;
        this.f18720f = dVar;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.f18722h = true;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() throws Throwable {
        Throwable th;
        e eVar = null;
        try {
            e eVarJ = this.f18720f.j(this.f18716a);
            try {
                this.f18719e.post(new androidx.camera.camera2.internal.compat.g(22, this, eVarJ.a(), eVarJ));
                com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(eVarJ, 0L, -1L);
                g gVar2 = new g(this.b.f18809a, this.f18716a);
                this.f18721g = gVar2;
                gVar2.d(this.f18718d);
                while (!this.f18722h) {
                    if (this.f18723i != -9223372036854775807L) {
                        this.f18721g.a(this.f18724j, this.f18723i);
                        this.f18723i = -9223372036854775807L;
                    }
                    if (this.f18721g.f(gVar, new com.google.android.exoplayer2.extractor.m()) == -1) {
                        break;
                    }
                }
                in.swiggy.android.dovoucher.di.a.g(eVarJ);
            } catch (Throwable th2) {
                th = th2;
                eVar = eVarJ;
                in.swiggy.android.dovoucher.di.a.g(eVar);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
