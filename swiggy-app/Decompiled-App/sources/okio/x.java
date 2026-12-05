package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f88914a;
    public final s0 b;

    public x(InputStream inputStream, s0 s0Var) {
        inputStream.getClass();
        s0Var.getClass();
        this.f88914a = inputStream;
        this.b = s0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f88914a.close();
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) throws IOException {
        fVar.getClass();
        if (j2 == 0) {
            return 0L;
        }
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        try {
            this.b.throwIfReached();
            l0 l0VarS = fVar.S(1);
            int i2 = this.f88914a.read(l0VarS.f88890a, l0VarS.f88891c, (int) Math.min(j2, 8192 - l0VarS.f88891c));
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
        } catch (AssertionError e2) {
            if (okio.internal.k.b(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.b;
    }

    public final String toString() {
        return "source(" + this.f88914a + ')';
    }
}
