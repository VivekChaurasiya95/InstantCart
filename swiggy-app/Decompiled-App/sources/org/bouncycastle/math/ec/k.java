package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f89741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f89742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f89743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f89744j;

    public k(int i2, int[] iArr, u uVar) {
        this.f89742h = i2;
        this.f89741g = iArr.length == 1 ? 2 : 3;
        this.f89743i = iArr;
        this.f89744j = uVar;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m a(m mVar) {
        u uVar = (u) this.f89744j.clone();
        uVar.c(((k) mVar).f89744j);
        return new k(this.f89742h, this.f89743i, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m b() {
        u uVar;
        int i2 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVar2 = this.f89744j;
        if (uVar2.f89778a.length == 0) {
            uVar = new u(new long[]{1});
        } else {
            int iMax = Math.max(1, uVar2.k());
            long[] jArr = new long[iMax];
            long[] jArr2 = uVar2.f89778a;
            System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, iMax));
            jArr[0] = 1 ^ jArr[0];
            uVar = new u(jArr);
        }
        return new k(i2, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final int c() {
        return this.f89744j.f();
    }

    @Override // org.bouncycastle.math.ec.m
    public final m d(m mVar) {
        return j(mVar.g());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f89742h == kVar.f89742h && this.f89741g == kVar.f89741g && Arrays.equals(this.f89743i, kVar.f89743i) && this.f89744j.equals(kVar.f89744j);
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return this.f89742h;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m g() {
        int i2;
        int i3 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVar = this.f89744j;
        int iF = uVar.f();
        if (iF == 0) {
            kotlinx.io.a.z();
            return null;
        }
        int i4 = 1;
        if (iF != 1) {
            u uVar2 = (u) uVar.clone();
            int i5 = (i3 + 63) >>> 6;
            u uVar3 = new u(i5);
            long[] jArr = uVar3.f89778a;
            u.h(jArr, i3);
            int length = iArr.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                u.h(jArr, iArr[length]);
            }
            int iG = 0;
            u.h(jArr, 0);
            u uVar4 = new u(i5);
            uVar4.f89778a[0] = 1;
            u uVar5 = new u(i5);
            int[] iArr2 = new int[2];
            iArr2[0] = iF;
            iArr2[1] = i3 + 1;
            u[] uVarArr = {uVar2, uVar3};
            int[] iArr3 = new int[2];
            iArr3[0] = 1;
            iArr3[1] = 0;
            u[] uVarArr2 = {uVar4, uVar5};
            int i6 = iArr2[1];
            int i7 = i6 - iArr2[0];
            while (true) {
                if (i7 < 0) {
                    i7 = -i7;
                    iArr2[i4] = i6;
                    iArr3[i4] = iG;
                    i4 = 1 - i4;
                    i6 = iArr2[i4];
                    iG = iArr3[i4];
                }
                i2 = 1 - i4;
                uVarArr[i4].b(uVarArr[i2], iArr2[i2], i7);
                int iG2 = uVarArr[i4].g(i6);
                if (iG2 == 0) {
                    break;
                }
                int i8 = iArr3[i2];
                uVarArr2[i4].b(uVarArr2[i2], i8, i7);
                int i9 = i8 + i7;
                if (i9 > iG) {
                    iG = i9;
                } else if (i9 == iG) {
                    iG = uVarArr2[i4].g(iG);
                }
                i7 += iG2 - i6;
                i6 = iG2;
            }
            uVar = uVarArr2[i2];
        }
        return new k(i3, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return this.f89744j.m();
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.y(this.f89743i) ^ (this.f89744j.hashCode() ^ this.f89742h);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        for (long j2 : this.f89744j.f89778a) {
            if (j2 != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m j(m mVar) {
        int i2;
        int i3 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVar = this.f89744j;
        u uVar2 = ((k) mVar).f89744j;
        int iF = uVar.f();
        if (iF != 0) {
            int iF2 = uVar2.f();
            if (iF2 != 0) {
                if (iF > iF2) {
                    iF2 = iF;
                    iF = iF2;
                } else {
                    uVar2 = uVar;
                    uVar = uVar2;
                }
                int i4 = (iF + 63) >>> 6;
                int i5 = (iF2 + 63) >>> 6;
                int i6 = ((iF + iF2) + 62) >>> 6;
                if (i4 == 1) {
                    long j2 = uVar2.f89778a[0];
                    if (j2 != 1) {
                        long[] jArr = new long[i6];
                        u.o(j2, uVar.f89778a, i5, jArr);
                        uVar = new u(jArr, u.p(jArr, i6, i3, iArr));
                    }
                } else {
                    int i7 = (iF2 + 70) >>> 6;
                    int[] iArr2 = new int[16];
                    int i8 = i7 << 4;
                    long[] jArr2 = new long[i8];
                    iArr2[1] = i7;
                    System.arraycopy(uVar.f89778a, 0, jArr2, i7, i5);
                    int i9 = 2;
                    int i10 = i7;
                    while (i9 < 16) {
                        int i11 = i10 + i7;
                        iArr2[i9] = i11;
                        if ((i9 & 1) == 0) {
                            u.q(jArr2, i11 >>> 1, jArr2, i11, i7, 1);
                        } else {
                            int i12 = i11 - i7;
                            for (int i13 = 0; i13 < i7; i13++) {
                                jArr2[i11 + i13] = jArr2[i7 + i13] ^ jArr2[i12 + i13];
                            }
                        }
                        i9++;
                        i10 = i11;
                    }
                    long[] jArr3 = new long[i8];
                    u.q(jArr2, 0, jArr3, 0, i8, 4);
                    long[] jArr4 = uVar2.f89778a;
                    int i14 = i6 << 3;
                    long[] jArr5 = new long[i14];
                    int i15 = 0;
                    while (i15 < i4) {
                        int i16 = i7;
                        int i17 = i15;
                        long j3 = jArr4[i15];
                        while (true) {
                            i2 = i14;
                            long j4 = j3;
                            int i18 = iArr2[((int) j3) & 15];
                            int i19 = iArr2[((int) (j4 >>> 4)) & 15];
                            i7 = i16;
                            for (int i20 = 0; i20 < i7; i20++) {
                                int i21 = i17 + i20;
                                jArr5[i21] = jArr5[i21] ^ (jArr2[i18 + i20] ^ jArr3[i19 + i20]);
                            }
                            long j5 = j4 >>> 8;
                            if (j5 == 0) {
                                break;
                            }
                            i17 += i6;
                            i16 = i7;
                            j3 = j5;
                            i14 = i2;
                        }
                        i15++;
                        i14 = i2;
                    }
                    while (true) {
                        int i22 = i14 - i6;
                        if (i22 == 0) {
                            break;
                        }
                        u.d(jArr5, i22 - i6, jArr5, i22, i6, 8);
                        i14 = i22;
                    }
                    uVar2 = new u(jArr5, u.p(jArr5, i6, i3, iArr));
                    uVar = uVar2;
                }
            } else {
                uVar = uVar2;
            }
        }
        return new k(i3, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m k(m mVar, m mVar2, m mVar3) {
        return l(mVar, mVar2, mVar3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m l(m mVar, m mVar2, m mVar3) {
        u uVar = this.f89744j;
        u uVar2 = ((k) mVar).f89744j;
        u uVar3 = ((k) mVar2).f89744j;
        u uVar4 = ((k) mVar3).f89744j;
        int i2 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVarN = uVar.n(uVar2);
        u uVarN2 = uVar3.n(uVar4);
        if (uVarN == uVar || uVarN == uVar2) {
            uVarN = (u) uVarN.clone();
        }
        uVarN.c(uVarN2);
        long[] jArr = uVarN.f89778a;
        int iP = u.p(jArr, jArr.length, i2, iArr);
        if (iP < jArr.length) {
            long[] jArr2 = new long[iP];
            uVarN.f89778a = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, iP);
        }
        return new k(i2, iArr, uVarN);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m m() {
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m n() {
        u uVar = this.f89744j;
        for (long j2 : uVar.f89778a) {
            if (j2 != 0) {
                if (uVar.m()) {
                    break;
                }
                return q(this.f89742h - 1);
            }
        }
        return this;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m o() {
        int i2 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVar = this.f89744j;
        int iK = uVar.k();
        if (iK != 0) {
            int i3 = iK << 1;
            long[] jArr = new long[i3];
            int i4 = 0;
            while (i4 < i3) {
                long j2 = uVar.f89778a[i4 >>> 1];
                int i5 = i4 + 1;
                jArr[i4] = u.l((int) j2);
                i4 += 2;
                jArr[i5] = u.l((int) (j2 >>> 32));
            }
            uVar = new u(jArr, u.p(jArr, i3, i2, iArr));
        }
        return new k(i2, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m p(m mVar, m mVar2) {
        u uVar;
        int[] iArr = this.f89743i;
        int i2 = this.f89742h;
        u uVar2 = this.f89744j;
        u uVar3 = ((k) mVar).f89744j;
        u uVar4 = ((k) mVar2).f89744j;
        int iK = uVar2.k();
        if (iK == 0) {
            uVar = uVar2;
        } else {
            int i3 = iK << 1;
            long[] jArr = new long[i3];
            int i4 = 0;
            while (i4 < i3) {
                long j2 = uVar2.f89778a[i4 >>> 1];
                int i5 = i4 + 1;
                jArr[i4] = u.l((int) j2);
                i4 += 2;
                jArr[i5] = u.l((int) (j2 >>> 32));
            }
            uVar = new u(jArr, i3);
        }
        u uVarN = uVar3.n(uVar4);
        if (uVar == uVar2) {
            uVar = (u) uVar.clone();
        }
        uVar.c(uVarN);
        long[] jArr2 = uVar.f89778a;
        int iP = u.p(jArr2, jArr2.length, i2, iArr);
        if (iP < jArr2.length) {
            long[] jArr3 = new long[iP];
            uVar.f89778a = jArr3;
            System.arraycopy(jArr2, 0, jArr3, 0, iP);
        }
        return new k(i2, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m q(int i2) {
        if (i2 < 1) {
            return this;
        }
        int i3 = this.f89742h;
        int[] iArr = this.f89743i;
        u uVar = this.f89744j;
        int iK = uVar.k();
        if (iK != 0) {
            int i4 = ((i3 + 63) >>> 6) << 1;
            long[] jArr = new long[i4];
            System.arraycopy(uVar.f89778a, 0, jArr, 0, iK);
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                int i5 = iK << 1;
                while (true) {
                    iK--;
                    if (iK >= 0) {
                        long j2 = jArr[iK];
                        jArr[i5 - 1] = u.l((int) (j2 >>> 32));
                        i5 -= 2;
                        jArr[i5] = u.l((int) j2);
                    }
                }
                iK = u.p(jArr, i4, i3, iArr);
            }
            uVar = new u(jArr, iK);
        }
        return new k(i3, iArr, uVar);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        long[] jArr = this.f89744j.f89778a;
        return jArr.length > 0 && (jArr[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        u uVar = this.f89744j;
        int iK = uVar.k();
        if (iK == 0) {
            return a.f89546a;
        }
        int i2 = iK - 1;
        long j2 = uVar.f89778a[i2];
        byte[] bArr = new byte[8];
        int i3 = 0;
        boolean z = false;
        for (int i4 = 7; i4 >= 0; i4--) {
            byte b = (byte) (j2 >>> (i4 * 8));
            if (z || b != 0) {
                bArr[i3] = b;
                i3++;
                z = true;
            }
        }
        byte[] bArr2 = new byte[(i2 * 8) + i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i5] = bArr[i5];
        }
        for (int i6 = iK - 2; i6 >= 0; i6--) {
            long j3 = uVar.f89778a[i6];
            int i7 = 7;
            while (i7 >= 0) {
                bArr2[i3] = (byte) (j3 >>> (i7 * 8));
                i7--;
                i3++;
            }
        }
        return new BigInteger(1, bArr2);
    }
}
