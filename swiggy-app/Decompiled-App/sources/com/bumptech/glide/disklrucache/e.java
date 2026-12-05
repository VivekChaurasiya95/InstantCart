package com.bumptech.glide.disklrucache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f15013a;
    public final Charset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f15014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15016e;

    public e(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(f.f15017a)) {
            com.google.gson.internal.c.t("Unsupported encoding");
            throw null;
        }
        this.f15013a = fileInputStream;
        this.b = charset;
        this.f15014c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() {
        int i2;
        synchronized (this.f15013a) {
            try {
                byte[] bArr = this.f15014c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f15015d >= this.f15016e) {
                    int i3 = this.f15013a.read(bArr, 0, bArr.length);
                    if (i3 == -1) {
                        throw new EOFException();
                    }
                    this.f15015d = 0;
                    this.f15016e = i3;
                }
                for (int i4 = this.f15015d; i4 != this.f15016e; i4++) {
                    byte[] bArr2 = this.f15014c;
                    if (bArr2[i4] == 10) {
                        int i5 = this.f15015d;
                        if (i4 != i5) {
                            i2 = i4 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i4;
                            }
                        } else {
                            i2 = i4;
                        }
                        String str = new String(bArr2, i5, i2 - i5, this.b.name());
                        this.f15015d = i4 + 1;
                        return str;
                    }
                }
                com.android.volley.toolbox.f fVar = new com.android.volley.toolbox.f(this, (this.f15016e - this.f15015d) + 80);
                while (true) {
                    byte[] bArr3 = this.f15014c;
                    int i6 = this.f15015d;
                    fVar.write(bArr3, i6, this.f15016e - i6);
                    this.f15016e = -1;
                    FileInputStream fileInputStream = this.f15013a;
                    byte[] bArr4 = this.f15014c;
                    int i7 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i7 == -1) {
                        throw new EOFException();
                    }
                    this.f15015d = 0;
                    this.f15016e = i7;
                    for (int i8 = 0; i8 != this.f15016e; i8++) {
                        byte[] bArr5 = this.f15014c;
                        if (bArr5[i8] == 10) {
                            int i9 = this.f15015d;
                            if (i8 != i9) {
                                fVar.write(bArr5, i9, i8 - i9);
                            }
                            this.f15015d = i8 + 1;
                            return fVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f15013a) {
            try {
                if (this.f15014c != null) {
                    this.f15014c = null;
                    this.f15013a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
