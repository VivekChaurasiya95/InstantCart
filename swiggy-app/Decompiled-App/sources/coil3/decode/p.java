package coil3.decode;

import okio.BufferedSource;
import okio.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.o f13554a;
    public final in.swiggy.android.menupage.fragment.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13555c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BufferedSource f13557e;

    public p(BufferedSource bufferedSource, okio.o oVar, in.swiggy.android.menupage.fragment.g gVar) {
        this.f13554a = oVar;
        this.b = gVar;
        this.f13557e = bufferedSource;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f13555c) {
            try {
                this.f13556d = true;
                BufferedSource bufferedSource = this.f13557e;
                if (bufferedSource != null) {
                    try {
                        bufferedSource.close();
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // coil3.decode.n
    public final e0 e1() {
        synchronized (this.f13555c) {
            if (this.f13556d) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // coil3.decode.n
    public final okio.o getFileSystem() {
        return this.f13554a;
    }

    @Override // coil3.decode.n
    public final in.swiggy.android.menupage.fragment.g h() {
        return this.b;
    }

    @Override // coil3.decode.n
    public final BufferedSource source() {
        BufferedSource bufferedSource;
        synchronized (this.f13555c) {
            try {
                if (this.f13556d) {
                    throw new IllegalStateException("closed");
                }
                bufferedSource = this.f13557e;
                if (bufferedSource == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bufferedSource;
    }
}
