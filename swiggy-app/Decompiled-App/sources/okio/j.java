package okio;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f88875a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88876c;

    public j(k kVar, long j2) {
        this.f88875a = kVar;
        this.b = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k kVar = this.f88875a;
        if (this.f88876c) {
            return;
        }
        this.f88876c = true;
        ReentrantLock reentrantLock = kVar.f88880d;
        reentrantLock.lock();
        try {
            int i2 = kVar.f88879c - 1;
            kVar.f88879c = i2;
            if (i2 == 0 && kVar.b) {
                reentrantLock.unlock();
                y yVar = (y) kVar;
                synchronized (yVar) {
                    yVar.f88915e.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) {
        long j3;
        long j4;
        int i2;
        long j5;
        fVar.getClass();
        if (this.f88876c) {
            defpackage.e.f("closed");
            return 0L;
        }
        k kVar = this.f88875a;
        long j6 = this.b;
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        long j7 = j2 + j6;
        long j8 = j6;
        while (true) {
            if (j8 < j7) {
                l0 l0VarS = fVar.S(1);
                byte[] bArr = l0VarS.f88890a;
                int i3 = l0VarS.f88891c;
                j3 = -1;
                int iMin = (int) Math.min(j7 - j8, 8192 - i3);
                y yVar = (y) kVar;
                synchronized (yVar) {
                    bArr.getClass();
                    yVar.f88915e.seek(j8);
                    i2 = 0;
                    while (true) {
                        if (i2 < iMin) {
                            j5 = j7;
                            int i4 = yVar.f88915e.read(bArr, i3, iMin - i2);
                            if (i4 != -1) {
                                i2 += i4;
                                j7 = j5;
                            } else if (i2 == 0) {
                                i2 = -1;
                                break;
                            }
                        } else {
                            j5 = j7;
                        }
                        break;
                    }
                }
                if (i2 == -1) {
                    if (l0VarS.b == l0VarS.f88891c) {
                        fVar.f88827a = l0VarS.a();
                        m0.a(l0VarS);
                    }
                    if (j6 == j8) {
                        j4 = -1;
                        break;
                    }
                } else {
                    l0VarS.f88891c += i2;
                    long j9 = i2;
                    j8 += j9;
                    fVar.b += j9;
                    j7 = j5;
                }
            } else {
                j3 = -1;
            }
            j4 = j8 - j6;
            break;
        }
        if (j4 != j3) {
            this.b += j4;
        }
        return j4;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return s0.NONE;
    }
}
