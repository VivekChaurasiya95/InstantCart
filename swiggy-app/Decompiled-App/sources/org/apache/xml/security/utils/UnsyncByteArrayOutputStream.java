package org.apache.xml.security.utils;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class UnsyncByteArrayOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ThreadLocal f89228a = new ThreadLocal() { // from class: org.apache.xml.security.utils.UnsyncByteArrayOutputStream.1
        @Override // java.lang.ThreadLocal
        public synchronized Object initialValue() {
            return new byte[8192];
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89229c = 8192;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89230d = 0;
    private byte[] b = (byte[]) f89228a.get();

    private void a(int i2) {
        int i3 = this.f89229c;
        while (i2 > i3) {
            i3 <<= 2;
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.b, 0, bArr, 0, this.f89230d);
        this.b = bArr;
        this.f89229c = i3;
    }

    public void b() {
        this.f89230d = 0;
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        int i3 = this.f89230d + 1;
        if (i3 > this.f89229c) {
            a(i3);
        }
        byte[] bArr = this.b;
        int i4 = this.f89230d;
        this.f89230d = i4 + 1;
        bArr[i4] = (byte) i2;
    }

    public byte[] a() {
        int i2 = this.f89230d;
        byte[] bArr = new byte[i2];
        System.arraycopy(this.b, 0, bArr, 0, i2);
        return bArr;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        int length = this.f89230d + bArr.length;
        if (length > this.f89229c) {
            a(length);
        }
        System.arraycopy(bArr, 0, this.b, this.f89230d, bArr.length);
        this.f89230d = length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        int i4 = this.f89230d + i3;
        if (i4 > this.f89229c) {
            a(i4);
        }
        System.arraycopy(bArr, i2, this.b, this.f89230d, i3);
        this.f89230d = i4;
    }
}
