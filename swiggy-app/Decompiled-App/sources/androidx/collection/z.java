package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2212a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2216f;

    public z(int i2) {
        this.f2212a = w0.f2204a;
        int[] iArr = r.f2192a;
        this.b = iArr;
        this.f2213c = iArr;
        if (i2 >= 0) {
            e(w0.d(i2));
        } else {
            in.swiggy.android.swiggylynx.utils.f.Q("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f2215e = 0;
        long[] jArr = this.f2212a;
        if (jArr != w0.f2204a) {
            kotlin.collections.u.n(jArr, -9187201950435737472L);
            long[] jArr2 = this.f2212a;
            int i2 = this.f2214d;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j2)) | j2;
        }
        this.f2216f = w0.a(this.f2214d) - this.f2215e;
    }

    public final int b(int i2) {
        int i3 = this.f2214d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f2212a;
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

    public final int c(int i2) {
        int iHashCode = Integer.hashCode(i2) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f2214d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f2212a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i6) & i5;
                if (this.b[iNumberOfTrailingZeros] == i2) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
    }

    public final int d(int i2) {
        int iC = c(i2);
        if (iC >= 0) {
            return this.f2213c[iC];
        }
        return -1;
    }

    public final void e(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, w0.c(i2)) : 0;
        this.f2214d = iMax;
        if (iMax == 0) {
            jArr = w0.f2204a;
        } else {
            int i3 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i3];
            Arrays.fill(jArr2, 0, i3, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f2212a = jArr;
        int i4 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j2)) | j2;
        this.f2216f = w0.a(this.f2214d) - this.f2215e;
        this.b = new int[iMax];
        this.f2213c = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[LOOP:0: B:14:0x0023->B:28:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (zVar.f2215e != this.f2215e) {
            return false;
        }
        int[] iArr = this.b;
        int[] iArr2 = this.f2213c;
        long[] jArr = this.f2212a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            loop0: while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            int i7 = iArr2[i5];
                            int iC = zVar.c(i6);
                            if (iC < 0 || i7 != zVar.f2213c[iC]) {
                                break loop0;
                            }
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
            return false;
        }
        return true;
    }

    public final void f(int i2, int i3) {
        long j2;
        long j3;
        int i4;
        int i5;
        long j4;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i6 = i2;
        int i7 = -862048943;
        int iHashCode = Integer.hashCode(i6) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f2214d;
        int i12 = i9 & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f2212a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            int i16 = 1;
            int i17 = i13;
            int i18 = 0;
            long j5 = (((-i15) >> 63) & (jArr2[i14 + 1] << (64 - i15))) | (jArr2[i14] >>> i15);
            long j6 = i10;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i12) & i11;
                int i19 = i7;
                if (this.b[iNumberOfTrailingZeros] == i6) {
                    break loop0;
                }
                j8 &= j8 - 1;
                i7 = i19;
            }
            int i20 = i7;
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int iB = b(i9);
                long j9 = 255;
                if (this.f2216f != 0 || ((this.f2212a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    j2 = j6;
                    j3 = 255;
                    i4 = 1;
                    i5 = 0;
                    j4 = 128;
                } else {
                    int i21 = this.f2214d;
                    if (i21 > 8) {
                        j4 = 128;
                        long j10 = this.f2215e;
                        kotlin.u uVar = kotlin.v.b;
                        if (Long.compare((j10 * 32) ^ Long.MIN_VALUE, (((long) i21) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.f2212a;
                            int i22 = this.f2214d;
                            int[] iArr3 = this.b;
                            int[] iArr4 = this.f2213c;
                            int i23 = (i22 + 7) >> 3;
                            int i24 = 0;
                            while (i24 < i23) {
                                long j11 = jArr3[i24] & (-9187201950435737472L);
                                jArr3[i24] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
                                i24++;
                                j9 = j9;
                                j6 = j6;
                            }
                            j2 = j6;
                            j3 = j9;
                            char c2 = 7;
                            int iA = kotlin.collections.x.A(jArr3);
                            int i25 = iA - 1;
                            jArr3[i25] = (jArr3[i25] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iA] = jArr3[0];
                            int i26 = 0;
                            while (i26 != i22) {
                                int i27 = i26 >> 3;
                                int i28 = (i26 & 7) << 3;
                                long j12 = (jArr3[i27] >> i28) & j3;
                                if (j12 != 128 && j12 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr3[i26]) * i20;
                                    int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i30 = i29 >>> 7;
                                    int iB2 = b(i30);
                                    int i31 = i30 & i22;
                                    char c3 = c2;
                                    if (((iB2 - i31) & i22) / 8 == ((i26 - i31) & i22) / 8) {
                                        int i32 = i18;
                                        jArr3[i27] = (((long) (i29 & 127)) << i28) | (jArr3[i27] & (~(j3 << i28)));
                                        jArr3[jArr3.length - 1] = (jArr3[i32] & 72057594037927935L) | Long.MIN_VALUE;
                                        i26++;
                                        i16 = i16;
                                        c2 = c3;
                                        i18 = i32;
                                    } else {
                                        int i33 = i16;
                                        int i34 = i18;
                                        int i35 = iB2 >> 3;
                                        long j13 = jArr3[i35];
                                        int i36 = (iB2 & 7) << 3;
                                        if (((j13 >> i36) & j3) == 128) {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i35] = ((~(j3 << i36)) & j13) | (((long) (i29 & 127)) << i36);
                                            jArr3[i27] = (jArr3[i27] & (~(j3 << i28))) | (128 << i28);
                                            iArr[iB2] = iArr[i26];
                                            iArr[i26] = i34;
                                            iArr2[iB2] = iArr2[i26];
                                            iArr2[i26] = i34;
                                        } else {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i35] = (((long) (i29 & 127)) << i36) | ((~(j3 << i36)) & j13);
                                            int i37 = iArr[iB2];
                                            iArr[iB2] = iArr[i26];
                                            iArr[i26] = i37;
                                            int i38 = iArr2[iB2];
                                            iArr2[iB2] = iArr2[i26];
                                            iArr2[i26] = i38;
                                            i26--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i34] & 72057594037927935L) | Long.MIN_VALUE;
                                        i26++;
                                        i16 = i33;
                                        c2 = c3;
                                        i18 = i34;
                                        iArr3 = iArr;
                                        iArr4 = iArr2;
                                    }
                                } else {
                                    i26++;
                                }
                            }
                            i4 = i16;
                            i5 = i18;
                            this.f2216f = w0.a(this.f2214d) - this.f2215e;
                        }
                        iB = b(i9);
                    } else {
                        j4 = 128;
                    }
                    j2 = j6;
                    j3 = 255;
                    i4 = 1;
                    i5 = 0;
                    int iB3 = w0.b(this.f2214d);
                    long[] jArr4 = this.f2212a;
                    int[] iArr5 = this.b;
                    int[] iArr6 = this.f2213c;
                    int i39 = this.f2214d;
                    e(iB3);
                    long[] jArr5 = this.f2212a;
                    int[] iArr7 = this.b;
                    int[] iArr8 = this.f2213c;
                    int i40 = this.f2214d;
                    int i41 = 0;
                    while (i41 < i39) {
                        if (((jArr4[i41 >> 3] >> ((i41 & 7) << 3)) & 255) < j4) {
                            int i42 = iArr5[i41];
                            int iHashCode3 = Integer.hashCode(i42) * i20;
                            int i43 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB4 = b(i43 >>> 7);
                            jArr = jArr5;
                            long j14 = i43 & 127;
                            int i44 = iB4 >> 3;
                            int i45 = (iB4 & 7) << 3;
                            long j15 = (jArr[i44] & (~(255 << i45))) | (j14 << i45);
                            jArr[i44] = j15;
                            jArr[(((iB4 - 7) & i40) + (i40 & 7)) >> 3] = j15;
                            iArr7[iB4] = i42;
                            iArr8[iB4] = iArr6[i41];
                        } else {
                            jArr = jArr5;
                        }
                        i41++;
                        jArr5 = jArr;
                    }
                    iB = b(i9);
                }
                this.f2215e++;
                int i46 = this.f2216f;
                long[] jArr6 = this.f2212a;
                int i47 = iB >> 3;
                long j16 = jArr6[i47];
                int i48 = (iB & 7) << 3;
                if (((j16 >> i48) & j3) == j4) {
                    i5 = i4;
                }
                this.f2216f = i46 - i5;
                int i49 = this.f2214d;
                long j17 = (j16 & (~(j3 << i48))) | (j2 << i48);
                jArr6[i47] = j17;
                jArr6[(((iB - 7) & i49) + (i49 & 7)) >> 3] = j17;
                iNumberOfTrailingZeros = ~iB;
                break;
            }
            i13 = i17 + 8;
            i12 = (i12 + i13) & i11;
            i6 = i2;
            i7 = i20;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.b[iNumberOfTrailingZeros] = i2;
        this.f2213c[iNumberOfTrailingZeros] = i3;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        int[] iArr2 = this.f2213c;
        long[] jArr = this.f2212a;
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
                        int i5 = (i2 << 3) + i4;
                        int i6 = iArr[i5];
                        iHashCode += Integer.hashCode(iArr2[i5]) ^ Integer.hashCode(i6);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[DONT_INVERT, PHI: r8
  0x0068: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002e, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x006a A[LOOP:0: B:9:0x0020->B:21:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[EDGE_INSN: B:25:0x006d->B:22:0x006d BREAK  A[LOOP:0: B:9:0x0020->B:21:0x006a], SYNTHETIC] */
    public final String toString() {
        if (this.f2215e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        int[] iArr2 = this.f2213c;
        long[] jArr = this.f2212a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            int i8 = iArr2[i6];
                            sb.append(i7);
                            sb.append("=");
                            sb.append(i8);
                            i3++;
                            if (i3 < this.f2215e) {
                                sb.append(", ");
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ z() {
        this(6);
    }
}
