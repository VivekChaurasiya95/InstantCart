package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Looper;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.k1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f18480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v0 f18481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f18482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f18485m;
    public final boolean n;
    public final int o;
    public final com.google.android.exoplayer2.source.hls.playlist.c p;
    public final long q;
    public final x0 r;
    public u0 s;
    public com.google.android.exoplayer2.upstream.q t;

    static {
        m0.a("goog.exo.hls");
    }

    public m(x0 x0Var, d dVar, c cVar, com.moengage.core.internal.utils.a aVar, com.google.android.exoplayer2.drm.g gVar, w wVar, com.google.android.exoplayer2.source.hls.playlist.c cVar2, long j2, boolean z, int i2) {
        v0 v0Var = x0Var.b;
        v0Var.getClass();
        this.f18481i = v0Var;
        this.r = x0Var;
        this.s = x0Var.f19914c;
        this.f18482j = dVar;
        this.f18480h = cVar;
        this.f18483k = aVar;
        this.f18484l = gVar;
        this.f18485m = wVar;
        this.p = cVar2;
        this.q = j2;
        this.n = z;
        this.o = i2;
    }

    public static com.google.android.exoplayer2.source.hls.playlist.e v(long j2, List list) {
        com.google.android.exoplayer2.source.hls.playlist.e eVar = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.google.android.exoplayer2.source.hls.playlist.e eVar2 = (com.google.android.exoplayer2.source.hls.playlist.e) list.get(i2);
            long j3 = eVar2.f18527e;
            if (j3 > j2 || !eVar2.f18518l) {
                if (j3 > j2) {
                    break;
                }
            } else {
                eVar = eVar2;
            }
        }
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final x0 a() {
        return this.r;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        l lVar = (l) e0Var;
        lVar.b.f18509e.remove(lVar);
        for (r rVar : lVar.s) {
            if (rVar.D) {
                for (q qVar : rVar.v) {
                    qVar.h();
                    i.c cVar = qVar.f18248h;
                    if (cVar != null) {
                        cVar.I(qVar.f18245e);
                        qVar.f18248h = null;
                        qVar.f18247g = null;
                    }
                }
            }
            rVar.f18587j.e(rVar);
            rVar.r.removeCallbacksAndMessages(null);
            rVar.H = true;
            rVar.s.clear();
        }
        lVar.p = null;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        com.android.volley.toolbox.d dVarG = g(h0Var);
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) this.f18148d.f4174c, 0, h0Var);
        com.google.android.exoplayer2.upstream.q qVar = this.t;
        x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        return new l(this.f18480h, this.p, this.f18482j, qVar, this.f18484l, jVar, this.f18485m, dVarG, nVar, this.f18483k, this.n, this.o, xVar);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void d() throws IOException {
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.p;
        com.google.android.exoplayer2.upstream.h0 h0Var = cVar.f18511g;
        if (h0Var != null) {
            h0Var.a();
        }
        Uri uri = cVar.f18515k;
        if (uri != null) {
            com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) cVar.f18508d.get(uri);
            bVar.b.a();
            IOException iOException = bVar.f18504j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.t = qVar;
        com.google.android.exoplayer2.drm.g gVar = this.f18484l;
        gVar.b();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        gVar.c(looperMyLooper, xVar);
        com.android.volley.toolbox.d dVarG = g(null);
        Uri uri = this.f18481i.f19772a;
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.p;
        cVar.getClass();
        cVar.f18512h = com.google.android.exoplayer2.util.x.l(null);
        cVar.f18510f = dVarG;
        cVar.f18513i = this;
        k0 k0Var = new k0(((com.google.android.exoplayer2.upstream.i) cVar.f18506a.f18442a).createDataSource(), uri, 4, cVar.b.r());
        com.google.android.exoplayer2.util.c.i(cVar.f18511g == null);
        com.google.android.exoplayer2.upstream.h0 h0Var = new com.google.android.exoplayer2.upstream.h0("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        cVar.f18511g = h0Var;
        w wVar = cVar.f18507c;
        int i2 = k0Var.f19593c;
        h0Var.f(k0Var, cVar, wVar.c(i2));
        dVarG.p(new u(k0Var.b), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void r() {
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.p;
        cVar.f18515k = null;
        cVar.f18516l = null;
        cVar.f18514j = null;
        cVar.n = -9223372036854775807L;
        cVar.f18511g.e(null);
        cVar.f18511g = null;
        HashMap map = cVar.f18508d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((com.google.android.exoplayer2.source.hls.playlist.b) it.next()).b.e(null);
        }
        cVar.f18512h.removeCallbacksAndMessages(null);
        cVar.f18512h = null;
        map.clear();
        this.f18484l.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(com.google.android.exoplayer2.source.hls.playlist.j jVar) {
        long j2;
        k1 k1Var;
        long j3;
        long jD;
        long j4;
        boolean z = jVar.p;
        boolean z2 = jVar.f18541g;
        ImmutableList immutableList = jVar.r;
        long j5 = jVar.u;
        long jD2 = jVar.f18539e;
        int i2 = jVar.f18538d;
        long j6 = jVar.f18542h;
        long jO = z ? com.google.android.exoplayer2.util.x.O(j6) : -9223372036854775807L;
        long j7 = (i2 == 2 || i2 == 1) ? jO : -9223372036854775807L;
        com.google.android.exoplayer2.source.hls.playlist.c cVar = this.p;
        com.google.android.exoplayer2.source.hls.playlist.m mVar = cVar.f18514j;
        mVar.getClass();
        com.moengage.core.internal.utils.a aVar = new com.moengage.core.internal.utils.a(27);
        new com.google.android.exoplayer2.source.hls.playlist.d(mVar.f18565a, mVar.b, mVar.f18556e, mVar.f18557f, mVar.f18558g, mVar.f18559h, mVar.f18560i, mVar.f18561j, mVar.f18562k, mVar.f18566c, mVar.f18563l, mVar.f18564m);
        if (cVar.f18517m) {
            com.google.android.exoplayer2.source.hls.playlist.i iVar = jVar.v;
            long j8 = j6 - cVar.n;
            boolean z3 = jVar.o;
            long j9 = z3 ? j8 + j5 : -9223372036854775807L;
            long jD3 = jVar.p ? com.google.android.exoplayer2.util.x.D(com.google.android.exoplayer2.util.x.s(this.q)) - (j6 + j5) : 0L;
            long j10 = this.s.f19320a;
            if (j10 != -9223372036854775807L) {
                jD = com.google.android.exoplayer2.util.x.D(j10);
            } else {
                if (jD2 != -9223372036854775807L) {
                    j3 = j5 - jD2;
                } else {
                    j3 = iVar.f18536d;
                    if (j3 == -9223372036854775807L || jVar.n == -9223372036854775807L) {
                        j3 = iVar.f18535c;
                        if (j3 == -9223372036854775807L) {
                            j3 = 3 * jVar.f18547m;
                        }
                    }
                }
                jD = j3 + jD3;
            }
            long j11 = j5 + jD3;
            long j12 = com.google.android.exoplayer2.util.x.j(jD, jD3, j11);
            u0 u0Var = this.r.f19914c;
            boolean z4 = u0Var.f19322d == -3.4028235E38f && u0Var.f19323e == -3.4028235E38f && iVar.f18535c == -9223372036854775807L && iVar.f18536d == -9223372036854775807L;
            long jO2 = com.google.android.exoplayer2.util.x.O(j12);
            this.s = new u0(jO2, -9223372036854775807L, -9223372036854775807L, z4 ? 1.0f : this.s.f19322d, z4 ? 1.0f : this.s.f19323e);
            if (jD2 == -9223372036854775807L) {
                jD2 = j11 - com.google.android.exoplayer2.util.x.D(jO2);
            }
            if (z2) {
                j4 = jD2;
            } else {
                com.google.android.exoplayer2.source.hls.playlist.e eVarV = v(jD2, jVar.s);
                if (eVarV != null) {
                    j4 = eVarV.f18527e;
                } else if (immutableList.isEmpty()) {
                    j4 = 0;
                } else {
                    com.google.android.exoplayer2.source.hls.playlist.g gVar = (com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(com.google.android.exoplayer2.util.x.d(immutableList, Long.valueOf(jD2), true));
                    com.google.android.exoplayer2.source.hls.playlist.e eVarV2 = v(jD2, gVar.f18523m);
                    j4 = eVarV2 != null ? eVarV2.f18527e : gVar.f18527e;
                }
            }
            k1Var = new k1(j7, jO, j9, jVar.u, j8, j4, true, !z3, i2 == 2 && jVar.f18540f, aVar, this.r, this.s);
        } else {
            if (jD2 == -9223372036854775807L || immutableList.isEmpty()) {
                j2 = 0;
            } else {
                if (!z2 && jD2 != j5) {
                    jD2 = ((com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(com.google.android.exoplayer2.util.x.d(immutableList, Long.valueOf(jD2), true))).f18527e;
                }
                j2 = jD2;
            }
            long j13 = jVar.u;
            k1Var = new k1(j7, jO, j13, j13, 0L, j2, true, false, true, aVar, this.r, null);
        }
        p(k1Var);
    }
}
