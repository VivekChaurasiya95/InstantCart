package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements com.google.android.exoplayer2.upstream.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18921a;
    public final com.google.android.exoplayer2.upstream.o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.jose4j.jwa.e f18922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f18923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f18924e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f18926g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.m f18929j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d1 f18931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f18932m;
    public final /* synthetic */ x0 n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.m f18925f = new com.google.android.exoplayer2.extractor.m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18927h = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f18930k = -1;

    public u0(x0 x0Var, Uri uri, com.google.android.exoplayer2.upstream.j jVar, org.jose4j.jwa.e eVar, x0 x0Var2, androidx.camera.camera2.internal.compat.workaround.f fVar) {
        this.n = x0Var;
        this.f18921a = uri;
        this.b = new com.google.android.exoplayer2.upstream.o0(jVar);
        this.f18922c = eVar;
        this.f18923d = x0Var2;
        this.f18924e = fVar;
        u.f18918d.getAndIncrement();
        this.f18929j = a(0L);
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.f18926g = true;
    }

    public final com.google.android.exoplayer2.upstream.m a(long j2) {
        Map map = Collections.EMPTY_MAP;
        String str = this.n.f18950i;
        Map map2 = x0.M;
        Uri uri = this.f18921a;
        com.google.android.exoplayer2.util.c.k(uri, "The uri must be set.");
        return new com.google.android.exoplayer2.upstream.m(uri, 0L, 1, null, map2, j2, -1L, str, 6);
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        com.google.android.exoplayer2.upstream.j tVar;
        int i2;
        int iF = 0;
        while (iF == 0 && !this.f18926g) {
            try {
                long j2 = this.f18925f.f17312a;
                com.google.android.exoplayer2.upstream.m mVarA = a(j2);
                this.f18929j = mVarA;
                long jU = this.b.u(mVarA);
                this.f18930k = jU;
                if (jU != -1) {
                    this.f18930k = jU + j2;
                }
                this.n.r = IcyHeaders.a(this.b.f19636a.k());
                com.google.android.exoplayer2.upstream.o0 o0Var = this.b;
                IcyHeaders icyHeaders = this.n.r;
                if (icyHeaders == null || (i2 = icyHeaders.f17977f) == -1) {
                    tVar = o0Var;
                } else {
                    tVar = new t(o0Var, i2, this);
                    d1 d1VarC = this.n.C(new w0(0, true));
                    this.f18931l = d1VarC;
                    d1VarC.b(x0.N);
                }
                this.f18922c.y(tVar, this.f18921a, this.b.f19636a.k(), j2, this.f18930k, this.f18923d);
                if (this.n.r != null) {
                    com.google.android.exoplayer2.extractor.j jVar = (com.google.android.exoplayer2.extractor.j) this.f18922c.f90186c;
                    if (jVar instanceof com.google.android.exoplayer2.extractor.mp3.e) {
                        ((com.google.android.exoplayer2.extractor.mp3.e) jVar).q = true;
                    }
                }
                if (this.f18927h) {
                    org.jose4j.jwa.e eVar = this.f18922c;
                    long j3 = this.f18928i;
                    com.google.android.exoplayer2.extractor.j jVar2 = (com.google.android.exoplayer2.extractor.j) eVar.f90186c;
                    jVar2.getClass();
                    jVar2.a(j2, j3);
                    this.f18927h = false;
                }
                while (iF == 0 && !this.f18926g) {
                    try {
                        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f18924e;
                        synchronized (fVar) {
                            while (!fVar.f1037a) {
                                try {
                                    fVar.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        org.jose4j.jwa.e eVar2 = this.f18922c;
                        com.google.android.exoplayer2.extractor.m mVar = this.f18925f;
                        com.google.android.exoplayer2.extractor.j jVar3 = (com.google.android.exoplayer2.extractor.j) eVar2.f90186c;
                        jVar3.getClass();
                        com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) eVar2.f90187d;
                        gVar.getClass();
                        iF = jVar3.f(gVar, mVar);
                        com.google.android.exoplayer2.extractor.g gVar2 = (com.google.android.exoplayer2.extractor.g) this.f18922c.f90187d;
                        long j4 = gVar2 != null ? gVar2.f17291d : -1L;
                        if (j4 > this.n.f18951j + j2) {
                            androidx.camera.camera2.internal.compat.workaround.f fVar2 = this.f18924e;
                            synchronized (fVar2) {
                                fVar2.f1037a = false;
                            }
                            x0 x0Var = this.n;
                            x0Var.p.post(x0Var.o);
                            j2 = j4;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iF == 1) {
                    iF = 0;
                } else {
                    com.google.android.exoplayer2.extractor.g gVar3 = (com.google.android.exoplayer2.extractor.g) this.f18922c.f90187d;
                    if ((gVar3 != null ? gVar3.f17291d : -1L) != -1) {
                        this.f18925f.f17312a = gVar3 != null ? gVar3.f17291d : -1L;
                    }
                }
                in.swiggy.android.dovoucher.di.a.g(this.b);
            } catch (Throwable th2) {
                if (iF != 1) {
                    com.google.android.exoplayer2.extractor.g gVar4 = (com.google.android.exoplayer2.extractor.g) this.f18922c.f90187d;
                    if ((gVar4 != null ? gVar4.f17291d : -1L) != -1) {
                        this.f18925f.f17312a = gVar4 != null ? gVar4.f17291d : -1L;
                    }
                }
                in.swiggy.android.dovoucher.di.a.g(this.b);
                throw th2;
            }
        }
    }
}
