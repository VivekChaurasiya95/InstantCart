package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2118a = w0.f2204a;
    public long[] b = t.f2196a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f2119c = androidx.collection.internal.a.f2152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2122f;

    public e0(int i2) {
        if (i2 >= 0) {
            e(w0.d(i2));
        } else {
            in.swiggy.android.swiggylynx.utils.f.Q("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f2121e = 0;
        long[] jArr = this.f2118a;
        if (jArr != w0.f2204a) {
            kotlin.collections.u.n(jArr, -9187201950435737472L);
            long[] jArr2 = this.f2118a;
            int i2 = this.f2120d;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j2)) | j2;
        }
        kotlin.collections.u.l(0, this.f2120d, null, this.f2119c);
        this.f2122f = w0.a(this.f2120d) - this.f2121e;
    }

    public final boolean b(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f2120d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f2118a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int c(int i2) {
        int i3 = this.f2120d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f2118a;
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

    public final Object d(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f2120d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f2118a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f2119c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void e(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, w0.c(i2)) : 0;
        this.f2120d = iMax;
        if (iMax == 0) {
            jArr = w0.f2204a;
        } else {
            int i3 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i3];
            Arrays.fill(jArr2, 0, i3, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f2118a = jArr;
        int i4 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j2)) | j2;
        this.f2122f = w0.a(this.f2120d) - this.f2121e;
        this.b = new long[iMax];
        this.f2119c = new Object[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (e0Var.f2121e != this.f2121e) {
            return false;
        }
        long[] jArr = this.b;
        Object[] objArr = this.f2119c;
        long[] jArr2 = this.f2118a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr2[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            long j3 = jArr[i5];
                            Object obj2 = objArr[i5];
                            if (obj2 == null) {
                                if (e0Var.d(j3) != null || !e0Var.b(j3)) {
                                    return false;
                                }
                            } else if (!obj2.equals(e0Var.d(j3))) {
                                return false;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public final Object f(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f2120d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f2118a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f2121e--;
        long[] jArr2 = this.f2118a;
        int i9 = this.f2120d;
        int i10 = iNumberOfTrailingZeros >> 3;
        int i11 = (iNumberOfTrailingZeros & 7) << 3;
        long j6 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
        jArr2[i10] = j6;
        jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j6;
        Object[] objArr = this.f2119c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final void g(long j2, Object obj) {
        long j3;
        long j4;
        int i2;
        int i3;
        long j5;
        int iNumberOfTrailingZeros;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        int i4 = -862048943;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2120d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr3 = this.f2118a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            long j6 = ((jArr3[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr3[i11] >>> i12);
            long j7 = i7;
            int i14 = i10;
            int i15 = 0;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L);
            while (j9 != 0) {
                iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j9) >> 3)) & i8;
                int i16 = i4;
                if (this.b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
                j9 &= j9 - 1;
                i4 = i16;
            }
            int i17 = i4;
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iC = c(i6);
                if (this.f2122f != 0 || ((this.f2118a[iC >> 3] >> ((iC & 7) << 3)) & 255) == 254) {
                    j3 = 255;
                    j4 = j7;
                    i2 = 0;
                    i3 = 1;
                    j5 = 128;
                } else {
                    int i18 = this.f2120d;
                    if (i18 > 8) {
                        j5 = 128;
                        long j10 = this.f2121e;
                        kotlin.u uVar = kotlin.v.b;
                        if (Long.compare((j10 * 32) ^ Long.MIN_VALUE, (((long) i18) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.f2118a;
                            int i19 = this.f2120d;
                            long[] jArr5 = this.b;
                            Object[] objArr2 = this.f2119c;
                            int i20 = (i19 + 7) >> 3;
                            j3 = 255;
                            int i21 = 0;
                            while (i21 < i20) {
                                long j11 = jArr4[i21] & (-9187201950435737472L);
                                jArr4[i21] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
                                i21++;
                                i13 = i13;
                                i15 = i15;
                                j7 = j7;
                            }
                            j4 = j7;
                            i2 = i15;
                            int i22 = i13;
                            char c2 = 7;
                            int iA = kotlin.collections.x.A(jArr4);
                            int i23 = iA - 1;
                            long j12 = 72057594037927935L;
                            jArr4[i23] = (jArr4[i23] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iA] = jArr4[i2];
                            int i24 = i2;
                            while (i24 != i19) {
                                int i25 = i24 >> 3;
                                int i26 = (i24 & 7) << 3;
                                long j13 = (jArr4[i25] >> i26) & 255;
                                if (j13 != 128 && j13 == 254) {
                                    int iHashCode2 = Long.hashCode(jArr5[i24]) * i17;
                                    int i27 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i28 = i27 >>> 7;
                                    int iC2 = c(i28);
                                    int i29 = i28 & i19;
                                    char c3 = c2;
                                    if (((iC2 - i29) & i19) / 8 == ((i24 - i29) & i19) / 8) {
                                        int i30 = i22;
                                        long j14 = j12;
                                        jArr4[i25] = (((long) (i27 & 127)) << i26) | (jArr4[i25] & (~(255 << i26)));
                                        jArr4[jArr4.length - i30] = (jArr4[i2] & j14) | Long.MIN_VALUE;
                                        i24++;
                                        i22 = i30;
                                        c2 = c3;
                                        j12 = j14;
                                    } else {
                                        int i31 = i22;
                                        long j15 = j12;
                                        int i32 = iC2 >> 3;
                                        long j16 = jArr4[i32];
                                        int i33 = (iC2 & 7) << 3;
                                        if (((j16 >> i33) & 255) == 128) {
                                            jArr2 = jArr5;
                                            objArr = objArr2;
                                            jArr4[i32] = (j16 & (~(255 << i33))) | (((long) (i27 & 127)) << i33);
                                            jArr4[i25] = (jArr4[i25] & (~(255 << i26))) | (128 << i26);
                                            jArr2[iC2] = jArr2[i24];
                                            jArr2[i24] = 0;
                                            objArr[iC2] = objArr[i24];
                                            objArr[i24] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr2 = jArr5;
                                            jArr4[i32] = (((long) (i27 & 127)) << i33) | (j16 & (~(255 << i33)));
                                            long j17 = jArr2[iC2];
                                            jArr2[iC2] = jArr2[i24];
                                            jArr2[i24] = j17;
                                            Object obj2 = objArr[iC2];
                                            objArr[iC2] = objArr[i24];
                                            objArr[i24] = obj2;
                                            i24--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i2] & j15) | Long.MIN_VALUE;
                                        i24++;
                                        jArr5 = jArr2;
                                        i22 = i31;
                                        c2 = c3;
                                        j12 = j15;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i24++;
                                }
                            }
                            i3 = i22;
                            this.f2122f = w0.a(this.f2120d) - this.f2121e;
                        }
                        iC = c(i6);
                    } else {
                        j5 = 128;
                    }
                    j3 = 255;
                    j4 = j7;
                    i2 = 0;
                    i3 = 1;
                    int iB = w0.b(this.f2120d);
                    long[] jArr6 = this.f2118a;
                    long[] jArr7 = this.b;
                    Object[] objArr3 = this.f2119c;
                    int i34 = this.f2120d;
                    e(iB);
                    long[] jArr8 = this.f2118a;
                    long[] jArr9 = this.b;
                    Object[] objArr4 = this.f2119c;
                    int i35 = this.f2120d;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr6[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j5) {
                            long j18 = jArr7[i36];
                            int iHashCode3 = Long.hashCode(j18) * i17;
                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                            int iC3 = c(i37 >>> 7);
                            jArr = jArr8;
                            long j19 = i37 & 127;
                            int i38 = iC3 >> 3;
                            int i39 = (iC3 & 7) << 3;
                            long j20 = (jArr[i38] & (~(255 << i39))) | (j19 << i39);
                            jArr[i38] = j20;
                            jArr[(((iC3 - 7) & i35) + (i35 & 7)) >> 3] = j20;
                            jArr9[iC3] = j18;
                            objArr4[iC3] = objArr3[i36];
                        } else {
                            jArr = jArr8;
                        }
                        i36++;
                        jArr6 = jArr6;
                        jArr8 = jArr;
                    }
                    iC = c(i6);
                }
                iNumberOfTrailingZeros = iC;
                this.f2121e++;
                int i40 = this.f2122f;
                long[] jArr10 = this.f2118a;
                int i41 = iNumberOfTrailingZeros >> 3;
                long j21 = jArr10[i41];
                int i42 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j21 >> i42) & j3) != j5) {
                    i3 = i2;
                }
                this.f2122f = i40 - i3;
                int i43 = this.f2120d;
                long j22 = (j21 & (~(j3 << i42))) | (j4 << i42);
                jArr10[i41] = j22;
                jArr10[(((iNumberOfTrailingZeros - 7) & i43) + (i43 & 7)) >> 3] = j22;
                break;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            i4 = i17;
        }
        this.b[iNumberOfTrailingZeros] = j2;
        this.f2119c[iNumberOfTrailingZeros] = obj;
    }

    public final int hashCode() {
        long[] jArr = this.b;
        Object[] objArr = this.f2119c;
        long[] jArr2 = this.f2118a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        int iHashCode = 0;
        while (true) {
            long j2 = jArr2[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        long j3 = jArr[i5];
                        Object obj = objArr[i5];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j3);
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

    public final String toString() {
        int i2;
        int i3;
        if (this.f2121e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.b;
        Object[] objArr = this.f2119c;
        long[] jArr2 = this.f2118a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j2 = jArr2[i4];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j2) < 128) {
                            int i8 = (i4 << 3) + i7;
                            i3 = i4;
                            long j3 = jArr[i8];
                            Object obj = objArr[i8];
                            sb.append(j3);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i5++;
                            if (i5 < this.f2121e) {
                                sb.append(", ");
                            }
                        } else {
                            i3 = i4;
                        }
                        j2 >>= 8;
                        i7++;
                        i4 = i3;
                    }
                    int i9 = i4;
                    if (i6 != 8) {
                        break;
                    }
                    i2 = i9;
                } else {
                    i2 = i4;
                }
                if (i2 == length) {
                    break;
                }
                i4 = i2 + 1;
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
