package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.google.android.exoplayer2.v1;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements e0, com.google.android.exoplayer2.extractor.l, com.google.android.exoplayer2.upstream.d0, com.google.android.exoplayer2.upstream.g0, c1 {
    public static final Map M;
    public static final com.google.android.exoplayer2.o0 N;
    public boolean A;
    public boolean C;
    public boolean D;
    public int E;
    public long G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18943a;
    public final com.google.android.exoplayer2.upstream.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.w f18945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.android.volley.toolbox.d f18946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z0 f18948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18951j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final org.jose4j.jwa.e f18953l;
    public final t0 n;
    public final t0 o;
    public d0 q;
    public IcyHeaders r;
    public boolean u;
    public boolean v;
    public boolean w;
    public androidx.appcompat.view.f x;
    public com.google.android.exoplayer2.extractor.s y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.h0 f18952k = new com.google.android.exoplayer2.upstream.h0("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f18954m = new androidx.camera.camera2.internal.compat.workaround.f();
    public final Handler p = com.google.android.exoplayer2.util.x.l(null);
    public w0[] t = new w0[0];
    public d1[] s = new d1[0];
    public long H = -9223372036854775807L;
    public long F = -1;
    public long z = -9223372036854775807L;
    public int B = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        M = Collections.unmodifiableMap(map);
        com.google.android.exoplayer2.n0 n0Var = new com.google.android.exoplayer2.n0();
        n0Var.f18058a = "icy";
        n0Var.f18067k = "application/x-icy";
        N = new com.google.android.exoplayer2.o0(n0Var);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.exoplayer2.source.t0] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.exoplayer2.source.t0] */
    public x0(Uri uri, com.google.android.exoplayer2.upstream.j jVar, org.jose4j.jwa.e eVar, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar2, com.google.android.exoplayer2.upstream.w wVar, com.android.volley.toolbox.d dVar, z0 z0Var, com.google.android.exoplayer2.upstream.n nVar, String str, int i2) {
        this.f18943a = uri;
        this.b = jVar;
        this.f18944c = gVar;
        this.f18947f = jVar2;
        this.f18945d = wVar;
        this.f18946e = dVar;
        this.f18948g = z0Var;
        this.f18949h = nVar;
        this.f18950i = str;
        this.f18951j = i2;
        this.f18953l = eVar;
        final int i3 = 0;
        this.n = new Runnable(this) { // from class: com.google.android.exoplayer2.source.t0
            public final /* synthetic */ x0 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                x0 x0Var = this.b;
                switch (i4) {
                    case 0:
                        x0Var.z();
                        break;
                    default:
                        if (!x0Var.L) {
                            d0 d0Var = x0Var.q;
                            d0Var.getClass();
                            d0Var.j(x0Var);
                        }
                        break;
                }
            }
        };
        final int i4 = 1;
        this.o = new Runnable(this) { // from class: com.google.android.exoplayer2.source.t0
            public final /* synthetic */ x0 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                x0 x0Var = this.b;
                switch (i5) {
                    case 0:
                        x0Var.z();
                        break;
                    default:
                        if (!x0Var.L) {
                            d0 d0Var = x0Var.q;
                            d0Var.getClass();
                            d0Var.j(x0Var);
                        }
                        break;
                }
            }
        };
    }

    public final void A(int i2) {
        a();
        androidx.appcompat.view.f fVar = this.x;
        boolean[] zArr = (boolean[]) fVar.f371e;
        if (zArr[i2]) {
            return;
        }
        com.google.android.exoplayer2.o0 o0Var = ((m1) fVar.b).a(i2).f18630c[0];
        this.f18946e.b(com.google.android.exoplayer2.util.m.h(o0Var.f18089l), o0Var, 0, null, this.G);
        zArr[i2] = true;
    }

    public final void B(int i2) {
        a();
        boolean[] zArr = (boolean[]) this.x.f369c;
        if (this.I && zArr[i2] && !this.s[i2].s(false)) {
            this.H = 0L;
            this.I = false;
            this.D = true;
            this.G = 0L;
            this.J = 0;
            for (d1 d1Var : this.s) {
                d1Var.z(false);
            }
            d0 d0Var = this.q;
            d0Var.getClass();
            d0Var.j(this);
        }
    }

    public final d1 C(w0 w0Var) {
        int length = this.s.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (w0Var.equals(this.t[i2])) {
                return this.s[i2];
            }
        }
        com.google.android.exoplayer2.drm.g gVar = this.f18944c;
        gVar.getClass();
        d1 d1Var = new d1(this.f18949h, gVar, this.f18947f);
        d1Var.f18246f = this;
        int i3 = length + 1;
        w0[] w0VarArr = (w0[]) Arrays.copyOf(this.t, i3);
        w0VarArr[length] = w0Var;
        int i4 = com.google.android.exoplayer2.util.x.f19759a;
        this.t = w0VarArr;
        d1[] d1VarArr = (d1[]) Arrays.copyOf(this.s, i3);
        d1VarArr[length] = d1Var;
        this.s = d1VarArr;
        return d1Var;
    }

    public final void D() {
        u0 u0Var = new u0(this, this.f18943a, this.b, this.f18953l, this, this.f18954m);
        if (this.v) {
            com.google.android.exoplayer2.util.c.i(u());
            long j2 = this.z;
            if (j2 != -9223372036854775807L && this.H > j2) {
                this.K = true;
                this.H = -9223372036854775807L;
                return;
            }
            com.google.android.exoplayer2.extractor.s sVar = this.y;
            sVar.getClass();
            long j3 = sVar.e(this.H).f17526a.b;
            long j4 = this.H;
            u0Var.f18925f.f17312a = j3;
            u0Var.f18928i = j4;
            u0Var.f18927h = true;
            u0Var.f18932m = false;
            for (d1 d1Var : this.s) {
                d1Var.t = this.H;
            }
            this.H = -9223372036854775807L;
        }
        this.J = n();
        this.f18952k.f(u0Var, this, this.f18945d.c(this.B));
        this.f18946e.p(new u(u0Var.f18929j), 1, -1, null, 0, null, u0Var.f18928i, this.z);
    }

    public final boolean E() {
        return this.D || u();
    }

    public final void a() {
        com.google.android.exoplayer2.util.c.i(this.v);
        this.x.getClass();
        this.y.getClass();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        a();
        if (!this.y.h()) {
            return 0L;
        }
        com.google.android.exoplayer2.extractor.r rVarE = this.y.e(j2);
        return v1Var.a(j2, rVarE.f17526a.f17535a, rVarE.b.f17535a);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        if (this.E == 0) {
            return Long.MIN_VALUE;
        }
        return s();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:1: B:25:0x0054->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b A[LOOP:2: B:30:0x0069->B:31:0x006b, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0051, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0062, please report this as an issue */
    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        com.google.android.exoplayer2.upstream.h0 h0Var;
        int i2;
        a();
        boolean[] zArr = (boolean[]) this.x.f369c;
        if (!this.y.h()) {
            j2 = 0;
        }
        this.D = false;
        this.G = j2;
        if (u()) {
            this.H = j2;
            return j2;
        }
        if (this.B == 7) {
            this.I = false;
            this.H = j2;
            this.K = false;
            h0Var = this.f18952k;
            if (h0Var.d()) {
                h0Var.f19587c = null;
                for (d1 d1Var : this.s) {
                    d1Var.z(false);
                }
                break;
                break;
            }
            for (d1 d1Var2 : this.s) {
                d1Var2.h();
            }
            h0Var.b();
            return j2;
        }
        int length = this.s.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (!this.s[i3].A(j2, false) && (zArr[i3] || !this.w)) {
                this.I = false;
                this.H = j2;
                this.K = false;
                h0Var = this.f18952k;
                if (h0Var.d()) {
                    h0Var.f19587c = null;
                    while (i2 < r0) {
                        d1Var.z(false);
                    }
                    break;
                }
                while (i < r2) {
                    d1Var2.h();
                }
                h0Var.b();
                return j2;
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        boolean z;
        if (!this.f18952k.d()) {
            return false;
        }
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f18954m;
        synchronized (fVar) {
            z = fVar.f1037a;
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.upstream.g0
    public final void f() {
        for (d1 d1Var : this.s) {
            d1Var.y();
        }
        org.jose4j.jwa.e eVar = this.f18953l;
        com.google.android.exoplayer2.extractor.j jVar = (com.google.android.exoplayer2.extractor.j) eVar.f90186c;
        if (jVar != null) {
            jVar.release();
            eVar.f90186c = null;
        }
        eVar.f90187d = null;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        if (!this.D) {
            return -9223372036854775807L;
        }
        if (!this.K && n() <= this.J) {
            return -9223372036854775807L;
        }
        this.D = false;
        return this.G;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.q = d0Var;
        this.f18954m.k();
        D();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        com.google.android.exoplayer2.trackselection.p pVar;
        a();
        androidx.appcompat.view.f fVar = this.x;
        m1 m1Var = (m1) fVar.b;
        boolean[] zArr3 = (boolean[]) fVar.f370d;
        int i2 = this.E;
        int i3 = 0;
        for (int i4 = 0; i4 < pVarArr.length; i4++) {
            e1 e1Var = e1VarArr[i4];
            if (e1Var != null && (pVarArr[i4] == null || !zArr[i4])) {
                int i5 = ((v0) e1Var).f18934a;
                com.google.android.exoplayer2.util.c.i(zArr3[i5]);
                this.E--;
                zArr3[i5] = false;
                e1VarArr[i4] = null;
            }
        }
        boolean z = !this.C ? j2 == 0 : i2 != 0;
        for (int i6 = 0; i6 < pVarArr.length; i6++) {
            if (e1VarArr[i6] == null && (pVar = pVarArr[i6]) != null) {
                com.google.android.exoplayer2.util.c.i(pVar.length() == 1);
                com.google.android.exoplayer2.util.c.i(pVar.f(0) == 0);
                int iB = m1Var.b(pVar.k());
                com.google.android.exoplayer2.util.c.i(!zArr3[iB]);
                this.E++;
                zArr3[iB] = true;
                e1VarArr[i6] = new v0(this, iB);
                zArr2[i6] = true;
                if (!z) {
                    d1 d1Var = this.s[iB];
                    z = (d1Var.A(j2, true) || d1Var.o() == 0) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.I = false;
            this.D = false;
            com.google.android.exoplayer2.upstream.h0 h0Var = this.f18952k;
            boolean zD = h0Var.d();
            d1[] d1VarArr = this.s;
            if (zD) {
                int length = d1VarArr.length;
                while (i3 < length) {
                    d1VarArr[i3].h();
                    i3++;
                }
                h0Var.b();
            } else {
                for (d1 d1Var2 : d1VarArr) {
                    d1Var2.z(false);
                }
            }
        } else if (z) {
            j2 = d(j2);
            while (i3 < e1VarArr.length) {
                if (e1VarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.C = true;
        return j2;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3, boolean z) {
        u0 u0Var = (u0) f0Var;
        com.google.android.exoplayer2.upstream.o0 o0Var = u0Var.b;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18945d.getClass();
        this.f18946e.h(uVar, 1, -1, null, 0, null, u0Var.f18928i, this.z);
        if (z) {
            return;
        }
        if (this.F == -1) {
            this.F = u0Var.f18930k;
        }
        for (d1 d1Var : this.s) {
            d1Var.z(false);
        }
        if (this.E > 0) {
            d0 d0Var = this.q;
            d0Var.getClass();
            d0Var.j(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() throws IOException {
        int iC = this.f18945d.c(this.B);
        com.google.android.exoplayer2.upstream.h0 h0Var = this.f18952k;
        IOException iOException = h0Var.f19587c;
        if (iOException != null) {
            throw iOException;
        }
        com.google.android.exoplayer2.upstream.e0 e0Var = h0Var.b;
        if (e0Var != null) {
            if (iC == Integer.MIN_VALUE) {
                iC = e0Var.f19564a;
            }
            IOException iOException2 = e0Var.f19567e;
            if (iOException2 != null && e0Var.f19568f > iC) {
                throw iOException2;
            }
        }
        if (this.K && !this.v) {
            throw ParserException.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.exoplayer2.source.c1
    public final void l() {
        this.p.post(this.n);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3) {
        com.google.android.exoplayer2.extractor.s sVar;
        u0 u0Var = (u0) f0Var;
        if (this.z == -9223372036854775807L && (sVar = this.y) != null) {
            boolean zH = sVar.h();
            long jQ = q();
            long j4 = jQ == Long.MIN_VALUE ? 0L : jQ + 10000;
            this.z = j4;
            this.f18948g.w(j4, zH, this.A);
        }
        com.google.android.exoplayer2.upstream.o0 o0Var = u0Var.b;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18945d.getClass();
        this.f18946e.k(uVar, 1, -1, null, 0, null, u0Var.f18928i, this.z);
        if (this.F == -1) {
            this.F = u0Var.f18930k;
        }
        this.K = true;
        d0 d0Var = this.q;
        d0Var.getClass();
        d0Var.j(this);
    }

    public final int n() {
        int i2 = 0;
        for (d1 d1Var : this.s) {
            i2 += d1Var.q + d1Var.p;
        }
        return i2;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) throws Throwable {
        a();
        if (u()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.x.f370d;
        int length = this.s.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.s[i2].g(j2, zArr[i2]);
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        if (this.K) {
            return false;
        }
        com.google.android.exoplayer2.upstream.h0 h0Var = this.f18952k;
        if (h0Var.c() || this.I) {
            return false;
        }
        if (this.v && this.E == 0) {
            return false;
        }
        boolean zK = this.f18954m.k();
        if (h0Var.d()) {
            return zK;
        }
        D();
        return true;
    }

    public final long q() {
        long jMax = Long.MIN_VALUE;
        for (d1 d1Var : this.s) {
            jMax = Math.max(jMax, d1Var.m());
        }
        return jMax;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        a();
        return (m1) this.x.b;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        long jQ;
        boolean z;
        a();
        boolean[] zArr = (boolean[]) this.x.f369c;
        if (this.K) {
            return Long.MIN_VALUE;
        }
        if (u()) {
            return this.H;
        }
        if (this.w) {
            int length = this.s.length;
            jQ = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                if (zArr[i2]) {
                    d1 d1Var = this.s[i2];
                    synchronized (d1Var) {
                        z = d1Var.w;
                    }
                    if (!z) {
                        jQ = Math.min(jQ, this.s[i2].m());
                    }
                }
            }
        } else {
            jQ = Long.MAX_VALUE;
        }
        if (jQ == Long.MAX_VALUE) {
            jQ = q();
        }
        return jQ == Long.MIN_VALUE ? this.G : jQ;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(com.google.android.exoplayer2.upstream.f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        com.caverock.androidsvg.n nVar;
        com.google.android.exoplayer2.extractor.s sVar;
        u0 u0Var = (u0) f0Var;
        if (this.F == -1) {
            this.F = u0Var.f18930k;
        }
        com.google.android.exoplayer2.upstream.o0 o0Var = u0Var.b;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        this.f18945d.getClass();
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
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
        if (jMin == -9223372036854775807L) {
            nVar = com.google.android.exoplayer2.upstream.h0.f19585f;
        } else {
            int iN = n();
            int i4 = iN > this.J ? 1 : 0;
            if (this.F != -1 || ((sVar = this.y) != null && sVar.i() != -9223372036854775807L)) {
                this.J = iN;
            } else if (!this.v || E()) {
                this.D = this.v;
                this.G = 0L;
                this.J = 0;
                for (d1 d1Var : this.s) {
                    d1Var.z(false);
                }
                u0Var.f18925f.f17312a = 0L;
                u0Var.f18928i = 0L;
                u0Var.f18927h = true;
                u0Var.f18932m = false;
            } else {
                this.I = true;
                nVar = com.google.android.exoplayer2.upstream.h0.f19584e;
            }
            nVar = new com.caverock.androidsvg.n(jMin, i4, false);
        }
        com.caverock.androidsvg.n nVar2 = nVar;
        this.f18946e.m(uVar, 1, -1, null, 0, null, u0Var.f18928i, this.z, iOException, !nVar2.a());
        return nVar2;
    }

    public final boolean u() {
        return this.H != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void v(com.google.android.exoplayer2.extractor.s sVar) {
        this.p.post(new androidx.work.impl.utils.c(13, this, sVar));
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void x() {
        this.u = true;
        this.p.post(this.n);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final com.google.android.exoplayer2.extractor.v y(int i2, int i3) {
        return C(new w0(i2, false));
    }

    public final void z() {
        Metadata metadata;
        if (this.L || this.v || !this.u || this.y == null) {
            return;
        }
        for (d1 d1Var : this.s) {
            if (d1Var.r() == null) {
                return;
            }
        }
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f18954m;
        synchronized (fVar) {
            fVar.f1037a = false;
        }
        int length = this.s.length;
        l1[] l1VarArr = new l1[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            com.google.android.exoplayer2.o0 o0VarR = this.s[i2].r();
            o0VarR.getClass();
            String str = o0VarR.f18089l;
            boolean zJ = com.google.android.exoplayer2.util.m.j(str);
            boolean z = zJ || com.google.android.exoplayer2.util.m.l(str);
            zArr[i2] = z;
            this.w = z | this.w;
            IcyHeaders icyHeaders = this.r;
            if (icyHeaders != null) {
                int i3 = icyHeaders.f17973a;
                if (zJ || this.t[i2].b) {
                    Metadata metadata2 = o0VarR.f18087j;
                    if (metadata2 == null) {
                        metadata = new Metadata(icyHeaders);
                    } else {
                        Metadata.Entry[] entryArr = metadata2.f17953a;
                        int i4 = com.google.android.exoplayer2.util.x.f19759a;
                        Object[] objArrCopyOf = Arrays.copyOf(entryArr, entryArr.length + 1);
                        System.arraycopy(new Metadata.Entry[]{icyHeaders}, 0, objArrCopyOf, entryArr.length, 1);
                        metadata = new Metadata((Metadata.Entry[]) objArrCopyOf);
                    }
                    com.google.android.exoplayer2.n0 n0VarA = o0VarR.a();
                    n0VarA.f18065i = metadata;
                    o0VarR = new com.google.android.exoplayer2.o0(n0VarA);
                }
                if (zJ && o0VarR.f18083f == -1 && o0VarR.f18084g == -1 && i3 != -1) {
                    com.google.android.exoplayer2.n0 n0VarA2 = o0VarR.a();
                    n0VarA2.f18062f = i3;
                    o0VarR = new com.google.android.exoplayer2.o0(n0VarA2);
                }
            }
            int iA = this.f18944c.a(o0VarR);
            com.google.android.exoplayer2.n0 n0VarA3 = o0VarR.a();
            n0VarA3.D = iA;
            l1VarArr[i2] = new l1(Integer.toString(i2), new com.google.android.exoplayer2.o0(n0VarA3));
        }
        this.x = new androidx.appcompat.view.f(new m1(l1VarArr), zArr);
        this.v = true;
        d0 d0Var = this.q;
        d0Var.getClass();
        d0Var.l(this);
    }
}
