package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Looper;
import com.google.android.exoplayer2.c2;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.x0 f18968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.v0 f18969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.i f18970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.core.b0 f18971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.w f18973m;
    public final int n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public com.google.android.exoplayer2.upstream.q s;

    public z0(com.google.android.exoplayer2.x0 x0Var, com.google.android.exoplayer2.upstream.i iVar, androidx.camera.core.b0 b0Var, com.google.android.exoplayer2.drm.g gVar, com.google.android.exoplayer2.upstream.w wVar, int i2) {
        com.google.android.exoplayer2.v0 v0Var = x0Var.b;
        v0Var.getClass();
        this.f18969i = v0Var;
        this.f18968h = x0Var;
        this.f18970j = iVar;
        this.f18971k = b0Var;
        this.f18972l = gVar;
        this.f18973m = wVar;
        this.n = i2;
        this.o = true;
        this.p = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        return this.f18968h;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        x0 x0Var = (x0) e0Var;
        if (x0Var.v) {
            for (d1 d1Var : x0Var.s) {
                d1Var.h();
                i.c cVar = d1Var.f18248h;
                if (cVar != null) {
                    cVar.I(d1Var.f18245e);
                    d1Var.f18248h = null;
                    d1Var.f18247g = null;
                }
            }
        }
        x0Var.f18952k.e(x0Var);
        x0Var.p.removeCallbacksAndMessages(null);
        x0Var.q = null;
        x0Var.L = true;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        com.google.android.exoplayer2.upstream.j jVarCreateDataSource = this.f18970j.createDataSource();
        com.google.android.exoplayer2.upstream.q qVar = this.s;
        if (qVar != null) {
            jVarCreateDataSource.C(qVar);
        }
        com.google.android.exoplayer2.v0 v0Var = this.f18969i;
        Uri uri = v0Var.f19772a;
        com.google.android.exoplayer2.util.c.j(this.f18151g);
        return new x0(uri, jVarCreateDataSource, new org.jose4j.jwa.e((com.google.android.exoplayer2.extractor.h) this.f18971k.b, 10), this.f18972l, new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) this.f18148d.f4174c, 0, h0Var), this.f18973m, g(h0Var), this, nVar, v0Var.f19774d, this.n);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void d() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.s = qVar;
        com.google.android.exoplayer2.drm.g gVar = this.f18972l;
        gVar.b();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        com.google.android.exoplayer2.analytics.x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        gVar.c(looperMyLooper, xVar);
        v();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void r() {
        this.f18972l.release();
    }

    public final void v() {
        c2 k1Var = new k1(this.p, this.q, this.r, this.f18968h);
        if (this.o) {
            k1Var = new v(k1Var, 1);
        }
        p(k1Var);
    }

    public final void w(long j2, boolean z, boolean z2) {
        if (j2 == -9223372036854775807L) {
            j2 = this.p;
        }
        if (!this.o && this.p == j2 && this.q == z && this.r == z2) {
            return;
        }
        this.p = j2;
        this.q = z;
        this.r = z2;
        this.o = false;
        v();
    }
}
