package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2106a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2109e;

    public c0(int i2) {
        this.f2106a = w0.f2204a;
        this.b = r.f2192a;
        if (i2 >= 0) {
            f(w0.d(i2));
        } else {
            in.swiggy.android.swiggylynx.utils.f.Q("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(int i2) {
        int i3 = this.f2108d;
        this.b[d(i2)] = i2;
        return this.f2108d != i3;
    }

    public final void b() {
        this.f2108d = 0;
        long[] jArr = this.f2106a;
        if (jArr != w0.f2204a) {
            kotlin.collections.u.n(jArr, -9187201950435737472L);
            long[] jArr2 = this.f2106a;
            int i2 = this.f2107c;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j2)) | j2;
        }
        this.f2109e = w0.a(this.f2107c) - this.f2108d;
    }

    public final boolean c(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f2107c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f2106a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(int i2) {
        long j2;
        long j3;
        int i3;
        long j4;
        long[] jArr;
        int[] iArr;
        int i4;
        int i5 = -862048943;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f2107c;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr2 = this.f2106a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            long j5 = ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr2[i12] >>> i13);
            long j6 = i8;
            int i15 = i11;
            int i16 = 0;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L);
            while (j8 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j8) >> 3)) & i9;
                int i17 = i5;
                int i18 = i16;
                if (this.b[iNumberOfTrailingZeros] == i2) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i5 = i17;
                i16 = i18;
            }
            int i19 = i5;
            int i20 = i16;
            char c2 = '\b';
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iE = e(i7);
                long j9 = 255;
                if (this.f2109e != 0 || ((this.f2106a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    j2 = 255;
                    j3 = j6;
                    i3 = 1;
                    j4 = 128;
                } else {
                    int i21 = this.f2107c;
                    if (i21 > 8) {
                        j4 = 128;
                        long j10 = this.f2108d;
                        kotlin.u uVar = kotlin.v.b;
                        if (Long.compare((j10 * 32) ^ Long.MIN_VALUE, (((long) i21) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.f2106a;
                            int i22 = this.f2107c;
                            int[] iArr2 = this.b;
                            int i23 = (i22 + 7) >> 3;
                            int i24 = i20;
                            while (i24 < i23) {
                                char c3 = c2;
                                long j11 = jArr3[i24] & (-9187201950435737472L);
                                jArr3[i24] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
                                i24++;
                                j6 = j6;
                                c2 = c3;
                                j9 = j9;
                            }
                            j2 = j9;
                            j3 = j6;
                            int iA = kotlin.collections.x.A(jArr3);
                            int i25 = iA - 1;
                            long j12 = 72057594037927935L;
                            jArr3[i25] = (jArr3[i25] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iA] = jArr3[i20];
                            int i26 = i20;
                            while (i26 != i22) {
                                int i27 = i26 >> 3;
                                int i28 = (i26 & 7) << 3;
                                long j13 = (jArr3[i27] >> i28) & j2;
                                if (j13 != 128 && j13 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i26]) * i19;
                                    int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i30 = i29 >>> 7;
                                    int iE2 = e(i30);
                                    int i31 = i30 & i22;
                                    if (((iE2 - i31) & i22) / 8 == ((i26 - i31) & i22) / 8) {
                                        long j14 = j12;
                                        jArr3[i27] = (((long) (i29 & 127)) << i28) | ((~(j2 << i28)) & jArr3[i27]);
                                        jArr3[jArr3.length - i14] = (jArr3[i20] & j14) | Long.MIN_VALUE;
                                        i26++;
                                        j12 = j14;
                                    } else {
                                        long j15 = j12;
                                        int i32 = iE2 >> 3;
                                        long j16 = jArr3[i32];
                                        int i33 = (iE2 & 7) << 3;
                                        if (((j16 >> i33) & j2) == 128) {
                                            iArr = iArr2;
                                            int i34 = i26;
                                            jArr3[i32] = ((~(j2 << i33)) & j16) | (((long) (i29 & 127)) << i33);
                                            jArr3[i27] = (jArr3[i27] & (~(j2 << i28))) | (128 << i28);
                                            iArr[iE2] = iArr[i34];
                                            iArr[i34] = i20;
                                            i4 = i34;
                                        } else {
                                            iArr = iArr2;
                                            int i35 = i26;
                                            jArr3[i32] = (((long) (i29 & 127)) << i33) | ((~(j2 << i33)) & j16);
                                            int i36 = iArr[iE2];
                                            iArr[iE2] = iArr[i35];
                                            iArr[i35] = i36;
                                            i4 = i35 - 1;
                                        }
                                        jArr3[jArr3.length - i14] = (jArr3[i20] & j15) | Long.MIN_VALUE;
                                        i26 = i4 + i14;
                                        i14 = i14;
                                        j12 = j15;
                                        iArr2 = iArr;
                                    }
                                } else {
                                    i26++;
                                }
                            }
                            i3 = i14;
                            this.f2109e = w0.a(this.f2107c) - this.f2108d;
                        }
                        iE = e(i7);
                    } else {
                        j4 = 128;
                    }
                    j2 = 255;
                    j3 = j6;
                    i3 = 1;
                    int iB = w0.b(this.f2107c);
                    long[] jArr4 = this.f2106a;
                    int[] iArr3 = this.b;
                    int i37 = this.f2107c;
                    f(iB);
                    long[] jArr5 = this.f2106a;
                    int[] iArr4 = this.b;
                    int i38 = this.f2107c;
                    int i39 = i20;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < j4) {
                            int i40 = iArr3[i39];
                            int iHashCode3 = Integer.hashCode(i40) * i19;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int iE3 = e(i41 >>> 7);
                            long j17 = i41 & 127;
                            int i42 = iE3 >> 3;
                            int i43 = (iE3 & 7) << 3;
                            jArr = jArr5;
                            long j18 = (jArr5[i42] & (~(255 << i43))) | (j17 << i43);
                            jArr[i42] = j18;
                            jArr[(((iE3 - 7) & i38) + (i38 & 7)) >> 3] = j18;
                            iArr4[iE3] = i40;
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iE = e(i7);
                }
                this.f2108d += i3;
                int i44 = this.f2109e;
                long[] jArr6 = this.f2106a;
                int i45 = iE >> 3;
                long j19 = jArr6[i45];
                int i46 = (iE & 7) << 3;
                if (((j19 >> i46) & j2) != j4) {
                    i3 = i20;
                }
                this.f2109e = i44 - i3;
                int i47 = this.f2107c;
                long j20 = (j19 & (~(j2 << i46))) | (j3 << i46);
                jArr6[i45] = j20;
                jArr6[(((iE - 7) & i47) + (i47 & 7)) >> 3] = j20;
                return iE;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i5 = i19;
        }
    }

    public final int e(int i2) {
        int i3 = this.f2107c;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f2106a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = j2 & ((~j2) << 7) & (-9187201950435737472L);
            if (j3 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j3) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (c0Var.f2108d != this.f2108d) {
            return false;
        }
        int[] iArr = this.b;
        long[] jArr = this.f2106a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128 && !c0Var.c(iArr[(i2 << 3) + i4])) {
                            return false;
                        }
                        j2 >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 != length) {
                            i2++;
                        }
                    }
                } else if (i2 != length) {
                    i2++;
                }
            }
        }
        return true;
    }

    public final void f(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, w0.c(i2)) : 0;
        this.f2107c = iMax;
        if (iMax == 0) {
            jArr = w0.f2204a;
        } else {
            int i3 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i3];
            Arrays.fill(jArr2, 0, i3, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f2106a = jArr;
        int i4 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j2)) | j2;
        this.f2109e = w0.a(this.f2107c) - this.f2108d;
        this.b = new int[iMax];
    }

    public final boolean g(int i2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f2107c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f2106a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.b[iNumberOfTrailingZeros] == i2) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            h(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final void h(int i2) {
        this.f2108d--;
        long[] jArr = this.f2106a;
        int i3 = this.f2107c;
        int i4 = i2 >> 3;
        int i5 = (i2 & 7) << 3;
        long j2 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j2;
        jArr[(((i2 - 7) & i3) + (i3 & 7)) >> 3] = j2;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        long[] jArr = this.f2106a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        int iHashCode = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        iHashCode = Integer.hashCode(iArr[(i2 << 3) + i4]) + iHashCode;
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return iHashCode;
                }
            }
            if (i2 == length) {
                return iHashCode;
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[DONT_INVERT, PHI: r5
  0x005b: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0024, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:0: B:5:0x0016->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.b;
        long[] jArr = this.f2106a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j2) < 128) {
                        int i6 = iArr[(i2 << 3) + i5];
                        if (i3 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i6);
                        i3++;
                    }
                    j2 >>= 8;
                }
                if (i4 == 8) {
                    if (i2 == length) {
                        i2++;
                    }
                }
                sb.append((CharSequence) "]");
                break;
            }
            if (i2 == length) {
                sb.append((CharSequence) "]");
                break;
            }
            i2++;
        }
        return sb.toString();
    }

    public /* synthetic */ c0() {
        this(6);
    }
}
