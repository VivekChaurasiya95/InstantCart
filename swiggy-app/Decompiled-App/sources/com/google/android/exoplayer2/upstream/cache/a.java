package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f19498a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.upstream.m f19500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f19502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OutputStream f19503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f19505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f19506j;

    public a(p pVar, long j2) {
        if (!(j2 > 0 || j2 == -1)) {
            defpackage.e.f("fragmentSize must be positive or C.LENGTH_UNSET.");
            throw null;
        }
        if (j2 != -1 && j2 < 2097152) {
            LogInstrumentation.w("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        pVar.getClass();
        this.f19498a = pVar;
        this.b = j2 == -1 ? Long.MAX_VALUE : j2;
        this.f19499c = 20480;
    }

    public final void a() throws CacheDataSink$CacheDataSinkException {
        if (this.f19500d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e2) {
            throw new CacheDataSink$CacheDataSinkException(e2);
        }
    }

    public final void b() {
        OutputStream outputStream = this.f19503g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            x.g(this.f19503g);
            this.f19503g = null;
            File file = this.f19502f;
            this.f19502f = null;
            p pVar = this.f19498a;
            long j2 = this.f19504h;
            synchronized (pVar) {
                boolean z = true;
                com.google.android.exoplayer2.util.c.i(!pVar.f19551i);
                if (file.exists()) {
                    if (j2 == 0) {
                        file.delete();
                        return;
                    }
                    q qVarB = q.b(file, j2, -9223372036854775807L, pVar.f19545c);
                    qVarB.getClass();
                    h hVarK = pVar.f19545c.K(qVarB.f19556a);
                    hVarK.getClass();
                    com.google.android.exoplayer2.util.c.i(hVarK.c(qVarB.b, qVarB.f19557c));
                    long jA = k.a(hVarK.f19533e);
                    if (jA != -1) {
                        if (qVarB.b + qVarB.f19557c > jA) {
                            z = false;
                        }
                        com.google.android.exoplayer2.util.c.i(z);
                    }
                    if (pVar.f19546d == null) {
                        pVar.b(qVarB);
                        pVar.f19545c.k0();
                        pVar.notifyAll();
                        return;
                    }
                    try {
                        pVar.f19546d.e(qVarB.f19557c, qVarB.f19560f, file.getName());
                        pVar.b(qVarB);
                        try {
                            pVar.f19545c.k0();
                            pVar.notifyAll();
                            return;
                        } catch (IOException e2) {
                            throw new Cache$CacheException(e2);
                        }
                    } catch (IOException e3) {
                        throw new Cache$CacheException(e3);
                    }
                    throw th;
                }
            }
        } catch (Throwable th) {
            x.g(this.f19503g);
            this.f19503g = null;
            File file2 = this.f19502f;
            this.f19502f = null;
            file2.delete();
            throw th;
        }
    }

    public final void c(com.google.android.exoplayer2.upstream.m mVar) throws CacheDataSink$CacheDataSinkException {
        int i2 = mVar.f19619i;
        mVar.f19618h.getClass();
        if (mVar.f19617g == -1 && (i2 & 2) == 2) {
            this.f19500d = null;
            return;
        }
        this.f19500d = mVar;
        this.f19501e = (i2 & 4) == 4 ? this.b : Long.MAX_VALUE;
        this.f19505i = 0L;
        try {
            d(mVar);
        } catch (IOException e2) {
            throw new CacheDataSink$CacheDataSinkException(e2);
        }
    }

    public final void d(com.google.android.exoplayer2.upstream.m mVar) {
        File fileC;
        long j2 = mVar.f19617g;
        long jMin = j2 == -1 ? -1L : Math.min(j2 - this.f19505i, this.f19501e);
        p pVar = this.f19498a;
        String str = mVar.f19618h;
        int i2 = x.f19759a;
        long j3 = mVar.f19616f + this.f19505i;
        synchronized (pVar) {
            try {
                com.google.android.exoplayer2.util.c.i(!pVar.f19551i);
                pVar.d();
                h hVarK = pVar.f19545c.K(str);
                hVarK.getClass();
                com.google.android.exoplayer2.util.c.i(hVarK.c(j3, jMin));
                if (!pVar.f19544a.exists()) {
                    p.e(pVar.f19544a);
                    pVar.o();
                }
                n nVar = pVar.b;
                if (jMin != -1) {
                    nVar.a(pVar, jMin);
                } else {
                    nVar.getClass();
                }
                File file = new File(pVar.f19544a, Integer.toString(pVar.f19548f.nextInt(10)));
                if (!file.exists()) {
                    p.e(file);
                }
                fileC = q.c(file, hVarK.f19530a, j3, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19502f = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f19502f);
        if (this.f19499c > 0) {
            o oVar = this.f19506j;
            if (oVar == null) {
                this.f19506j = new o(fileOutputStream, this.f19499c);
            } else {
                oVar.a(fileOutputStream);
            }
            this.f19503g = this.f19506j;
        } else {
            this.f19503g = fileOutputStream;
        }
        this.f19504h = 0L;
    }

    public final void e(byte[] bArr, int i2, int i3) throws CacheDataSink$CacheDataSinkException {
        com.google.android.exoplayer2.upstream.m mVar = this.f19500d;
        if (mVar == null) {
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            try {
                if (this.f19504h == this.f19501e) {
                    b();
                    d(mVar);
                }
                int iMin = (int) Math.min(i3 - i4, this.f19501e - this.f19504h);
                OutputStream outputStream = this.f19503g;
                int i5 = x.f19759a;
                outputStream.write(bArr, i2 + i4, iMin);
                i4 += iMin;
                long j2 = iMin;
                this.f19504h += j2;
                this.f19505i += j2;
            } catch (IOException e2) {
                throw new CacheDataSink$CacheDataSinkException(e2);
            }
        }
    }
}
