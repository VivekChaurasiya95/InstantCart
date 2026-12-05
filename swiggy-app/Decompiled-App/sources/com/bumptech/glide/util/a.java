package com.bumptech.glide.util;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.util.x;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f15602a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15603c;

    public a(int i2) {
        this.f15602a = new byte[i2];
        this.f15603c = i2;
    }

    public void A(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 >= 0 && i2 <= this.f15603c);
        this.b = i2;
    }

    public void B(int i2) {
        A(this.b + i2);
    }

    public int a() {
        return this.f15603c - this.b;
    }

    public void b(int i2) {
        byte[] bArr = this.f15602a;
        if (i2 > bArr.length) {
            this.f15602a = Arrays.copyOf(bArr, i2);
        }
    }

    public void c(int i2, byte[] bArr, int i3) {
        System.arraycopy(this.f15602a, this.b, bArr, i2, i3);
        this.b += i3;
    }

    public int d() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 24;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 16) | i4;
        int i7 = i2 + 3;
        this.b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.b = i2 + 4;
        return (bArr[i7] & 255) | i8;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    public String e() {
        int i2;
        if (a() == 0) {
            return null;
        }
        int i3 = this.b;
        while (i3 < this.f15603c) {
            byte b = this.f15602a[i3];
            int i4 = x.f19759a;
            if (b == 10 || b == 13) {
                break;
            }
            i3++;
        }
        int i5 = this.b;
        if (i3 - i5 >= 3) {
            byte[] bArr = this.f15602a;
            if (bArr[i5] == -17 && bArr[i5 + 1] == -69 && bArr[i5 + 2] == -65) {
                this.b = i5 + 3;
            }
        }
        byte[] bArr2 = this.f15602a;
        int i6 = this.b;
        int i7 = x.f19759a;
        String str = new String(bArr2, i6, i3 - i6, com.google.common.base.i.f22913c);
        this.b = i3;
        int i8 = this.f15603c;
        if (i3 != i8) {
            byte[] bArr3 = this.f15602a;
            if (bArr3[i3] == 13) {
                int i9 = i3 + 1;
                this.b = i9;
                if (i9 != i8) {
                    i2 = this.b;
                    if (bArr3[i2] == 10) {
                        this.b = i2 + 1;
                    }
                }
            } else {
                i2 = this.b;
                if (bArr3[i2] == 10) {
                    this.b = i2 + 1;
                }
            }
        }
        return str;
    }

    public int f() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        int i7 = i2 + 3;
        this.b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.b = i2 + 4;
        return ((bArr[i7] & 255) << 24) | i8;
    }

    public long g() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i2 + 4;
        this.b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i2 + 5;
        this.b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i2 + 6;
        this.b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i2 + 7;
        this.b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 48);
        this.b = i2 + 8;
        return ((((long) bArr[i9]) & 255) << 56) | j8;
    }

    public long h() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        this.b = i2 + 4;
        return ((((long) bArr[i5]) & 255) << 24) | j4;
    }

    public int i() {
        int iF = f();
        if (iF >= 0) {
            return iF;
        }
        defpackage.e.f(a1.i(29, iF, "Top bit not zero: "));
        return 0;
    }

    public int j() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = bArr[i2] & 255;
        this.b = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public long k() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j2 = (((long) bArr[i2]) & 255) << 56;
        int i4 = i2 + 2;
        this.b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i2 + 3;
        this.b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i2 + 4;
        this.b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i2 + 5;
        this.b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i2 + 6;
        this.b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i2 + 7;
        this.b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 8);
        this.b = i2 + 8;
        return (((long) bArr[i9]) & 255) | j8;
    }

    public String l() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.b;
        while (i2 < this.f15603c && this.f15602a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.f15602a;
        int i3 = this.b;
        int i4 = x.f19759a;
        String str = new String(bArr, i3, i2 - i3, com.google.common.base.i.f22913c);
        this.b = i2;
        if (i2 < this.f15603c) {
            this.b = i2 + 1;
        }
        return str;
    }

    public String m(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.b;
        int i4 = (i3 + i2) - 1;
        int i5 = (i4 >= this.f15603c || this.f15602a[i4] != 0) ? i2 : i2 - 1;
        byte[] bArr = this.f15602a;
        int i6 = x.f19759a;
        String str = new String(bArr, i3, i5, com.google.common.base.i.f22913c);
        this.b += i2;
        return str;
    }

    public short n() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public String o(int i2, Charset charset) {
        String str = new String(this.f15602a, this.b, i2, charset);
        this.b += i2;
        return str;
    }

    public int p() {
        return q() | (q() << 21) | (q() << 14) | (q() << 7);
    }

    public int q() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        this.b = i2 + 1;
        return bArr[i2] & 255;
    }

    public long r() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j2 = (((long) bArr[i2]) & 255) << 24;
        int i4 = i2 + 2;
        this.b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i2 + 3;
        this.b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        this.b = i2 + 4;
        return (((long) bArr[i5]) & 255) | j4;
    }

    public int s() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 16;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.b = i2 + 3;
        return (bArr[i5] & 255) | i6;
    }

    public int t() {
        int iD = d();
        if (iD >= 0) {
            return iD;
        }
        defpackage.e.f(a1.i(29, iD, "Top bit not zero: "));
        return 0;
    }

    public long u() {
        long jK = k();
        if (jK >= 0) {
            return jK;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(jK);
        throw new IllegalStateException(sb.toString());
    }

    public int v() {
        byte[] bArr = this.f15602a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public long w() {
        int i2;
        int i3;
        long j2 = this.f15602a[this.b];
        int i4 = 7;
        while (true) {
            if (i4 >= 0) {
                int i5 = 1 << i4;
                if ((((long) i5) & j2) == 0) {
                    if (i4 < 6) {
                        j2 &= (long) (i5 - 1);
                        i3 = 7 - i4;
                        break;
                    }
                    if (i4 == 7) {
                        i3 = 1;
                        break;
                    }
                } else {
                    i4--;
                }
            }
            i3 = 0;
            break;
        }
        if (i3 == 0) {
            StringBuilder sb = new StringBuilder(55);
            sb.append("Invalid UTF-8 sequence first byte: ");
            sb.append(j2);
            throw new NumberFormatException(sb.toString());
        }
        for (i2 = 1; i2 < i3; i2++) {
            byte b = this.f15602a[this.b + i2];
            if ((b & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(62);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j2);
                throw new NumberFormatException(sb2.toString());
            }
            j2 = (j2 << 6) | ((long) (b & 63));
        }
        this.b += i3;
        return j2;
    }

    public void x(int i2) {
        byte[] bArr = this.f15602a;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        y(i2, bArr);
    }

    public void y(int i2, byte[] bArr) {
        this.f15602a = bArr;
        this.f15603c = i2;
        this.b = 0;
    }

    public void z(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 >= 0 && i2 <= this.f15602a.length);
        this.f15603c = i2;
    }

    public a() {
        this.f15602a = x.f19763f;
    }

    public a(byte[] bArr) {
        this.f15602a = bArr;
        this.f15603c = bArr.length;
    }

    public a(byte[] bArr, int i2) {
        this.f15602a = bArr;
        this.f15603c = i2;
    }
}
