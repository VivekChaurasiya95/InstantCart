package coil.decode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13132a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13133c;

    public /* synthetic */ j(InputStream inputStream, int i2) {
        this.f13132a = i2;
        this.b = inputStream;
        this.f13133c = 1073741824;
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f13132a) {
            case 0:
                return this.f13133c;
            case 1:
                return this.f13133c;
            default:
                return ((ByteBuffer) this.b).remaining();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f13132a) {
            case 0:
                ((InputStream) this.b).close();
                break;
            case 1:
                ((InputStream) this.b).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        switch (this.f13132a) {
            case 2:
                synchronized (this) {
                    this.f13133c = ((ByteBuffer) this.b).position();
                }
                return;
            default:
                super.mark(i2);
                return;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.f13132a) {
            case 2:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f13132a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                int i5 = ((InputStream) obj).read(bArr, i2, i3);
                if (i5 == -1) {
                    this.f13133c = 0;
                }
                return i5;
            case 1:
                int i6 = ((InputStream) obj).read(bArr, i2, i3);
                if (i6 == -1) {
                    this.f13133c = 0;
                }
                return i6;
            default:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                if (!byteBuffer.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i3, byteBuffer.remaining());
                byteBuffer.get(bArr, i2, iMin);
                return iMin;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.f13132a) {
            case 2:
                synchronized (this) {
                    int i2 = this.f13133c;
                    if (i2 == -1) {
                        throw new IOException("Cannot reset to unset mark position");
                    }
                    ((ByteBuffer) this.b).position(i2);
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j2) {
        int i2 = this.f13132a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((InputStream) obj).skip(j2);
            case 1:
                return ((InputStream) obj).skip(j2);
            default:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                if (!byteBuffer.hasRemaining()) {
                    return -1L;
                }
                long jMin = Math.min(j2, byteBuffer.remaining());
                byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
                return jMin;
        }
    }

    public j(ByteBuffer byteBuffer) {
        this.f13132a = 2;
        this.f13133c = -1;
        this.b = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.f13132a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = ((InputStream) obj).read();
                if (i3 == -1) {
                    this.f13133c = 0;
                }
                return i3;
            case 1:
                int i4 = ((InputStream) obj).read();
                if (i4 == -1) {
                    this.f13133c = 0;
                }
                return i4;
            default:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer.get() & 255;
                }
                return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        switch (this.f13132a) {
            case 0:
                int i2 = ((InputStream) this.b).read(bArr);
                if (i2 == -1) {
                    this.f13133c = 0;
                }
                return i2;
            case 1:
                int i3 = ((InputStream) this.b).read(bArr);
                if (i3 == -1) {
                    this.f13133c = 0;
                }
                return i3;
            default:
                return super.read(bArr);
        }
    }
}
