package coil.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okio.n0;
import okio.q;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f13168a;
    public boolean b;

    public e(n0 n0Var, Function1 function1) {
        super(n0Var);
        this.f13168a = function1;
    }

    @Override // okio.q, okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e2) {
            this.b = true;
            this.f13168a.invoke(e2);
        }
    }

    @Override // okio.q, okio.n0, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e2) {
            this.b = true;
            this.f13168a.invoke(e2);
        }
    }

    @Override // okio.q, okio.n0
    public final void write(okio.f fVar, long j2) throws EOFException {
        if (this.b) {
            fVar.skip(j2);
            return;
        }
        try {
            super.write(fVar, j2);
        } catch (IOException e2) {
            this.b = true;
            ((DiskLruCache$newJournalWriter$faultHidingSink$1) this.f13168a).invoke(e2);
        }
    }
}
