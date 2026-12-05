package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 extends i1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f89299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f89301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f89302f;

    public f1(InputStream inputStream, int i2) throws IOException {
        super(inputStream, i2);
        this.f89301e = false;
        this.f89302f = true;
        this.f89299c = inputStream.read();
        int i3 = inputStream.read();
        this.f89300d = i3;
        if (i3 >= 0) {
            d();
        } else {
            kotlinx.io.a.o();
            throw null;
        }
    }

    public final boolean d() {
        if (!this.f89301e && this.f89302f && this.f89299c == 0 && this.f89300d == 0) {
            this.f89301e = true;
            a();
        }
        return this.f89301e;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f89302f || i3 < 3) {
            return super.read(bArr, i2, i3);
        }
        if (this.f89301e) {
            return -1;
        }
        InputStream inputStream = this.f89316a;
        int i4 = inputStream.read(bArr, i2 + 2, i3 - 2);
        if (i4 < 0) {
            kotlinx.io.a.o();
            return 0;
        }
        bArr[i2] = (byte) this.f89299c;
        bArr[i2 + 1] = (byte) this.f89300d;
        this.f89299c = inputStream.read();
        int i5 = inputStream.read();
        this.f89300d = i5;
        if (i5 >= 0) {
            return i4 + 2;
        }
        kotlinx.io.a.o();
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (d()) {
            return -1;
        }
        int i2 = this.f89316a.read();
        if (i2 < 0) {
            kotlinx.io.a.o();
            return 0;
        }
        int i3 = this.f89299c;
        this.f89299c = this.f89300d;
        this.f89300d = i2;
        return i3;
    }
}
