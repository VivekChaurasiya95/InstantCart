package okio;

import java.io.EOFException;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements n0 {
    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.n0
    public final s0 timeout() {
        return s0.NONE;
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) throws EOFException {
        fVar.getClass();
        fVar.skip(j2);
    }
}
