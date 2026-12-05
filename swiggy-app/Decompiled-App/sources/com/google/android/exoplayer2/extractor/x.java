package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17809a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f17811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17812e;

    public x(int i2, int i3) {
        this.f17809a = 1;
        this.b = i2;
        this.f17810c = i3;
        this.f17811d = new byte[(i3 * 2) - 1];
        this.f17812e = 0;
    }

    public void a() {
        int i2;
        int i3;
        switch (this.f17809a) {
            case 2:
                int i4 = this.b;
                com.google.android.exoplayer2.util.c.i(i4 >= 0 && (i4 < (i2 = this.f17812e) || (i4 == i2 && this.f17810c == 0)));
                break;
            default:
                int i5 = this.f17810c;
                com.google.android.exoplayer2.util.c.i(i5 >= 0 && (i5 < (i3 = this.b) || (i5 == i3 && this.f17812e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f17812e - this.b) * 8) - this.f17810c;
    }

    public void c() {
        if (this.f17810c == 0) {
            return;
        }
        this.f17810c = 0;
        this.b++;
        a();
    }

    public boolean d(int i2) {
        int i3 = this.f17810c;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        int i6 = (this.f17812e + i2) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 >= this.b) {
                break;
            }
            if (p(i3)) {
                i5++;
                i3 += 2;
            }
        }
        int i7 = this.b;
        return i5 < i7 || (i5 == i7 && i6 == 0);
    }

    public boolean e() {
        int i2 = this.f17810c;
        int i3 = this.f17812e;
        int i4 = 0;
        while (this.f17810c < this.b && !h()) {
            i4++;
        }
        boolean z = this.f17810c == this.b;
        this.f17810c = i2;
        this.f17812e = i3;
        return !z && d((i4 * 2) + 1);
    }

    public int f() {
        com.google.android.exoplayer2.util.c.i(this.f17810c == 0);
        return this.b;
    }

    public int g() {
        return (this.b * 8) + this.f17810c;
    }

    public boolean h() {
        switch (this.f17809a) {
            case 0:
                boolean z = (((this.f17811d[this.f17810c] & 255) >> this.f17812e) & 1) == 1;
                r(1);
                return z;
            case 1:
            default:
                boolean z2 = (this.f17811d[this.f17810c] & (128 >> this.f17812e)) != 0;
                q();
                return z2;
            case 2:
                boolean z3 = (this.f17811d[this.b] & (128 >> this.f17810c)) != 0;
                q();
                return z3;
        }
    }

    public int i(int i2) {
        switch (this.f17809a) {
            case 0:
                int i3 = this.f17810c;
                int iMin = Math.min(i2, 8 - this.f17812e);
                byte[] bArr = this.f17811d;
                int i4 = i3 + 1;
                int i5 = ((bArr[i3] & 255) >> this.f17812e) & (255 >> (8 - iMin));
                while (iMin < i2) {
                    i5 |= (bArr[i4] & 255) << iMin;
                    iMin += 8;
                    i4++;
                }
                int i6 = i5 & ((-1) >>> (32 - i2));
                r(i2);
                return i6;
            case 1:
            default:
                this.f17812e += i2;
                int i7 = 0;
                while (true) {
                    int i8 = this.f17812e;
                    int i9 = 2;
                    if (i8 <= 8) {
                        byte[] bArr2 = this.f17811d;
                        int i10 = this.f17810c;
                        int i11 = ((-1) >>> (32 - i2)) & (i7 | ((255 & bArr2[i10]) >> (8 - i8)));
                        if (i8 == 8) {
                            this.f17812e = 0;
                            this.f17810c = i10 + (p(i10 + 1) ? 2 : 1);
                        }
                        a();
                        return i11;
                    }
                    int i12 = i8 - 8;
                    this.f17812e = i12;
                    byte[] bArr3 = this.f17811d;
                    int i13 = this.f17810c;
                    i7 |= (bArr3[i13] & 255) << i12;
                    if (!p(i13 + 1)) {
                        i9 = 1;
                    }
                    this.f17810c = i13 + i9;
                }
                break;
            case 2:
                if (i2 == 0) {
                    return 0;
                }
                this.f17810c += i2;
                int i14 = 0;
                while (true) {
                    int i15 = this.f17810c;
                    if (i15 <= 8) {
                        byte[] bArr4 = this.f17811d;
                        int i16 = this.b;
                        int i17 = ((-1) >>> (32 - i2)) & (i14 | ((255 & bArr4[i16]) >> (8 - i15)));
                        if (i15 == 8) {
                            this.f17810c = 0;
                            this.b = i16 + 1;
                        }
                        a();
                        return i17;
                    }
                    int i18 = i15 - 8;
                    this.f17810c = i18;
                    byte[] bArr5 = this.f17811d;
                    int i19 = this.b;
                    this.b = i19 + 1;
                    i14 |= (bArr5[i19] & 255) << i18;
                }
                break;
        }
    }

    public void j(int i2, byte[] bArr) {
        int i3 = i2 >> 3;
        for (int i4 = 0; i4 < i3; i4++) {
            byte[] bArr2 = this.f17811d;
            int i5 = this.b;
            int i6 = i5 + 1;
            this.b = i6;
            byte b = bArr2[i5];
            int i7 = this.f17810c;
            byte b2 = (byte) (b << i7);
            bArr[i4] = b2;
            bArr[i4] = (byte) (((255 & bArr2[i6]) >> (8 - i7)) | b2);
        }
        int i8 = i2 & 7;
        if (i8 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i8));
        bArr[i3] = b3;
        int i9 = this.f17810c;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.f17811d;
            int i10 = this.b;
            this.b = i10 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i10] & 255) << i9));
            this.f17810c = i9 - 8;
        }
        int i11 = this.f17810c + i8;
        this.f17810c = i11;
        byte[] bArr4 = this.f17811d;
        int i12 = this.b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i3]);
        if (i11 == 8) {
            this.f17810c = 0;
            this.b = i12 + 1;
        }
        a();
    }

    public void k(int i2, byte[] bArr) {
        com.google.android.exoplayer2.util.c.i(this.f17810c == 0);
        System.arraycopy(this.f17811d, this.b, bArr, 0, i2);
        this.b += i2;
        a();
    }

    public int l() {
        int i2 = 0;
        while (!h()) {
            i2++;
        }
        return ((1 << i2) - 1) + (i2 > 0 ? i(i2) : 0);
    }

    public int m() {
        int iL = l();
        return ((iL + 1) / 2) * (iL % 2 == 0 ? -1 : 1);
    }

    public void n(int i2, byte[] bArr) {
        this.f17811d = bArr;
        this.b = 0;
        this.f17810c = 0;
        this.f17812e = i2;
    }

    public void o(int i2) {
        int i3 = i2 / 8;
        this.b = i3;
        this.f17810c = i2 - (i3 * 8);
        a();
    }

    public boolean p(int i2) {
        if (2 > i2 || i2 >= this.b) {
            return false;
        }
        byte[] bArr = this.f17811d;
        return bArr[i2] == 3 && bArr[i2 + (-2)] == 0 && bArr[i2 - 1] == 0;
    }

    public void q() {
        switch (this.f17809a) {
            case 2:
                int i2 = this.f17810c + 1;
                this.f17810c = i2;
                if (i2 == 8) {
                    this.f17810c = 0;
                    this.b++;
                }
                a();
                break;
            default:
                int i3 = this.f17812e + 1;
                this.f17812e = i3;
                if (i3 == 8) {
                    this.f17812e = 0;
                    int i4 = this.f17810c;
                    this.f17810c = i4 + (p(i4 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void r(int i2) {
        int i3;
        switch (this.f17809a) {
            case 0:
                int i4 = i2 / 8;
                int i5 = this.f17810c + i4;
                this.f17810c = i5;
                int i6 = (i2 - (i4 * 8)) + this.f17812e;
                this.f17812e = i6;
                boolean z = true;
                if (i6 > 7) {
                    this.f17810c = i5 + 1;
                    this.f17812e = i6 - 8;
                }
                int i7 = this.f17810c;
                if (i7 < 0 || (i7 >= (i3 = this.b) && (i7 != i3 || this.f17812e != 0))) {
                    z = false;
                }
                com.google.android.exoplayer2.util.c.i(z);
                break;
            case 1:
            default:
                int i8 = this.f17810c;
                int i9 = i2 / 8;
                int i10 = i8 + i9;
                this.f17810c = i10;
                int i11 = (i2 - (i9 * 8)) + this.f17812e;
                this.f17812e = i11;
                if (i11 > 7) {
                    this.f17810c = i10 + 1;
                    this.f17812e = i11 - 8;
                }
                while (true) {
                    i8++;
                    if (i8 > this.f17810c) {
                        a();
                        break;
                    } else if (p(i8)) {
                        this.f17810c++;
                        i8 += 2;
                    }
                }
                break;
            case 2:
                int i12 = i2 / 8;
                int i13 = this.b + i12;
                this.b = i13;
                int i14 = (i2 - (i12 * 8)) + this.f17810c;
                this.f17810c = i14;
                if (i14 > 7) {
                    this.b = i13 + 1;
                    this.f17810c = i14 - 8;
                }
                a();
                break;
        }
    }

    public void s(int i2) {
        com.google.android.exoplayer2.util.c.i(this.f17810c == 0);
        this.b += i2;
        a();
    }

    public x(byte[] bArr, int i2, int i3) {
        this.f17809a = 3;
        this.f17811d = bArr;
        this.f17810c = i2;
        this.b = i3;
        this.f17812e = 0;
        a();
    }

    public x(byte[] bArr) {
        this.f17809a = 0;
        this.f17811d = bArr;
        this.b = bArr.length;
    }

    public x(byte[] bArr, int i2) {
        this.f17809a = 2;
        this.f17811d = bArr;
        this.f17812e = i2;
    }

    public x() {
        this.f17809a = 2;
        this.f17811d = com.google.android.exoplayer2.util.x.f19763f;
    }
}
