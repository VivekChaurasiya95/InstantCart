package io.ktor.client.plugins;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86011a;
    public final /* synthetic */ Closeable b;

    public /* synthetic */ g(Closeable closeable, int i2) {
        this.f86011a = i2;
        this.b = closeable;
    }

    @Override // java.io.InputStream
    public final int available() {
        int i2 = this.f86011a;
        Closeable closeable = this.b;
        switch (i2) {
            case 0:
                return ((io.ktor.utils.io.jvm.javaio.a) closeable).available();
            default:
                return (int) Math.min(((okio.f) closeable).b, 2147483647L);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f86011a) {
            case 0:
                super.close();
                ((io.ktor.utils.io.jvm.javaio.a) this.b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i2 = this.f86011a;
        Closeable closeable = this.b;
        switch (i2) {
            case 0:
                return ((io.ktor.utils.io.jvm.javaio.a) closeable).read();
            default:
                okio.f fVar = (okio.f) closeable;
                if (fVar.b > 0) {
                    return fVar.readByte() & 255;
                }
                return -1;
        }
    }

    public String toString() {
        switch (this.f86011a) {
            case 1:
                return ((okio.f) this.b) + ".inputStream()";
            default:
                return super.toString();
        }
    }

    private final void a() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f86011a;
        Closeable closeable = this.b;
        bArr.getClass();
        switch (i4) {
            case 0:
                return ((io.ktor.utils.io.jvm.javaio.a) closeable).read(bArr, i2, i3);
            default:
                return ((okio.f) closeable).read(bArr, i2, i3);
        }
    }
}
