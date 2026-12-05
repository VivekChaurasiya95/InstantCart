package okio;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f88877a;

    public j0(k0 k0Var) {
        this.f88877a = k0Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        k0 k0Var = this.f88877a;
        if (!k0Var.f88882c) {
            return (int) Math.min(k0Var.b.b, 2147483647L);
        }
        kotlinx.io.a.B("closed");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f88877a.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        k0 k0Var = this.f88877a;
        f fVar = k0Var.b;
        if (k0Var.f88882c) {
            kotlinx.io.a.B("closed");
            return 0;
        }
        com.facebook.appevents.j.n(bArr.length, i2, i3);
        if (fVar.b == 0 && k0Var.f88881a.read(fVar, 8192L) == -1) {
            return -1;
        }
        return fVar.read(bArr, i2, i3);
    }

    public final String toString() {
        return this.f88877a + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        outputStream.getClass();
        k0 k0Var = this.f88877a;
        f fVar = k0Var.b;
        if (k0Var.f88882c) {
            kotlinx.io.a.B("closed");
            return 0L;
        }
        long j2 = 0;
        while (true) {
            if (fVar.b == 0 && k0Var.f88881a.read(fVar, 8192L) == -1) {
                return j2;
            }
            long j3 = fVar.b;
            j2 += j3;
            com.facebook.appevents.j.n(j3, 0L, j3);
            l0 l0Var = fVar.f88827a;
            while (j3 > 0) {
                l0Var.getClass();
                int iMin = (int) Math.min(j3, l0Var.f88891c - l0Var.b);
                outputStream.write(l0Var.f88890a, l0Var.b, iMin);
                int i2 = l0Var.b + iMin;
                l0Var.b = i2;
                long j4 = iMin;
                fVar.b -= j4;
                j3 -= j4;
                if (i2 == l0Var.f88891c) {
                    l0 l0VarA = l0Var.a();
                    fVar.f88827a = l0VarA;
                    m0.a(l0Var);
                    l0Var = l0VarA;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        k0 k0Var = this.f88877a;
        f fVar = k0Var.b;
        if (k0Var.f88882c) {
            kotlinx.io.a.B("closed");
            return 0;
        }
        if (fVar.b == 0 && k0Var.f88881a.read(fVar, 8192L) == -1) {
            return -1;
        }
        return fVar.readByte() & 255;
    }
}
