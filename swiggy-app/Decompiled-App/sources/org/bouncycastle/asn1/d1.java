package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends i1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f89287e = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89289d;

    public d1(InputStream inputStream, int i2, int i3) {
        super(inputStream, i3);
        if (i2 < 0) {
            com.google.gson.internal.c.t("negative lengths not allowed");
            throw null;
        }
        this.f89288c = i2;
        this.f89289d = i2;
        if (i2 == 0) {
            a();
        }
    }

    public final byte[] d() {
        int i2 = this.f89289d;
        if (i2 == 0) {
            return f89287e;
        }
        int i3 = this.b;
        if (i2 >= i3) {
            org.apache.commons.io.file.d.t("corrupted stream - out of bounds length found: ", this.f89289d, i3, " >= ");
            return null;
        }
        byte[] bArr = new byte[i2];
        int iE = i2 - in.swiggy.android.widget.rxcards.viewmodels.rdg.h.E(this.f89316a, bArr, 0, i2);
        this.f89289d = iE;
        if (iE == 0) {
            a();
            return bArr;
        }
        org.apache.commons.io.file.d.e(this.f89288c, this.f89289d);
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f89289d;
        if (i4 == 0) {
            return -1;
        }
        int i5 = this.f89316a.read(bArr, i2, Math.min(i3, i4));
        if (i5 < 0) {
            org.apache.commons.io.file.d.e(this.f89288c, this.f89289d);
            return 0;
        }
        int i6 = this.f89289d - i5;
        this.f89289d = i6;
        if (i6 == 0) {
            a();
        }
        return i5;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f89289d == 0) {
            return -1;
        }
        int i2 = this.f89316a.read();
        if (i2 < 0) {
            org.apache.commons.io.file.d.e(this.f89288c, this.f89289d);
            return 0;
        }
        int i3 = this.f89289d - 1;
        this.f89289d = i3;
        if (i3 == 0) {
            a();
        }
        return i2;
    }
}
