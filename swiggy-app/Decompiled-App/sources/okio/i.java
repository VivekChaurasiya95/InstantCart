package okio;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f88837a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88838c;

    public i(k kVar) {
        kVar.getClass();
        this.f88837a = kVar;
        this.b = 0L;
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k kVar = this.f88837a;
        if (this.f88838c) {
            return;
        }
        this.f88838c = true;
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

    @Override // okio.n0, java.io.Flushable
    public final void flush() {
        if (this.f88838c) {
            defpackage.e.f("closed");
            return;
        }
        y yVar = (y) this.f88837a;
        synchronized (yVar) {
            yVar.f88915e.getFD().sync();
        }
    }

    @Override // okio.n0
    public final s0 timeout() {
        return s0.NONE;
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) {
        fVar.getClass();
        if (this.f88838c) {
            defpackage.e.f("closed");
            return;
        }
        k kVar = this.f88837a;
        long j3 = this.b;
        kVar.getClass();
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        long j4 = j3 + j2;
        while (j3 < j4) {
            l0 l0Var = fVar.f88827a;
            l0Var.getClass();
            int iMin = (int) Math.min(j4 - j3, l0Var.f88891c - l0Var.b);
            byte[] bArr = l0Var.f88890a;
            int i2 = l0Var.b;
            y yVar = (y) kVar;
            synchronized (yVar) {
                bArr.getClass();
                yVar.f88915e.seek(j3);
                yVar.f88915e.write(bArr, i2, iMin);
            }
            int i3 = l0Var.b + iMin;
            l0Var.b = i3;
            long j5 = iMin;
            j3 += j5;
            fVar.b -= j5;
            if (i3 == l0Var.f88891c) {
                fVar.f88827a = l0Var.a();
                m0.a(l0Var);
            }
        }
        this.b += j2;
    }
}
