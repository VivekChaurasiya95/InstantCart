package okio;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f88878a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantLock f88880d = new ReentrantLock();

    public k(boolean z) {
        this.f88878a = z;
    }

    public static i a(k kVar) {
        if (!kVar.f88878a) {
            defpackage.e.f("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = kVar.f88880d;
        reentrantLock.lock();
        try {
            if (kVar.b) {
                throw new IllegalStateException("closed");
            }
            kVar.f88879c++;
            reentrantLock.unlock();
            return new i(kVar);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f88880d;
        reentrantLock.lock();
        try {
            if (this.b) {
                reentrantLock.unlock();
                return;
            }
            this.b = true;
            if (this.f88879c != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            y yVar = (y) this;
            synchronized (yVar) {
                yVar.f88915e.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final j d(long j2) {
        ReentrantLock reentrantLock = this.f88880d;
        reentrantLock.lock();
        try {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            this.f88879c++;
            reentrantLock.unlock();
            return new j(this, j2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.f88878a) {
            defpackage.e.f("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.f88880d;
        reentrantLock.lock();
        try {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            y yVar = (y) this;
            synchronized (yVar) {
                yVar.f88915e.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f88880d;
        reentrantLock.lock();
        try {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            y yVar = (y) this;
            synchronized (yVar) {
                length = yVar.f88915e.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
