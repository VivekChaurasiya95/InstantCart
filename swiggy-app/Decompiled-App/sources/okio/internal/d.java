package okio.internal;

import androidx.work.impl.model.o;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import okio.l0;
import okio.m0;
import okio.n0;
import okio.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f88847a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f88848c;

    public d(o oVar) {
        this.f88848c = oVar;
        Socket socket = (Socket) oVar.b;
        this.f88847a = socket.getOutputStream();
        this.b = new h(socket);
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        OutputStream outputStream = this.f88847a;
        o oVar = this.f88848c;
        h hVar = this.b;
        hVar.enter();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) oVar.f12637c;
                Socket socket = (Socket) oVar.b;
                int iB = rx.internal.util.c.b(atomicInteger, 1);
                if (iB == 0) {
                    hVar.exit();
                    return;
                }
                if (iB != 3) {
                    if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    hVar.exit();
                    return;
                }
                socket.close();
                if (hVar.exit()) {
                    throw hVar.access$newTimeoutException(null);
                }
            } catch (IOException e2) {
                if (!hVar.exit()) {
                    throw e2;
                }
                throw hVar.access$newTimeoutException(e2);
            }
        } catch (Throwable th) {
            hVar.exit();
            throw th;
        }
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() throws IOException {
        h hVar = this.b;
        hVar.enter();
        try {
            try {
                this.f88847a.flush();
                if (hVar.exit()) {
                    throw hVar.access$newTimeoutException(null);
                }
            } catch (IOException e2) {
                if (!hVar.exit()) {
                    throw e2;
                }
                throw hVar.access$newTimeoutException(e2);
            }
        } catch (Throwable th) {
            hVar.exit();
            throw th;
        }
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.b;
    }

    public final String toString() {
        return "sink(" + ((Socket) this.f88848c.b) + ')';
    }

    @Override // okio.n0
    public final void write(okio.f fVar, long j2) throws IOException {
        fVar.getClass();
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        while (j2 > 0) {
            h hVar = this.b;
            hVar.throwIfReached();
            l0 l0Var = fVar.f88827a;
            l0Var.getClass();
            int iMin = (int) Math.min(j2, l0Var.f88891c - l0Var.b);
            hVar.enter();
            try {
                try {
                    this.f88847a.write(l0Var.f88890a, l0Var.b, iMin);
                    if (hVar.exit()) {
                        throw hVar.access$newTimeoutException(null);
                    }
                    int i2 = l0Var.b + iMin;
                    l0Var.b = i2;
                    long j3 = iMin;
                    j2 -= j3;
                    fVar.b -= j3;
                    if (i2 == l0Var.f88891c) {
                        fVar.f88827a = l0Var.a();
                        m0.a(l0Var);
                    }
                } catch (IOException e2) {
                    if (!hVar.exit()) {
                        throw e2;
                    }
                    throw hVar.access$newTimeoutException(e2);
                }
            } catch (Throwable th) {
                hVar.exit();
                throw th;
            }
        }
    }
}
