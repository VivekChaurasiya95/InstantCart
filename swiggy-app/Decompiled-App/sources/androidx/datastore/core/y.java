package androidx.datastore.core;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class y extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10366a = 0;
    public final Object b;

    public y(FileOutputStream fileOutputStream) {
        this.b = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.f10366a;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f10366a) {
            case 0:
                ((FileOutputStream) this.b).flush();
                break;
        }
    }

    public String toString() {
        switch (this.f10366a) {
            case 1:
                return ((okio.f) this.b) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f10366a;
        Object obj = this.b;
        bArr.getClass();
        switch (i4) {
            case 0:
                ((FileOutputStream) obj).write(bArr, i2, i3);
                break;
            default:
                ((okio.f) obj).write(bArr, i2, i3);
                break;
        }
    }

    public y(okio.f fVar) {
        this.b = fVar;
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        int i3 = this.f10366a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ((FileOutputStream) obj).write(i2);
                break;
            default:
                ((okio.f) obj).V(i2);
                break;
        }
    }

    private final void a() {
    }

    private final void d() {
    }

    private final void e() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.f10366a) {
            case 0:
                bArr.getClass();
                ((FileOutputStream) this.b).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }
}
