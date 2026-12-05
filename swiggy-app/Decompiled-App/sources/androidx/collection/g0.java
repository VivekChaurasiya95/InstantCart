package androidx.collection;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2133a = w0.f2204a;
    public Object[] b = androidx.collection.internal.a.f2152c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f2134c = k.f2156a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2137f;

    public g0(int i2) {
        if (i2 >= 0) {
            d(w0.d(i2));
        } else {
            com.google.gson.internal.c.t("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i2) {
        int i3 = this.f2135d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f2133a;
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

    public final int b(Object obj) {
        int i2 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.f2135d;
        int i6 = i3 >>> 7;
        while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.f2133a;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j2 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j3 = (((long) i4) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i7) & i5;
                if (Intrinsics.e(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
    }

    public final float c(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            return this.f2134c[iB];
        }
        com.google.gson.internal.c.u(androidx.camera.camera2.internal.l.m(obj, "There is no key ", " in the map"));
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void d(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, w0.c(i2)) : 0;
        this.f2135d = iMax;
        if (iMax == 0) {
            jArr = w0.f2204a;
        } else {
            int i3 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i3];
            Arrays.fill(jArr2, 0, i3, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f2133a = jArr;
        int i4 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j2)) | j2;
        this.f2137f = w0.a(this.f2135d) - this.f2136e;
        this.b = new Object[iMax];
        this.f2134c = new float[iMax];
    }

    public final void e(androidx.navigation3.ui.a aVar, float f2) {
        long j2;
        long j3;
        int i2;
        int i3;
        long j4;
        int iNumberOfTrailingZeros;
        long[] jArr;
        Object[] objArr;
        float[] fArr;
        androidx.navigation3.ui.a aVar2 = aVar;
        int i4 = -862048943;
        int iHashCode = aVar2.hashCode() * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f2135d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f2133a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            int i14 = i10;
            int i15 = 0;
            long j5 = (((-i12) >> 63) & (jArr2[i11 + 1] << (64 - i12))) | (jArr2[i11] >>> i12);
            long j6 = i7;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i9) & i8;
                int i16 = i4;
                if (Intrinsics.e(this.b[iNumberOfTrailingZeros], aVar2)) {
                    break loop0;
                }
                j8 &= j8 - 1;
                i4 = i16;
            }
            int i17 = i4;
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int iA = a(i6);
                long j9 = 255;
                if (this.f2137f != 0 || ((this.f2133a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j2 = j6;
                    j3 = 255;
                    i2 = 1;
                    i3 = 0;
                    j4 = 128;
                } else {
                    int i18 = this.f2135d;
                    if (i18 > 8) {
                        j4 = 128;
                        long j10 = this.f2136e;
                        kotlin.u uVar = kotlin.v.b;
                        if (Long.compare((j10 * 32) ^ Long.MIN_VALUE, (((long) i18) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.f2133a;
                            int i19 = this.f2135d;
                            Object[] objArr2 = this.b;
                            float[] fArr2 = this.f2134c;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                long j11 = jArr3[i21] & (-9187201950435737472L);
                                jArr3[i21] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
                                i21++;
                                j9 = j9;
                                j6 = j6;
                            }
                            j2 = j6;
                            j3 = j9;
                            char c2 = 7;
                            int iA2 = kotlin.collections.x.A(jArr3);
                            int i22 = iA2 - 1;
                            jArr3[i22] = (jArr3[i22] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iA2] = jArr3[0];
                            int i23 = 0;
                            while (i23 != i19) {
                                int i24 = i23 >> 3;
                                int i25 = (i23 & 7) << 3;
                                long j12 = (jArr3[i24] >> i25) & j3;
                                if (j12 != 128 && j12 == 254) {
                                    Object obj = objArr2[i23];
                                    int iHashCode2 = (obj != null ? obj.hashCode() : i15) * i17;
                                    int i26 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i27 = i26 >>> 7;
                                    int iA3 = a(i27);
                                    int i28 = i27 & i19;
                                    char c3 = c2;
                                    if (((iA3 - i28) & i19) / 8 == ((i23 - i28) & i19) / 8) {
                                        int i29 = i15;
                                        jArr3[i24] = (((long) (i26 & 127)) << i25) | (jArr3[i24] & (~(j3 << i25)));
                                        jArr3[jArr3.length - 1] = (jArr3[i29] & 72057594037927935L) | Long.MIN_VALUE;
                                        i23++;
                                        i13 = i13;
                                        c2 = c3;
                                        i15 = i29;
                                    } else {
                                        int i30 = i13;
                                        int i31 = i15;
                                        int i32 = iA3 >> 3;
                                        long j13 = jArr3[i32];
                                        int i33 = (iA3 & 7) << 3;
                                        if (((j13 >> i33) & j3) == 128) {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i32] = ((~(j3 << i33)) & j13) | (((long) (i26 & 127)) << i33);
                                            jArr3[i24] = (jArr3[i24] & (~(j3 << i25))) | (128 << i25);
                                            objArr[iA3] = objArr[i23];
                                            objArr[i23] = null;
                                            fArr[iA3] = fArr[i23];
                                            fArr[i23] = 0.0f;
                                        } else {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i32] = (((long) (i26 & 127)) << i33) | ((~(j3 << i33)) & j13);
                                            Object obj2 = objArr[iA3];
                                            objArr[iA3] = objArr[i23];
                                            objArr[i23] = obj2;
                                            float f3 = fArr[iA3];
                                            fArr[iA3] = fArr[i23];
                                            fArr[i23] = f3;
                                            i23--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i31] & 72057594037927935L) | Long.MIN_VALUE;
                                        i23++;
                                        i13 = i30;
                                        c2 = c3;
                                        i15 = i31;
                                        objArr2 = objArr;
                                        fArr2 = fArr;
                                    }
                                } else {
                                    i23++;
                                }
                            }
                            i2 = i13;
                            i3 = i15;
                            this.f2137f = w0.a(this.f2135d) - this.f2136e;
                        }
                        iA = a(i6);
                    } else {
                        j4 = 128;
                    }
                    j2 = j6;
                    j3 = 255;
                    i2 = 1;
                    i3 = 0;
                    int iB = w0.b(this.f2135d);
                    long[] jArr4 = this.f2133a;
                    Object[] objArr3 = this.b;
                    float[] fArr3 = this.f2134c;
                    int i34 = this.f2135d;
                    d(iB);
                    long[] jArr5 = this.f2133a;
                    Object[] objArr4 = this.b;
                    float[] fArr4 = this.f2134c;
                    int i35 = this.f2135d;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr4[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j4) {
                            Object obj3 = objArr3[i36];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i17;
                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA4 = a(i37 >>> 7);
                            jArr = jArr5;
                            long j14 = i37 & 127;
                            int i38 = iA4 >> 3;
                            int i39 = (iA4 & 7) << 3;
                            long j15 = (jArr[i38] & (~(255 << i39))) | (j14 << i39);
                            jArr[i38] = j15;
                            jArr[(((iA4 - 7) & i35) + (i35 & 7)) >> 3] = j15;
                            objArr4[iA4] = obj3;
                            fArr4[iA4] = fArr3[i36];
                        } else {
                            jArr = jArr5;
                        }
                        i36++;
                        jArr5 = jArr;
                    }
                    iA = a(i6);
                }
                this.f2136e++;
                int i40 = this.f2137f;
                long[] jArr6 = this.f2133a;
                int i41 = iA >> 3;
                long j16 = jArr6[i41];
                int i42 = (iA & 7) << 3;
                if (((j16 >> i42) & j3) == j4) {
                    i3 = i2;
                }
                this.f2137f = i40 - i3;
                int i43 = this.f2135d;
                long j17 = (j16 & (~(j3 << i42))) | (j2 << i42);
                jArr6[i41] = j17;
                jArr6[(((iA - 7) & i43) + (i43 & 7)) >> 3] = j17;
                iNumberOfTrailingZeros = ~iA;
                break;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            aVar2 = aVar;
            i4 = i17;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.b[iNumberOfTrailingZeros] = aVar;
        this.f2134c[iNumberOfTrailingZeros] = f2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[LOOP:0: B:14:0x0023->B:29:0x0067, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (g0Var.f2136e != this.f2136e) {
            return false;
        }
        Object[] objArr = this.b;
        float[] fArr = this.f2134c;
        long[] jArr = this.f2133a;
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
                            Object obj2 = objArr[i5];
                            float f2 = fArr[i5];
                            int iB = g0Var.b(obj2);
                            if (iB < 0 || f2 != g0Var.f2134c[iB]) {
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

    public final int hashCode() {
        Object[] objArr = this.b;
        float[] fArr = this.f2134c;
        long[] jArr = this.f2133a;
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
                        Object obj = objArr[i5];
                        iHashCode += Float.hashCode(fArr[i5]) ^ (obj != null ? obj.hashCode() : 0);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f2136e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.b;
        float[] fArr = this.f2134c;
        long[] jArr = this.f2133a;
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
                            Object obj = objArr[i6];
                            float f2 = fArr[i6];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(f2);
                            i3++;
                            if (i3 < this.f2136e) {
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
}
