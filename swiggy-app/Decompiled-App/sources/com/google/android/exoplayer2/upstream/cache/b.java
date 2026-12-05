package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.p0;
import com.google.android.exoplayer2.upstream.x;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.upstream.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19507a = 0;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f19508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f19509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f19513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.m f19514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.m f19515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.j f19516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f19517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19518m;
    public long n;
    public q o;
    public boolean p;
    public boolean q;
    public long r;
    public final com.google.android.exoplayer2.upstream.j s;

    public b(p pVar, com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.j jVar2, a aVar, int i2) {
        this.b = pVar;
        this.f19508c = jVar2;
        this.f19510e = (i2 & 1) != 0;
        this.f19511f = (i2 & 2) != 0;
        this.f19512g = (i2 & 4) != 0;
        if (jVar != null) {
            this.f19509d = jVar;
            this.s = aVar != null ? new p0(jVar, aVar) : null;
        } else {
            this.f19509d = x.f19689a;
            this.s = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(com.google.android.exoplayer2.upstream.q qVar) {
        int i2 = this.f19507a;
        com.google.android.exoplayer2.upstream.j jVar = this.f19509d;
        com.google.android.exoplayer2.upstream.j jVar2 = this.f19508c;
        switch (i2) {
            case 0:
                qVar.getClass();
                jVar2.C(qVar);
                jVar.C(qVar);
                break;
            default:
                qVar.getClass();
                jVar2.C(qVar);
                jVar.C(qVar);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        p pVar = this.b;
        com.google.android.exoplayer2.upstream.j jVar = this.f19516k;
        if (jVar == null) {
            return;
        }
        try {
            jVar.close();
        } finally {
            this.f19515j = null;
            this.f19516k = null;
            q qVar = this.o;
            if (qVar != null) {
                pVar.l(qVar);
                this.o = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        switch (this.f19507a) {
            case 0:
                this.f19514i = null;
                this.f19513h = null;
                this.f19518m = 0L;
                try {
                    b();
                    return;
                } catch (Throwable th) {
                    if (this.f19516k == this.f19508c || (th instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th;
                }
            default:
                this.f19514i = null;
                this.f19513h = null;
                this.f19518m = 0L;
                try {
                    d();
                    return;
                } catch (Throwable th2) {
                    if (this.f19516k == this.f19508c || (th2 instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th2;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d() {
        p pVar = this.b;
        com.google.android.exoplayer2.upstream.j jVar = this.f19516k;
        if (jVar == null) {
            return;
        }
        try {
            jVar.close();
        } finally {
            this.f19515j = null;
            this.f19516k = null;
            q qVar = this.o;
            if (qVar != null) {
                pVar.l(qVar);
                this.o = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:0x011c  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:77:0x014c  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public void e(com.google.android.exoplayer2.upstream.m mVar, boolean z) throws InterruptedIOException {
        q qVarP;
        com.google.android.exoplayer2.upstream.j jVar;
        long j2;
        com.google.android.exoplayer2.upstream.m mVarA;
        com.google.android.exoplayer2.upstream.j jVar2;
        long jU;
        d dVar;
        Uri uri;
        Uri uri2;
        boolean z2;
        p0 p0Var = (p0) this.s;
        String str = mVar.f19618h;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        boolean z3 = this.q;
        p pVar = this.b;
        if (z3) {
            qVarP = null;
        } else {
            long j3 = this.f19518m;
            if (this.f19510e) {
                try {
                    qVarP = pVar.p(j3, this.n, str);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                qVarP = pVar.q(j3, this.n, str);
            }
        }
        com.google.android.exoplayer2.upstream.j jVar3 = this.f19508c;
        com.google.android.exoplayer2.upstream.j jVar4 = this.f19509d;
        if (qVarP == null) {
            com.google.android.exoplayer2.upstream.l lVarA = mVar.a();
            lVarA.f19601f = this.f19518m;
            lVarA.f19602g = this.n;
            mVarA = lVarA.a();
            jVar = jVar4;
            j2 = -1;
        } else {
            long jMin = qVarP.f19557c;
            if (qVarP.f19558d) {
                Uri uriFromFile = Uri.fromFile(qVarP.f19559e);
                long j4 = qVarP.b;
                j2 = -1;
                long j5 = this.f19518m - j4;
                long jMin2 = jMin - j5;
                jVar = jVar4;
                long j6 = this.n;
                if (j6 != -1) {
                    jMin2 = Math.min(jMin2, j6);
                }
                com.google.android.exoplayer2.upstream.l lVarA2 = mVar.a();
                lVarA2.f19597a = uriFromFile;
                lVarA2.b = j4;
                lVarA2.f19601f = j5;
                lVarA2.f19602g = jMin2;
                mVarA = lVarA2.a();
                jVar4 = jVar3;
            } else {
                jVar = jVar4;
                j2 = -1;
                long j7 = this.n;
                if (jMin == -1) {
                    jMin = j7;
                } else if (j7 != -1) {
                    jMin = Math.min(jMin, j7);
                }
                com.google.android.exoplayer2.upstream.l lVarA3 = mVar.a();
                lVarA3.f19601f = this.f19518m;
                lVarA3.f19602g = jMin;
                mVarA = lVarA3.a();
                if (p0Var != null) {
                    jVar4 = p0Var;
                } else {
                    pVar.l(qVarP);
                    jVar4 = jVar;
                    qVarP = null;
                }
            }
        }
        if (!this.q) {
            jVar2 = jVar;
            long j8 = jVar4 == jVar2 ? this.f19518m + 102400 : Long.MAX_VALUE;
            this.r = j8;
            if (z) {
                if (this.f19516k == jVar2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                com.google.android.exoplayer2.util.c.i(z2);
                if (jVar4 == jVar2) {
                    return;
                }
                try {
                    b();
                } catch (Throwable th) {
                    if (!qVarP.f19558d) {
                        pVar.l(qVarP);
                    }
                    throw th;
                }
            }
            if (qVarP != null && !qVarP.f19558d) {
                this.o = qVarP;
            }
            this.f19516k = jVar4;
            this.f19515j = mVarA;
            this.f19517l = 0L;
            jU = jVar4.u(mVarA);
            dVar = new d();
            if (mVarA.f19617g == j2 && jU != j2) {
                this.n = jU;
                dVar.a(Long.valueOf(this.f19518m + jU), "exo_len");
            }
            if (!(this.f19516k == jVar3)) {
                uri = jVar4.getUri();
                this.f19513h = uri;
                if (mVar.f19612a.equals(uri)) {
                    uri2 = null;
                } else {
                    uri2 = this.f19513h;
                }
                if (uri2 == null) {
                    ((ArrayList) dVar.b).add("exo_redir");
                    ((HashMap) dVar.f19521a).remove("exo_redir");
                } else {
                    dVar.a(uri2.toString(), "exo_redir");
                }
            }
            if (this.f19516k == p0Var) {
                pVar.c(str, dVar);
            }
        }
        jVar2 = jVar;
        this.r = j8;
        if (z) {
            if (this.f19516k == jVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            com.google.android.exoplayer2.util.c.i(z2);
            if (jVar4 == jVar2) {
                return;
            } else {
                b();
            }
        }
        if (qVarP != null) {
            this.o = qVarP;
        }
        this.f19516k = jVar4;
        this.f19515j = mVarA;
        this.f19517l = 0L;
        jU = jVar4.u(mVarA);
        dVar = new d();
        if (mVarA.f19617g == j2) {
            this.n = jU;
            dVar.a(Long.valueOf(this.f19518m + jU), "exo_len");
        }
        if (!(this.f19516k == jVar3)) {
            uri = jVar4.getUri();
            this.f19513h = uri;
            if (mVar.f19612a.equals(uri)) {
                uri2 = this.f19513h;
            } else {
                uri2 = null;
            }
            if (uri2 == null) {
                ((ArrayList) dVar.b).add("exo_redir");
                ((HashMap) dVar.f19521a).remove("exo_redir");
            } else {
                dVar.a(uri2.toString(), "exo_redir");
            }
        }
        if (this.f19516k == p0Var) {
            pVar.c(str, dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:0x011c  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:77:0x014c  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public void f(com.google.android.exoplayer2.upstream.m mVar, boolean z) throws InterruptedIOException {
        q qVarP;
        com.google.android.exoplayer2.upstream.j jVar;
        long j2;
        com.google.android.exoplayer2.upstream.m mVarA;
        com.google.android.exoplayer2.upstream.j jVar2;
        long jU;
        d dVar;
        Uri uri;
        Uri uri2;
        boolean z2;
        in.swiggy.android.commonsui.exoplayer.datasource.c cVar = (in.swiggy.android.commonsui.exoplayer.datasource.c) this.s;
        String str = mVar.f19618h;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        boolean z3 = this.q;
        p pVar = this.b;
        if (z3) {
            qVarP = null;
        } else {
            long j3 = this.f19518m;
            if (this.f19510e) {
                try {
                    qVarP = pVar.p(j3, this.n, str);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                qVarP = pVar.q(j3, this.n, str);
            }
        }
        com.google.android.exoplayer2.upstream.j jVar3 = this.f19508c;
        com.google.android.exoplayer2.upstream.j jVar4 = this.f19509d;
        if (qVarP == null) {
            com.google.android.exoplayer2.upstream.l lVarA = mVar.a();
            lVarA.f19601f = this.f19518m;
            lVarA.f19602g = this.n;
            mVarA = lVarA.a();
            jVar = jVar4;
            j2 = -1;
        } else {
            long jMin = qVarP.f19557c;
            if (qVarP.f19558d) {
                Uri uriFromFile = Uri.fromFile(qVarP.f19559e);
                long j4 = qVarP.b;
                j2 = -1;
                long j5 = this.f19518m - j4;
                long jMin2 = jMin - j5;
                jVar = jVar4;
                long j6 = this.n;
                if (j6 != -1) {
                    jMin2 = Math.min(jMin2, j6);
                }
                com.google.android.exoplayer2.upstream.l lVarA2 = mVar.a();
                lVarA2.f19597a = uriFromFile;
                lVarA2.b = j4;
                lVarA2.f19601f = j5;
                lVarA2.f19602g = jMin2;
                mVarA = lVarA2.a();
                jVar4 = jVar3;
            } else {
                jVar = jVar4;
                j2 = -1;
                long j7 = this.n;
                if (jMin == -1) {
                    jMin = j7;
                } else if (j7 != -1) {
                    jMin = Math.min(jMin, j7);
                }
                com.google.android.exoplayer2.upstream.l lVarA3 = mVar.a();
                lVarA3.f19601f = this.f19518m;
                lVarA3.f19602g = jMin;
                mVarA = lVarA3.a();
                if (cVar != null) {
                    jVar4 = cVar;
                } else {
                    pVar.l(qVarP);
                    jVar4 = jVar;
                    qVarP = null;
                }
            }
        }
        if (!this.q) {
            jVar2 = jVar;
            long j8 = jVar4 == jVar2 ? this.f19518m + 102400 : Long.MAX_VALUE;
            this.r = j8;
            if (z) {
                if (this.f19516k == jVar2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                com.google.android.exoplayer2.util.c.i(z2);
                if (jVar4 == jVar2) {
                    return;
                }
                try {
                    d();
                } catch (Throwable th) {
                    if (!qVarP.f19558d) {
                        pVar.l(qVarP);
                    }
                    throw th;
                }
            }
            if (qVarP != null && !qVarP.f19558d) {
                this.o = qVarP;
            }
            this.f19516k = jVar4;
            this.f19515j = mVarA;
            this.f19517l = 0L;
            jU = jVar4.u(mVarA);
            dVar = new d();
            if (mVarA.f19617g == j2 && jU != j2) {
                this.n = jU;
                dVar.a(Long.valueOf(this.f19518m + jU), "exo_len");
            }
            if (!(this.f19516k == jVar3)) {
                uri = jVar4.getUri();
                this.f19513h = uri;
                if (mVar.f19612a.equals(uri)) {
                    uri2 = null;
                } else {
                    uri2 = this.f19513h;
                }
                if (uri2 == null) {
                    ((ArrayList) dVar.b).add("exo_redir");
                    ((HashMap) dVar.f19521a).remove("exo_redir");
                } else {
                    dVar.a(uri2.toString(), "exo_redir");
                }
            }
            if (this.f19516k == cVar) {
                pVar.c(str, dVar);
            }
        }
        jVar2 = jVar;
        this.r = j8;
        if (z) {
            if (this.f19516k == jVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            com.google.android.exoplayer2.util.c.i(z2);
            if (jVar4 == jVar2) {
                return;
            } else {
                d();
            }
        }
        if (qVarP != null) {
            this.o = qVarP;
        }
        this.f19516k = jVar4;
        this.f19515j = mVarA;
        this.f19517l = 0L;
        jU = jVar4.u(mVarA);
        dVar = new d();
        if (mVarA.f19617g == j2) {
            this.n = jU;
            dVar.a(Long.valueOf(this.f19518m + jU), "exo_len");
        }
        if (!(this.f19516k == jVar3)) {
            uri = jVar4.getUri();
            this.f19513h = uri;
            if (mVar.f19612a.equals(uri)) {
                uri2 = this.f19513h;
            } else {
                uri2 = null;
            }
            if (uri2 == null) {
                ((ArrayList) dVar.b).add("exo_redir");
                ((HashMap) dVar.f19521a).remove("exo_redir");
            } else {
                dVar.a(uri2.toString(), "exo_redir");
            }
        }
        if (this.f19516k == cVar) {
            pVar.c(str, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        switch (this.f19507a) {
            case 0:
                break;
        }
        return this.f19513h;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        switch (this.f19507a) {
            case 0:
                return !(this.f19516k == this.f19508c) ? this.f19509d.k() : Collections.EMPTY_MAP;
            default:
                return !(this.f19516k == this.f19508c) ? this.f19509d.k() : Collections.EMPTY_MAP;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:10:0x0032, B:12:0x003a, B:15:0x0041, B:18:0x004f, B:20:0x0060, B:26:0x006c, B:28:0x0072, B:30:0x007a, B:35:0x008b, B:36:0x009d, B:40:0x00a9), top: B:94:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0147 A[Catch: all -> 0x00e8, TryCatch #0 {all -> 0x00e8, blocks: (B:55:0x00dc, B:57:0x00e4, B:60:0x00eb, B:63:0x00f9, B:65:0x010a, B:71:0x0116, B:73:0x011c, B:75:0x0124, B:80:0x0135, B:81:0x0147, B:85:0x0153), top: B:93:0x00dc }] */
    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        long j2;
        long j3;
        int i4 = this.f19507a;
        p pVar = this.b;
        com.google.android.exoplayer2.upstream.j jVar = this.s;
        com.google.android.exoplayer2.upstream.j jVar2 = this.f19508c;
        switch (i4) {
            case 0:
                if (i3 == 0) {
                    return 0;
                }
                if (this.n == 0) {
                    return -1;
                }
                com.google.android.exoplayer2.upstream.m mVar = this.f19514i;
                mVar.getClass();
                com.google.android.exoplayer2.upstream.m mVar2 = this.f19515j;
                mVar2.getClass();
                try {
                    if (this.f19518m >= this.r) {
                        e(mVar, true);
                    }
                    com.google.android.exoplayer2.upstream.j jVar3 = this.f19516k;
                    jVar3.getClass();
                    int i5 = jVar3.read(bArr, i2, i3);
                    com.google.android.exoplayer2.upstream.j jVar4 = this.f19516k;
                    if (i5 != -1) {
                        long j4 = i5;
                        this.f19518m += j4;
                        this.f19517l += j4;
                        long j5 = this.n;
                        if (j5 != -1) {
                            this.n = j5 - j4;
                        }
                    } else {
                        if (jVar4 == jVar2) {
                            j2 = this.n;
                            if (j2 <= 0) {
                            }
                            b();
                            e(mVar, false);
                            return read(bArr, i2, i3);
                        }
                        long j6 = mVar2.f19617g;
                        if (j6 == -1 || this.f19517l < j6) {
                            String str = mVar.f19618h;
                            int i6 = com.google.android.exoplayer2.util.x.f19759a;
                            this.n = 0L;
                            if (jVar4 == ((p0) jVar)) {
                                d dVar = new d();
                                dVar.a(Long.valueOf(this.f19518m), "exo_len");
                                pVar.c(str, dVar);
                            }
                        } else {
                            j2 = this.n;
                            if (j2 <= 0 || j2 == -1) {
                                b();
                                e(mVar, false);
                                return read(bArr, i2, i3);
                            }
                        }
                    }
                    return i5;
                } catch (Throwable th) {
                    if (this.f19516k == jVar2 || (th instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th;
                }
            default:
                if (i3 == 0) {
                    return 0;
                }
                if (this.n == 0) {
                    return -1;
                }
                com.google.android.exoplayer2.upstream.m mVar3 = this.f19514i;
                mVar3.getClass();
                com.google.android.exoplayer2.upstream.m mVar4 = this.f19515j;
                mVar4.getClass();
                try {
                    if (this.f19518m >= this.r) {
                        f(mVar3, true);
                    }
                    com.google.android.exoplayer2.upstream.j jVar5 = this.f19516k;
                    jVar5.getClass();
                    int i7 = jVar5.read(bArr, i2, i3);
                    com.google.android.exoplayer2.upstream.j jVar6 = this.f19516k;
                    if (i7 != -1) {
                        long j7 = i7;
                        this.f19518m += j7;
                        this.f19517l += j7;
                        long j8 = this.n;
                        if (j8 != -1) {
                            this.n = j8 - j7;
                        }
                    } else {
                        if (jVar6 == jVar2) {
                            j3 = this.n;
                            if (j3 <= 0) {
                            }
                            d();
                            f(mVar3, false);
                            return read(bArr, i2, i3);
                        }
                        long j9 = mVar4.f19617g;
                        if (j9 == -1 || this.f19517l < j9) {
                            String str2 = mVar3.f19618h;
                            int i8 = com.google.android.exoplayer2.util.x.f19759a;
                            this.n = 0L;
                            if (jVar6 == ((in.swiggy.android.commonsui.exoplayer.datasource.c) jVar)) {
                                d dVar2 = new d();
                                dVar2.a(Long.valueOf(this.f19518m), "exo_len");
                                pVar.c(str2, dVar2);
                            }
                        } else {
                            j3 = this.n;
                            if (j3 <= 0 || j3 == -1) {
                                d();
                                f(mVar3, false);
                                return read(bArr, i2, i3);
                            }
                        }
                    }
                    return i7;
                } catch (Throwable th2) {
                    if (this.f19516k == jVar2 || (th2 instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th2;
                }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(com.google.android.exoplayer2.upstream.m mVar) {
        int i2 = this.f19507a;
        com.google.android.exoplayer2.upstream.j jVar = this.f19508c;
        boolean z = this.f19512g;
        boolean z2 = this.f19511f;
        p pVar = this.b;
        switch (i2) {
            case 0:
                try {
                    String string = mVar.f19618h;
                    if (string == null) {
                        string = mVar.f19612a.toString();
                    }
                    long j2 = mVar.f19616f;
                    long j3 = mVar.f19617g;
                    com.google.android.exoplayer2.upstream.l lVarA = mVar.a();
                    lVarA.f19603h = string;
                    com.google.android.exoplayer2.upstream.m mVarA = lVarA.a();
                    this.f19514i = mVarA;
                    Uri uri = mVarA.f19612a;
                    byte[] bArr = (byte[]) pVar.i(string).b.get("exo_redir");
                    String str = bArr != null ? new String(bArr, com.google.common.base.i.f22913c) : null;
                    Uri uri2 = str == null ? null : Uri.parse(str);
                    if (uri2 != null) {
                        uri = uri2;
                    }
                    this.f19513h = uri;
                    this.f19518m = j2;
                    boolean z3 = (z2 && this.p) || (z && j3 == -1);
                    this.q = z3;
                    if (z3) {
                        this.n = -1L;
                    } else {
                        long jA = k.a(pVar.i(string));
                        this.n = jA;
                        if (jA != -1) {
                            long j4 = jA - j2;
                            this.n = j4;
                            if (j4 < 0) {
                                throw new DataSourceException(2008);
                            }
                        }
                    }
                    if (j3 != -1) {
                        long j5 = this.n;
                        this.n = j5 == -1 ? j3 : Math.min(j5, j3);
                    }
                    long j6 = this.n;
                    if (j6 > 0 || j6 == -1) {
                        e(mVarA, false);
                    }
                    return j3 != -1 ? j3 : this.n;
                } catch (Throwable th) {
                    if (this.f19516k == jVar || (th instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th;
                }
            default:
                try {
                    String string2 = mVar.f19618h;
                    if (string2 == null) {
                        string2 = mVar.f19612a.toString();
                    }
                    long j7 = mVar.f19616f;
                    long j8 = mVar.f19617g;
                    com.google.android.exoplayer2.upstream.l lVarA2 = mVar.a();
                    lVarA2.f19603h = string2;
                    com.google.android.exoplayer2.upstream.m mVarA2 = lVarA2.a();
                    this.f19514i = mVarA2;
                    Uri uri3 = mVarA2.f19612a;
                    byte[] bArr2 = (byte[]) pVar.i(string2).b.get("exo_redir");
                    String str2 = bArr2 != null ? new String(bArr2, com.google.common.base.i.f22913c) : null;
                    Uri uri4 = str2 == null ? null : Uri.parse(str2);
                    if (uri4 != null) {
                        uri3 = uri4;
                    }
                    this.f19513h = uri3;
                    this.f19518m = j7;
                    boolean z4 = (z2 && this.p) || (z && j8 == -1);
                    this.q = z4;
                    if (z4) {
                        this.n = -1L;
                    } else {
                        long jA2 = k.a(pVar.i(string2));
                        this.n = jA2;
                        if (jA2 != -1) {
                            long j9 = jA2 - j7;
                            this.n = j9;
                            if (j9 < 0) {
                                throw new DataSourceException(2008);
                            }
                        }
                    }
                    if (j8 != -1) {
                        long j10 = this.n;
                        this.n = j10 == -1 ? j8 : Math.min(j10, j8);
                    }
                    long j11 = this.n;
                    if (j11 > 0 || j11 == -1) {
                        f(mVarA2, false);
                    }
                    return j8 != -1 ? j8 : this.n;
                } catch (Throwable th2) {
                    if (this.f19516k == jVar || (th2 instanceof Cache$CacheException)) {
                        this.p = true;
                    }
                    throw th2;
                }
        }
    }

    public b(p pVar, com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.j jVar2, a aVar, e eVar, int i2, in.swiggy.android.commonapp.navigator.e eVar2) {
        this.b = pVar;
        this.f19508c = jVar2;
        this.f19510e = (i2 & 1) != 0;
        this.f19511f = (i2 & 2) != 0;
        this.f19512g = false;
        if (jVar != null) {
            this.f19509d = jVar;
            if (aVar != null) {
                in.swiggy.android.commonsui.exoplayer.datasource.c cVar = new in.swiggy.android.commonsui.exoplayer.datasource.c(jVar, aVar);
                cVar.f32240e = eVar2;
                this.s = cVar;
                return;
            }
            this.s = null;
            return;
        }
        this.f19509d = x.f19689a;
        this.s = null;
    }
}
