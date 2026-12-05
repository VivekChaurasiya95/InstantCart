package okio.internal;

import androidx.work.impl.model.o;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import okio.l0;
import okio.m0;
import okio.p0;
import okio.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f88849a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f88850c;

    public e(o oVar) {
        this.f88850c = oVar;
        Socket socket = (Socket) oVar.b;
        this.f88849a = socket.getInputStream();
        this.b = new h(socket);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        o oVar = this.f88850c;
        h hVar = this.b;
        hVar.enter();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) oVar.f12637c;
                Socket socket = (Socket) oVar.b;
                int iB = rx.internal.util.c.b(atomicInteger, 2);
                if (iB == 0) {
                    hVar.exit();
                    return;
                }
                if (iB == 3) {
                    socket.close();
                } else if (socket.isClosed() || socket.isInputShutdown()) {
                    hVar.exit();
                    return;
                } else {
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.f88849a.close();
                    }
                }
                if (hVar.exit()) {
                    throw hVar.access$newTimeoutException(null);
                }
            } catch (Throwable th) {
                hVar.exit();
                throw th;
            }
        } catch (IOException e2) {
            if (!hVar.exit()) {
                throw e2;
            }
            throw hVar.access$newTimeoutException(e2);
        }
    }

    @Override // okio.p0
    public final long read(okio.f fVar, long j2) throws IOException {
        fVar.getClass();
        if (j2 == 0) {
            return 0L;
        }
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        h hVar = this.b;
        hVar.throwIfReached();
        l0 l0VarS = fVar.S(1);
        int iMin = (int) Math.min(j2, 8192 - l0VarS.f88891c);
        try {
            hVar.enter();
            try {
                try {
                    int i2 = this.f88849a.read(l0VarS.f88890a, l0VarS.f88891c, iMin);
                    if (hVar.exit()) {
                        throw hVar.access$newTimeoutException(null);
                    }
                    if (i2 != -1) {
                        l0VarS.f88891c += i2;
                        long j3 = i2;
                        fVar.b += j3;
                        return j3;
                    }
                    if (l0VarS.b != l0VarS.f88891c) {
                        return -1L;
                    }
                    fVar.f88827a = l0VarS.a();
                    m0.a(l0VarS);
                    return -1L;
                } catch (IOException e2) {
                    if (hVar.exit()) {
                        throw hVar.access$newTimeoutException(e2);
                    }
                    throw e2;
                }
            } catch (Throwable th) {
                hVar.exit();
                throw th;
            }
        } catch (AssertionError e3) {
            if (k.b(e3)) {
                throw new IOException(e3);
            }
            throw e3;
        }
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.b;
    }

    public final String toString() {
        return "source(" + ((Socket) this.f88850c.b) + ')';
    }
}
