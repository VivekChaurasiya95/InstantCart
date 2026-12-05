package okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q implements n0 {

    @NotNull
    private final n0 delegate;

    public q(n0 n0Var) {
        n0Var.getClass();
        this.delegate = n0Var;
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // okio.n0, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // okio.n0
    @NotNull
    public s0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // okio.n0
    public void write(@NotNull f fVar, long j2) throws IOException {
        fVar.getClass();
        this.delegate.write(fVar, j2);
    }
}
