package com.android.volley.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14937a = 0;
    public final Object b;

    public f(a aVar, int i2) {
        this.b = aVar;
        ((ByteArrayOutputStream) this).buf = aVar.a(Math.max(i2, 256));
    }

    public void a(int i2) {
        a aVar = (a) this.b;
        int i3 = ((ByteArrayOutputStream) this).count;
        if (i3 + i2 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        byte[] bArrA = aVar.a((i3 + i2) * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrA, 0, ((ByteArrayOutputStream) this).count);
        aVar.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrA;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f14937a) {
            case 0:
                ((a) this.b).b(((ByteArrayOutputStream) this).buf);
                ((ByteArrayOutputStream) this).buf = null;
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.f14937a) {
            case 0:
                ((a) this.b).b(((ByteArrayOutputStream) this).buf);
                break;
            default:
                super.finalize();
                break;
        }
    }

    @Override // java.io.ByteArrayOutputStream
    public String toString() {
        switch (this.f14937a) {
            case 1:
                int i2 = ((ByteArrayOutputStream) this).count;
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (((ByteArrayOutputStream) this).buf[i3] == 13) {
                        i2 = i3;
                    }
                }
                try {
                    return new String(((ByteArrayOutputStream) this).buf, 0, i2, ((com.bumptech.glide.disklrucache.e) this.b).b.name());
                } catch (UnsupportedEncodingException e2) {
                    kotlinx.io.a.d(e2);
                    return null;
                }
            default:
                return super.toString();
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i2, int i3) {
        switch (this.f14937a) {
            case 0:
                synchronized (this) {
                    a(i3);
                    super.write(bArr, i2, i3);
                }
                return;
            default:
                super.write(bArr, i2, i3);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.bumptech.glide.disklrucache.e eVar, int i2) {
        super(i2);
        this.b = eVar;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i2) {
        switch (this.f14937a) {
            case 0:
                synchronized (this) {
                    a(1);
                    super.write(i2);
                }
                return;
            default:
                super.write(i2);
                return;
        }
    }
}
