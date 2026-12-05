package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.android.volley.toolbox.d;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.source.dash.h;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.k1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.android.exoplayer2.upstream.q;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.common.base.n;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.google.android.exoplayer2.source.a implements d0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f18862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x0 f18863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f18864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f18865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18866m;
    public final g n;
    public final w o;
    public final long p;
    public final d q;
    public final j0 r;
    public final ArrayList s;
    public j t;
    public h0 u;
    public i0 v;
    public q w;
    public long x;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.c y;
    public Handler z;

    static {
        m0.a("goog.exo.smoothstreaming");
    }

    public c(x0 x0Var, i iVar, j0 j0Var, h hVar, com.moengage.core.internal.utils.a aVar, g gVar, w wVar, long j2) {
        this.f18863j = x0Var;
        v0 v0Var = x0Var.b;
        v0Var.getClass();
        Uri uriWithAppendedPath = v0Var.f19772a;
        this.y = null;
        if (uriWithAppendedPath.equals(Uri.EMPTY)) {
            uriWithAppendedPath = null;
        } else {
            int i2 = x.f19759a;
            String path = uriWithAppendedPath.getPath();
            if (path != null) {
                Matcher matcher = x.f19767j.matcher(n.f(path));
                if (matcher.matches() && matcher.group(1) == null) {
                    uriWithAppendedPath = Uri.withAppendedPath(uriWithAppendedPath, "Manifest");
                }
            }
        }
        this.f18862i = uriWithAppendedPath;
        this.f18864k = iVar;
        this.r = j0Var;
        this.f18865l = hVar;
        this.f18866m = aVar;
        this.n = gVar;
        this.o = wVar;
        this.p = j2;
        this.q = g(null);
        this.f18861h = false;
        this.s = new ArrayList();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final x0 a() {
        return this.f18863j;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        b bVar = (b) e0Var;
        for (com.google.android.exoplayer2.source.chunk.g gVar : bVar.f18860m) {
            gVar.A(null);
        }
        bVar.f18858k = null;
        this.s.remove(e0Var);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(com.google.android.exoplayer2.source.h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        d dVarG = g(h0Var);
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) this.f18148d.f4174c, 0, h0Var);
        b bVar = new b(this.y, this.f18865l, this.w, this.f18866m, this.n, jVar, this.o, dVarG, this.v, nVar);
        this.s.add(bVar);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void d() {
        this.v.a();
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(f0 f0Var, long j2, long j3, boolean z) {
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.o.getClass();
        this.q.h(uVar, k0Var.f19593c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(f0 f0Var, long j2, long j3) {
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.o.getClass();
        this.q.j(uVar, k0Var.f19593c);
        this.y = (com.google.android.exoplayer2.source.smoothstreaming.manifest.c) k0Var.f19596f;
        this.x = j2 - j3;
        v();
        if (this.y.f18883d) {
            this.z.postDelayed(new com.appsflyer.internal.i(this, 8), Math.max(0L, (this.x + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(q qVar) {
        this.w = qVar;
        g gVar = this.n;
        gVar.b();
        Looper looperMyLooper = Looper.myLooper();
        com.google.android.exoplayer2.analytics.x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        gVar.c(looperMyLooper, xVar);
        if (this.f18861h) {
            this.v = new w();
            v();
            return;
        }
        this.t = this.f18864k.createDataSource();
        h0 h0Var = new h0("SsMediaSource");
        this.u = h0Var;
        this.v = h0Var;
        this.z = x.l(null);
        w();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void r() {
        this.y = this.f18861h ? this.y : null;
        this.t = null;
        this.x = 0L;
        h0 h0Var = this.u;
        if (h0Var != null) {
            h0Var.e(null);
            this.u = null;
        }
        Handler handler = this.z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.z = null;
        }
        this.n.release();
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        int i3 = k0Var.f19593c;
        this.o.getClass();
        if (!(iOException instanceof ParserException) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof HttpDataSource$CleartextNotPermittedException) && !(iOException instanceof Loader$UnexpectedLoaderException)) {
            Throwable cause = iOException;
            while (true) {
                if (cause == null) {
                    jMin = Math.min((i2 - 1) * 1000, 5000);
                    break;
                }
                if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f19484a == 2008) {
                    jMin = -9223372036854775807L;
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            jMin = -9223372036854775807L;
            break;
        }
        com.caverock.androidsvg.n nVar = jMin == -9223372036854775807L ? h0.f19585f : new com.caverock.androidsvg.n(jMin, 0, false);
        this.q.n(uVar, i3, iOException, !nVar.a());
        return nVar;
    }

    public final void v() {
        k1 k1Var;
        char c2;
        char c3 = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                break;
            }
            b bVar = (b) arrayList.get(i2);
            com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar = this.y;
            bVar.f18859l = cVar;
            for (com.google.android.exoplayer2.source.chunk.g gVar : bVar.f18860m) {
                a aVar = (a) gVar.f18224e;
                com.google.android.exoplayer2.source.smoothstreaming.manifest.b[] bVarArr = aVar.f18846f.f18885f;
                int i3 = aVar.b;
                com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar2 = bVarArr[i3];
                int i4 = bVar2.f18878k;
                long[] jArr = bVar2.o;
                com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar3 = cVar.f18885f[i3];
                if (i4 == 0 || bVar3.f18878k == 0) {
                    aVar.f18847g += i4;
                } else {
                    int i5 = i4 - 1;
                    long jB = bVar2.b(i5) + jArr[i5];
                    long j2 = bVar3.o[0];
                    int i6 = aVar.f18847g;
                    if (jB <= j2) {
                        aVar.f18847g = i6 + i4;
                    } else {
                        aVar.f18847g = x.e(jArr, j2, true) + i6;
                    }
                }
                aVar.f18846f = cVar;
            }
            bVar.f18858k.j(bVar);
            i2++;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.b[] bVarArr2 = this.y.f18885f;
        int length = bVarArr2.length;
        long jMax = Long.MIN_VALUE;
        int i7 = 0;
        long jMax2 = Long.MAX_VALUE;
        while (i7 < length) {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.b bVar4 = bVarArr2[i7];
            int i8 = bVar4.f18878k;
            long[] jArr2 = bVar4.o;
            if (i8 > 0) {
                c2 = c3;
                jMax2 = Math.min(jMax2, jArr2[c2]);
                int i9 = bVar4.f18878k - 1;
                jMax = Math.max(jMax, bVar4.b(i9) + jArr2[i9]);
            } else {
                c2 = c3;
            }
            i7++;
            c3 = c2;
            bVarArr2 = bVarArr2;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar2 = this.y;
        if (jMax2 == Long.MAX_VALUE) {
            long j3 = cVar2.f18883d ? -9223372036854775807L : 0L;
            com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar3 = this.y;
            boolean z = cVar3.f18883d;
            k1Var = new k1(j3, 0L, 0L, 0L, true, z, z, cVar3, this.f18863j);
        } else if (cVar2.f18883d) {
            long j4 = cVar2.f18887h;
            if (j4 != -9223372036854775807L && j4 > 0) {
                jMax2 = Math.max(jMax2, jMax - j4);
            }
            long j5 = jMax2;
            long j6 = jMax - j5;
            long jD = j6 - x.D(this.p);
            if (jD < 5000000) {
                jD = Math.min(5000000L, j6 / 2);
            }
            k1Var = new k1(-9223372036854775807L, j6, j5, jD, true, true, true, this.y, this.f18863j);
        } else {
            long j7 = cVar2.f18886g;
            if (j7 == -9223372036854775807L) {
                j7 = jMax - jMax2;
            }
            long j8 = j7;
            long j9 = jMax2;
            k1Var = new k1(-9223372036854775807L, -9223372036854775807L, j9 + j8, j8, j9, 0L, true, false, false, this.y, this.f18863j, null);
        }
        p(k1Var);
    }

    public final void w() {
        if (this.u.c()) {
            return;
        }
        k0 k0Var = new k0(this.t, this.f18862i, 4, this.r);
        h0 h0Var = this.u;
        w wVar = this.o;
        int i2 = k0Var.f19593c;
        h0Var.f(k0Var, this, wVar.c(i2));
        this.q.p(new u(k0Var.b), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
