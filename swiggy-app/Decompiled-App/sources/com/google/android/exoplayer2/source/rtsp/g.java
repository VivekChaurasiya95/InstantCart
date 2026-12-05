package com.google.android.exoplayer2.source.rtsp;

import android.os.SystemClock;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.rtsp.reader.c f18725a;
    public final com.bumptech.glide.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f18726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f18728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.camera.core.internal.k f18729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.l f18730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f18732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f18733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18736m;

    public g(k kVar, int i2) {
        com.google.android.exoplayer2.source.rtsp.reader.c aVar;
        com.google.android.exoplayer2.source.rtsp.reader.c cVar;
        this.f18727d = i2;
        String str = kVar.f18751c.f18089l;
        str.getClass();
        switch (str) {
            case "audio/mp4a-latm":
                aVar = new com.google.android.exoplayer2.source.rtsp.reader.a(kVar);
                cVar = aVar;
                break;
            case "audio/ac3":
                aVar = new com.google.android.exoplayer2.source.rtsp.reader.b(kVar);
                cVar = aVar;
                break;
            case "video/avc":
                aVar = new androidx.profileinstaller.b(kVar);
                cVar = aVar;
                break;
            default:
                cVar = null;
                break;
        }
        cVar.getClass();
        this.f18725a = cVar;
        this.b = new com.bumptech.glide.util.a(65507);
        this.f18726c = new com.bumptech.glide.util.a();
        this.f18728e = new Object();
        this.f18729f = new androidx.camera.core.internal.k();
        this.f18732i = -9223372036854775807L;
        this.f18733j = -1;
        this.f18735l = -9223372036854775807L;
        this.f18736m = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        synchronized (this.f18728e) {
            this.f18735l = j2;
            this.f18736m = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f18725a.c(lVar, this.f18727d);
        lVar.x();
        lVar.v(new com.google.android.exoplayer2.extractor.n(-9223372036854775807L));
        this.f18730g = lVar;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws EOFException, InterruptedIOException {
        this.f18730g.getClass();
        int i2 = ((com.google.android.exoplayer2.extractor.g) kVar).read(this.b.f15602a, 0, 65507);
        if (i2 == -1) {
            return -1;
        }
        if (i2 != 0) {
            this.b.A(0);
            this.b.z(i2);
            com.bumptech.glide.util.a aVar = this.b;
            byte[] bArr = i.f18743g;
            i iVar = null;
            if (aVar.a() >= 12) {
                int iQ = aVar.q();
                byte b = (byte) (iQ >> 6);
                byte b2 = (byte) (iQ & 15);
                if (b == 2) {
                    int iQ2 = aVar.q();
                    boolean z = ((iQ2 >> 7) & 1) == 1;
                    byte b3 = (byte) (iQ2 & 127);
                    int iV = aVar.v();
                    long jR = aVar.r();
                    int iD = aVar.d();
                    if (b2 > 0) {
                        byte[] bArr2 = new byte[b2 * 4];
                        for (int i3 = 0; i3 < b2; i3++) {
                            aVar.c(i3 * 4, bArr2, 4);
                        }
                    }
                    byte[] bArr3 = new byte[aVar.a()];
                    aVar.c(0, bArr3, aVar.a());
                    h hVar = new h();
                    hVar.f18742f = bArr;
                    hVar.f18738a = z;
                    hVar.b = b3;
                    com.google.android.exoplayer2.util.c.e(iV >= 0 && iV <= 65535);
                    hVar.f18739c = 65535 & iV;
                    hVar.f18740d = jR;
                    hVar.f18741e = iD;
                    hVar.f18742f = bArr3;
                    iVar = new i(hVar);
                }
            }
            if (iVar != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime - 30;
                androidx.camera.core.internal.k kVar2 = this.f18729f;
                synchronized (kVar2) {
                    if (((TreeSet) kVar2.f1683d).size() >= 5000) {
                        throw new IllegalStateException("Queue size limit of 5000 reached.");
                    }
                    int i4 = iVar.f18745c;
                    if (!kVar2.f1682c) {
                        kVar2.e();
                        kVar2.b = com.bumptech.glide.e.N(i4 - 1);
                        kVar2.f1682c = true;
                        kVar2.a(new j(iVar, jElapsedRealtime));
                    } else if (Math.abs(androidx.camera.core.internal.k.b(i4, com.bumptech.glide.e.N(kVar2.f1681a + 1))) >= 1000) {
                        kVar2.b = com.bumptech.glide.e.N(i4 - 1);
                        ((TreeSet) kVar2.f1683d).clear();
                        kVar2.a(new j(iVar, jElapsedRealtime));
                    } else if (androidx.camera.core.internal.k.b(i4, kVar2.b) > 0) {
                        kVar2.a(new j(iVar, jElapsedRealtime));
                    }
                }
                i iVarD = this.f18729f.d(j2);
                if (iVarD != null) {
                    if (!this.f18731h) {
                        if (this.f18732i == -9223372036854775807L) {
                            this.f18732i = iVarD.f18746d;
                        }
                        if (this.f18733j == -1) {
                            this.f18733j = iVarD.f18745c;
                        }
                        this.f18725a.d(this.f18732i);
                        this.f18731h = true;
                    }
                    synchronized (this.f18728e) {
                        try {
                            if (!this.f18734k) {
                                do {
                                    com.bumptech.glide.util.a aVar2 = this.f18726c;
                                    byte[] bArr4 = iVarD.f18748f;
                                    aVar2.getClass();
                                    aVar2.y(bArr4.length, bArr4);
                                    this.f18725a.b(this.f18726c, iVarD.f18746d, iVarD.f18745c, iVarD.f18744a);
                                    iVarD = this.f18729f.d(j2);
                                } while (iVarD != null);
                            } else if (this.f18735l != -9223372036854775807L && this.f18736m != -9223372036854775807L) {
                                this.f18729f.e();
                                this.f18725a.a(this.f18735l, this.f18736m);
                                this.f18734k = false;
                                this.f18735l = -9223372036854775807L;
                                this.f18736m = -9223372036854775807L;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return 0;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
