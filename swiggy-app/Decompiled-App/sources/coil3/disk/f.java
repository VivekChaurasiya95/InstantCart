package coil3.disk;

import java.io.EOFException;
import java.io.IOException;
import okio.n0;
import okio.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f13587a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13588c;

    public f(n0 n0Var, a aVar) {
        this.f13587a = n0Var;
        this.b = aVar;
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f13587a.close();
        } catch (IOException e2) {
            this.f13588c = true;
            this.b.invoke(e2);
        }
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() {
        try {
            this.f13587a.flush();
        } catch (IOException e2) {
            this.f13588c = true;
            this.b.invoke(e2);
        }
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.f13587a.timeout();
    }

    @Override // okio.n0
    public final void write(okio.f fVar, long j2) throws EOFException {
        if (this.f13588c) {
            fVar.skip(j2);
            return;
        }
        try {
            this.f13587a.write(fVar, j2);
        } catch (IOException e2) {
            this.f13588c = true;
            this.b.invoke(e2);
        }
    }
}
