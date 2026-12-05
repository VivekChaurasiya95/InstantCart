package org.brotli.dec;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f90060a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f90062d;

    public b(InputStream inputStream) throws IOException {
        g gVar = new g();
        this.f90062d = gVar;
        if (inputStream == null) {
            com.google.gson.internal.c.t("source is null");
            throw null;
        }
        this.f90060a = new byte[16384];
        this.b = 0;
        this.f90061c = 0;
        try {
            g.a(gVar, inputStream);
        } catch (BrotliRuntimeException e2) {
            throw new IOException("Brotli decoder initialization failed", e2);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        g gVar = this.f90062d;
        int i2 = gVar.f90080a;
        if (i2 == 0) {
            defpackage.e.f("State MUST be initialized");
            return;
        }
        if (i2 == 11) {
            return;
        }
        gVar.f90080a = 11;
        a aVar = gVar.f90081c;
        InputStream inputStream = aVar.f90054d;
        aVar.f90054d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        g gVar = this.f90062d;
        if (i2 < 0) {
            com.google.gson.internal.c.t(l.i(i2, "Bad offset: "));
            return 0;
        }
        if (i3 < 0) {
            com.google.gson.internal.c.t(l.i(i3, "Bad length: "));
            return 0;
        }
        int i4 = i2 + i3;
        if (i4 > bArr.length) {
            StringBuilder sbR = w.r(i4, "Buffer overflow: ", " > ");
            sbR.append(bArr.length);
            throw new IllegalArgumentException(sbR.toString());
        }
        if (i3 == 0) {
            return 0;
        }
        int iMax = Math.max(this.b - this.f90061c, 0);
        if (iMax != 0) {
            iMax = Math.min(iMax, i3);
            System.arraycopy(this.f90060a, this.f90061c, bArr, i2, iMax);
            this.f90061c += iMax;
            i2 += iMax;
            i3 -= iMax;
            if (i3 == 0) {
                return iMax;
            }
        }
        try {
            gVar.Y = bArr;
            gVar.T = i2;
            gVar.U = i3;
            gVar.V = 0;
            d.e(gVar);
            int i5 = gVar.V;
            if (i5 == 0) {
                return -1;
            }
            return i5 + iMax;
        } catch (BrotliRuntimeException e2) {
            throw new IOException("Brotli stream decoding failed", e2);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.f90061c;
        int i3 = this.b;
        byte[] bArr = this.f90060a;
        if (i2 >= i3) {
            int i4 = read(bArr, 0, bArr.length);
            this.b = i4;
            this.f90061c = 0;
            if (i4 == -1) {
                return -1;
            }
        }
        int i5 = this.f90061c;
        this.f90061c = i5 + 1;
        return bArr[i5] & 255;
    }
}
