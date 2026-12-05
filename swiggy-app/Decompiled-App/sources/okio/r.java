package okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements p0 {

    @NotNull
    private final p0 delegate;

    public r(p0 p0Var) {
        p0Var.getClass();
        this.delegate = p0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @NotNull
    public final p0 delegate() {
        return this.delegate;
    }

    @Override // okio.p0
    public long read(@NotNull f fVar, long j2) throws IOException {
        fVar.getClass();
        return this.delegate.read(fVar, j2);
    }

    @Override // okio.p0
    @NotNull
    public s0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
