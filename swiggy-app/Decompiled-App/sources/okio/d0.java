package okio;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f88819a;
    public final s0 b;

    public d0(OutputStream outputStream, s0 s0Var) {
        outputStream.getClass();
        this.f88819a = outputStream;
        this.b = s0Var;
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f88819a.close();
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() throws IOException {
        this.f88819a.flush();
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.b;
    }

    public final String toString() {
        return "sink(" + this.f88819a + ')';
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) {
        fVar.getClass();
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        while (j2 > 0) {
            this.b.throwIfReached();
            l0 l0Var = fVar.f88827a;
            l0Var.getClass();
            int iMin = (int) Math.min(j2, l0Var.f88891c - l0Var.b);
            this.f88819a.write(l0Var.f88890a, l0Var.b, iMin);
            int i2 = l0Var.b + iMin;
            l0Var.b = i2;
            long j3 = iMin;
            j2 -= j3;
            fVar.b -= j3;
            if (i2 == l0Var.f88891c) {
                fVar.f88827a = l0Var.a();
                m0.a(l0Var);
            }
        }
    }
}
