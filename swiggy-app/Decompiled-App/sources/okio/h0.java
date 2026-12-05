package okio;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f88836a;

    public h0(i0 i0Var) {
        this.f88836a = i0Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f88836a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        i0 i0Var = this.f88836a;
        if (i0Var.f88840c) {
            return;
        }
        i0Var.flush();
    }

    public final String toString() {
        return this.f88836a + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        i0 i0Var = this.f88836a;
        if (i0Var.f88840c) {
            kotlinx.io.a.B("closed");
        } else {
            i0Var.b.write(bArr, i2, i3);
            i0Var.x();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        i0 i0Var = this.f88836a;
        if (!i0Var.f88840c) {
            i0Var.b.V((byte) i2);
            i0Var.x();
        } else {
            kotlinx.io.a.B("closed");
        }
    }
}
