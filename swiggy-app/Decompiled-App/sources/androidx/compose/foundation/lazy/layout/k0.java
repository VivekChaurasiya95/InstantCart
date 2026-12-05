package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.w2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.p0 f4011a;
    public o1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.q0 f4013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f4018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g0 f4019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.q f4020k;

    public k0() {
        long[] jArr = androidx.collection.w0.f2204a;
        this.f4011a = new androidx.collection.p0();
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        this.f4013d = new androidx.collection.q0();
        this.f4014e = new ArrayList();
        this.f4015f = new ArrayList();
        this.f4016g = new ArrayList();
        this.f4017h = new ArrayList();
        this.f4018i = new ArrayList();
        this.f4020k = new f0(this);
    }

    public static void c(u0 u0Var, int i2, i0 i0Var) {
        int i3 = 0;
        long jI = u0Var.i(0);
        long jA = u0Var.d() ? androidx.compose.ui.unit.k.a(0, i2, 1, jI) : androidx.compose.ui.unit.k.a(i2, 0, 2, jI);
        d0[] d0VarArr = i0Var.f4000a;
        int length = d0VarArr.length;
        int i4 = 0;
        while (i3 < length) {
            d0 d0Var = d0VarArr[i3];
            int i5 = i4 + 1;
            if (d0Var != null) {
                d0Var.f3965l = androidx.compose.ui.unit.k.d(jA, androidx.compose.ui.unit.k.c(u0Var.i(i4), jI));
            }
            i3++;
            i4 = i5;
        }
    }

    public static int h(int[] iArr, u0 u0Var) {
        int iJ = u0Var.j();
        int iB = u0Var.b() + iJ;
        int iMax = 0;
        while (iJ < iB) {
            int iF = u0Var.f() + iArr[iJ];
            iArr[iJ] = iF;
            iMax = Math.max(iMax, iF);
            iJ++;
        }
        return iMax;
    }

    public final d0 a(int i2, Object obj) {
        i0 i0Var = (i0) this.f4011a.g(obj);
        if (i0Var != null) {
            return i0Var.f4000a[i2];
        }
        return null;
    }

    public final long b() {
        ArrayList arrayList = this.f4018i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            d0 d0Var = (d0) arrayList.get(i2);
            androidx.compose.ui.graphics.layer.b bVar = d0Var.n;
            if (bVar != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (d0Var.f3965l >> 32)) + ((int) (bVar.u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (d0Var.f3965l & 4294967295L)) + ((int) (bVar.u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x00c9 A[EDGE_INSN: B:258:0x00c9->B:49:0x00c9 BREAK  A[LOOP:2: B:36:0x008d->B:48:0x00c4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4 A[LOOP:2: B:36:0x008d->B:48:0x00c4, LOOP_END] */
    /* JADX WARN: Type inference failed for: r9v31, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    public final void d(int i2, int i3, int i4, ArrayList arrayList, o1 o1Var, v0 v0Var, boolean z, boolean z2, int i5, boolean z3, int i6, int i7, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.graphics.g0 g0Var) {
        androidx.collection.p0 p0Var;
        Object obj;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        o1 o1Var2;
        int[] iArr;
        ArrayList arrayList5;
        ArrayList arrayList6;
        androidx.collection.p0 p0Var2;
        boolean z4;
        o1 o1Var3;
        int[] iArr2;
        androidx.collection.p0 p0Var3;
        int i8;
        ArrayList arrayList7;
        long[] jArr;
        int[] iArr3;
        int i9;
        long[] jArr2;
        long j2;
        androidx.collection.p0 p0Var4;
        boolean z5;
        ArrayList arrayList8;
        u0 u0Var;
        d0[] d0VarArr;
        int i10;
        int i11;
        int i12;
        o1 o1Var4;
        int i13;
        d0[] d0VarArr2;
        o1 o1Var5;
        int i14;
        int i15;
        o1 o1Var6 = this.b;
        this.b = o1Var;
        int size = arrayList.size();
        int i16 = 0;
        loop0: while (true) {
            p0Var = this.f4011a;
            if (i16 >= size) {
                obj = null;
                if (!p0Var.i()) {
                    break;
                }
                e();
                return;
            }
            u0 u0Var2 = (u0) arrayList.get(i16);
            int iA = u0Var2.a();
            for (int i17 = 0; i17 < iA; i17++) {
                obj = null;
                Object objG = u0Var2.g(i17);
                if ((objG instanceof o ? (o) objG : null) != null) {
                    break loop0;
                }
            }
            i16++;
        }
        int i18 = this.f4012c;
        u0 u0Var3 = (u0) CollectionsKt.firstOrNull(arrayList);
        this.f4012c = u0Var3 != null ? u0Var3.getIndex() : 0;
        long j3 = z ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        boolean z6 = z2 || !z3;
        Object[] objArr = p0Var.b;
        long[] jArr3 = p0Var.f2182a;
        int length = jArr3.length - 2;
        androidx.collection.q0 q0Var = this.f4013d;
        if (length >= 0) {
            int i19 = 0;
            while (true) {
                long j4 = jArr3[i19];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i19 != length) {
                        break;
                        break;
                    }
                    i19++;
                } else {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    for (int i21 = 0; i21 < i20; i21++) {
                        if ((j4 & 255) < 128) {
                            q0Var.a(objArr[(i19 << 3) + i21]);
                        }
                        j4 >>= 8;
                    }
                    if (i20 != 8) {
                        break;
                    } else if (i19 != length) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i22 = 0;
        while (true) {
            arrayList2 = this.f4018i;
            arrayList3 = this.f4015f;
            arrayList4 = this.f4014e;
            if (i22 >= size2) {
                break;
            }
            u0 u0Var4 = (u0) arrayList.get(i22);
            q0Var.l(u0Var4.getKey());
            int iA2 = u0Var4.a();
            int i23 = size2;
            int i24 = 0;
            while (true) {
                if (i24 >= iA2) {
                    i12 = i22;
                    o1Var4 = o1Var6;
                    i13 = i18;
                    f(u0Var4.getKey());
                    break;
                }
                i12 = i22;
                Object objG2 = u0Var4.g(i24);
                int i25 = i24;
                if ((objG2 instanceof o ? (o) objG2 : obj) != null) {
                    i0 i0Var = (i0) p0Var.g(u0Var4.getKey());
                    int iC = o1Var6 != null ? o1Var6.c(u0Var4.getKey()) : -1;
                    boolean z7 = iC == -1 && o1Var6 != null;
                    if (i0Var == null) {
                        i0 i0Var2 = new i0(this);
                        i0.b(i0Var2, u0Var4, d0Var, g0Var, i6, i7);
                        p0Var.m(u0Var4.getKey(), i0Var2);
                        if (u0Var4.getIndex() == iC || iC == -1) {
                            long jI = u0Var4.i(0);
                            c(u0Var4, (int) (u0Var4.d() ? jI & 4294967295L : jI >> 32), i0Var2);
                            if (z7) {
                                d0[] d0VarArr3 = i0Var2.f4000a;
                                for (d0 d0Var2 : d0VarArr3) {
                                    if (d0Var2 != null) {
                                        d0Var2.a();
                                    }
                                }
                            }
                        } else if (iC < i18) {
                            arrayList4.add(u0Var4);
                        } else {
                            arrayList3.add(u0Var4);
                        }
                    } else if (z6) {
                        i0.b(i0Var, u0Var4, d0Var, g0Var, i6, i7);
                        d0[] d0VarArr4 = i0Var.f4000a;
                        int length2 = d0VarArr4.length;
                        int i26 = 0;
                        while (i26 < length2) {
                            boolean z8 = z7;
                            d0 d0Var3 = d0VarArr4[i26];
                            if (d0Var3 != null) {
                                i14 = i18;
                                i15 = length2;
                                d0VarArr2 = d0VarArr4;
                                o1Var5 = o1Var6;
                                if (!androidx.compose.ui.unit.k.b(d0Var3.f3965l, 9223372034707292159L)) {
                                    d0Var3.f3965l = androidx.compose.ui.unit.k.d(d0Var3.f3965l, j3);
                                }
                            } else {
                                d0VarArr2 = d0VarArr4;
                                o1Var5 = o1Var6;
                                i14 = i18;
                                i15 = length2;
                            }
                            i26++;
                            z7 = z8;
                            length2 = i15;
                            i18 = i14;
                            o1Var6 = o1Var5;
                            d0VarArr4 = d0VarArr2;
                        }
                        o1Var4 = o1Var6;
                        i13 = i18;
                        if (z7) {
                            for (d0 d0Var4 : i0Var.f4000a) {
                                if (d0Var4 != null) {
                                    if (d0Var4.c()) {
                                        arrayList2.remove(d0Var4);
                                        g0 g0Var2 = this.f4019j;
                                        if (g0Var2 != null) {
                                            androidx.compose.ui.node.k.f(g0Var2);
                                        }
                                    }
                                    d0Var4.a();
                                }
                            }
                        }
                        g(u0Var4, false);
                        break;
                    }
                    o1Var4 = o1Var6;
                    i13 = i18;
                    break;
                }
                i24 = i25 + 1;
                i22 = i12;
            }
            i22 = i12 + 1;
            i18 = i13;
            o1Var6 = o1Var4;
            size2 = i23;
        }
        int i27 = i5;
        o1 o1Var7 = o1Var6;
        int[] iArr4 = new int[i27];
        if (!z6 || o1Var7 == null) {
            o1Var2 = o1Var7;
        } else {
            if (arrayList4.isEmpty()) {
                o1Var2 = o1Var7;
                i11 = 0;
            } else {
                if (arrayList4.size() > 1) {
                    o1Var2 = o1Var7;
                    kotlin.collections.e0.t(arrayList4, new j0(o1Var2, 2));
                } else {
                    o1Var2 = o1Var7;
                }
                int size3 = arrayList4.size();
                for (int i28 = 0; i28 < size3; i28++) {
                    u0 u0Var5 = (u0) arrayList4.get(i28);
                    int iH = i6 - h(iArr4, u0Var5);
                    Object objG3 = p0Var.g(u0Var5.getKey());
                    objG3.getClass();
                    c(u0Var5, iH, (i0) objG3);
                    g(u0Var5, false);
                }
                i11 = 0;
                kotlin.collections.u.m(0, 0, 6, iArr4);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    kotlin.collections.e0.t(arrayList3, new j0(o1Var2, i11));
                }
                int size4 = arrayList3.size();
                for (int i29 = 0; i29 < size4; i29++) {
                    u0 u0Var6 = (u0) arrayList3.get(i29);
                    int iH2 = (h(iArr4, u0Var6) + i7) - u0Var6.f();
                    Object objG4 = p0Var.g(u0Var6.getKey());
                    objG4.getClass();
                    c(u0Var6, iH2, (i0) objG4);
                    g(u0Var6, false);
                }
                kotlin.collections.u.m(0, 0, 6, iArr4);
            }
        }
        Object[] objArr2 = q0Var.b;
        long[] jArr4 = q0Var.f2188a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList9 = this.f4017h;
        ArrayList arrayList10 = this.f4016g;
        if (length3 >= 0) {
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            int i30 = 0;
            while (true) {
                long j5 = jArr4[i30];
                Object[] objArr3 = objArr2;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i31 = 8 - ((~(i30 - length3)) >>> 31);
                    int i32 = 0;
                    while (i32 < i31) {
                        if ((j5 & 255) < 128) {
                            i9 = i32;
                            Object obj2 = objArr3[(i30 << 3) + i32];
                            jArr2 = jArr4;
                            i0 i0Var3 = (i0) p0Var.g(obj2);
                            if (i0Var3 == null) {
                                iArr3 = iArr4;
                                j2 = j5;
                                p0Var4 = p0Var;
                                z5 = z6;
                            } else {
                                j2 = j5;
                                int iC2 = o1Var.c(obj2);
                                z5 = z6;
                                int iMin = Math.min(i27, i0Var3.f4003e);
                                i0Var3.f4003e = iMin;
                                i0Var3.f4002d = Math.min(i27 - iMin, i0Var3.f4002d);
                                if (iC2 == -1) {
                                    d0[] d0VarArr5 = i0Var3.f4000a;
                                    int length4 = d0VarArr5.length;
                                    int i33 = 0;
                                    boolean z9 = false;
                                    int i34 = 0;
                                    while (i33 < length4) {
                                        int i35 = i33;
                                        d0 d0Var5 = d0VarArr5[i35];
                                        int i36 = i34 + 1;
                                        if (d0Var5 != null) {
                                            if (d0Var5.c()) {
                                                iArr4 = iArr4;
                                                d0VarArr = d0VarArr5;
                                                p0Var = p0Var;
                                                i10 = length4;
                                            } else {
                                                d0VarArr = d0VarArr5;
                                                if (((Boolean) ((w2) d0Var5.f3964k).getValue()).booleanValue()) {
                                                    d0Var5.d();
                                                    i0Var3.f4000a[i34] = obj;
                                                    arrayList2.remove(d0Var5);
                                                    g0 g0Var3 = this.f4019j;
                                                    if (g0Var3 != null) {
                                                        androidx.compose.ui.node.k.f(g0Var3);
                                                    }
                                                } else {
                                                    androidx.compose.ui.graphics.layer.b bVar = d0Var5.n;
                                                    if (bVar != null) {
                                                        i10 = length4;
                                                        androidx.compose.animation.core.b0 b0Var = d0Var5.f3959f;
                                                        if (!d0Var5.c() && b0Var != null) {
                                                            d0Var5.f(true);
                                                            ?? r9 = obj;
                                                            kotlinx.coroutines.n.w(d0Var5.f3955a, r9, r9, new LazyLayoutItemAnimation$animateDisappearance$1(d0Var5, b0Var, bVar, r9), 3);
                                                        }
                                                    } else {
                                                        i10 = length4;
                                                    }
                                                    if (d0Var5.c()) {
                                                        arrayList2.add(d0Var5);
                                                        g0 g0Var4 = this.f4019j;
                                                        if (g0Var4 != null) {
                                                            androidx.compose.ui.node.k.f(g0Var4);
                                                        }
                                                        obj = null;
                                                    } else {
                                                        d0Var5.d();
                                                        obj = null;
                                                        i0Var3.f4000a[i34] = null;
                                                    }
                                                }
                                                i33 = i35 + 1;
                                                i34 = i36;
                                                d0VarArr5 = d0VarArr;
                                                length4 = i10;
                                                iArr4 = iArr4;
                                                p0Var = p0Var;
                                            }
                                            z9 = true;
                                            i33 = i35 + 1;
                                            i34 = i36;
                                            d0VarArr5 = d0VarArr;
                                            length4 = i10;
                                            iArr4 = iArr4;
                                            p0Var = p0Var;
                                        } else {
                                            d0VarArr = d0VarArr5;
                                        }
                                        p0Var = p0Var;
                                        i10 = length4;
                                        i33 = i35 + 1;
                                        i34 = i36;
                                        d0VarArr5 = d0VarArr;
                                        length4 = i10;
                                        iArr4 = iArr4;
                                        p0Var = p0Var;
                                    }
                                    iArr3 = iArr4;
                                    p0Var4 = p0Var;
                                    if (!z9) {
                                        f(obj2);
                                    }
                                } else {
                                    iArr3 = iArr4;
                                    p0Var4 = p0Var;
                                    androidx.compose.ui.unit.b bVar2 = i0Var3.b;
                                    bVar2.getClass();
                                    arrayList8 = arrayList2;
                                    u0 u0VarB = v0Var.B(iC2, i0Var3.f4002d, i0Var3.f4003e, bVar2.f8722a);
                                    u0VarB.h();
                                    d0[] d0VarArr6 = i0Var3.f4000a;
                                    int length5 = d0VarArr6.length;
                                    int i37 = 0;
                                    while (true) {
                                        if (i37 >= length5) {
                                            u0Var = u0VarB;
                                            if (o1Var2 != null && iC2 == o1Var2.c(obj2)) {
                                                f(obj2);
                                            }
                                        } else {
                                            d0 d0Var6 = d0VarArr6[i37];
                                            if (d0Var6 != null) {
                                                u0Var = u0VarB;
                                                if (((Boolean) ((w2) d0Var6.f3961h).getValue()).booleanValue()) {
                                                }
                                            } else {
                                                u0Var = u0VarB;
                                            }
                                            i37++;
                                            u0VarB = u0Var;
                                        }
                                        i0Var3.a(u0Var, d0Var, g0Var, i6, i7, i0Var3.f4001c);
                                        u0 u0Var7 = u0Var;
                                        if (iC2 < this.f4012c) {
                                            arrayList10.add(u0Var7);
                                        } else {
                                            arrayList9.add(u0Var7);
                                        }
                                    }
                                }
                                arrayList2 = arrayList8;
                                j5 = j2 >> 8;
                                i32 = i9 + 1;
                                z6 = z5;
                                jArr4 = jArr2;
                                iArr4 = iArr3;
                                p0Var = p0Var4;
                                i27 = i5;
                            }
                        } else {
                            iArr3 = iArr4;
                            i9 = i32;
                            jArr2 = jArr4;
                            j2 = j5;
                            p0Var4 = p0Var;
                            z5 = z6;
                        }
                        arrayList8 = arrayList2;
                        arrayList2 = arrayList8;
                        j5 = j2 >> 8;
                        i32 = i9 + 1;
                        z6 = z5;
                        jArr4 = jArr2;
                        iArr4 = iArr3;
                        p0Var = p0Var4;
                        i27 = i5;
                    }
                    iArr = iArr4;
                    arrayList7 = arrayList2;
                    jArr = jArr4;
                    p0Var2 = p0Var;
                    z4 = z6;
                    if (i31 != 8) {
                        break;
                    }
                } else {
                    iArr = iArr4;
                    arrayList7 = arrayList2;
                    jArr = jArr4;
                    p0Var2 = p0Var;
                    z4 = z6;
                }
                if (i30 == length3) {
                    break;
                }
                i30++;
                i27 = i5;
                arrayList2 = arrayList7;
                objArr2 = objArr3;
                z6 = z4;
                jArr4 = jArr;
                iArr4 = iArr;
                p0Var = p0Var2;
            }
        } else {
            iArr = iArr4;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            p0Var2 = p0Var;
            z4 = z6;
        }
        if (arrayList10.isEmpty()) {
            o1Var3 = o1Var;
            iArr2 = iArr;
            p0Var3 = p0Var2;
        } else {
            if (arrayList10.size() > 1) {
                o1Var3 = o1Var;
                kotlin.collections.e0.t(arrayList10, new j0(o1Var3, 3));
            } else {
                o1Var3 = o1Var;
            }
            int size5 = arrayList10.size();
            int i38 = 0;
            while (i38 < size5) {
                u0 u0Var8 = (u0) arrayList10.get(i38);
                androidx.collection.p0 p0Var5 = p0Var2;
                Object objG5 = p0Var5.g(u0Var8.getKey());
                objG5.getClass();
                i0 i0Var4 = (i0) objG5;
                int[] iArr5 = iArr;
                int iH3 = h(iArr5, u0Var8);
                if (z2) {
                    u0 u0Var9 = (u0) CollectionsKt.U(arrayList);
                    long jI2 = u0Var9.i(0);
                    i8 = (int) (u0Var9.d() ? jI2 & 4294967295L : jI2 >> 32);
                } else {
                    i8 = i0Var4.f4004f;
                }
                u0Var8.e(i8 - iH3, i0Var4.f4001c, i3, i4);
                if (z4) {
                    g(u0Var8, true);
                }
                i38++;
                p0Var2 = p0Var5;
                iArr = iArr5;
            }
            iArr2 = iArr;
            p0Var3 = p0Var2;
            kotlin.collections.u.m(0, 0, 6, iArr2);
        }
        if (!arrayList9.isEmpty()) {
            if (arrayList9.size() > 1) {
                kotlin.collections.e0.t(arrayList9, new j0(o1Var3, 1));
            }
            int size6 = arrayList9.size();
            for (int i39 = 0; i39 < size6; i39++) {
                u0 u0Var10 = (u0) arrayList9.get(i39);
                Object objG6 = p0Var3.g(u0Var10.getKey());
                objG6.getClass();
                i0 i0Var5 = (i0) objG6;
                u0Var10.e((i0Var5.f4005g - u0Var10.f()) + h(iArr2, u0Var10), i0Var5.f4001c, i3, i4);
                if (z4) {
                    g(u0Var10, true);
                }
            }
        }
        Collections.reverse(arrayList10);
        arrayList.addAll(0, arrayList10);
        arrayList.addAll(arrayList9);
        arrayList6.clear();
        arrayList5.clear();
        arrayList10.clear();
        arrayList9.clear();
        q0Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:7:0x0013->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:7:0x0013->B:22:0x0057], SYNTHETIC] */
    public final void e() {
        androidx.collection.p0 p0Var = this.f4011a;
        if (p0Var.j()) {
            Object[] objArr = p0Var.f2183c;
            long[] jArr = p0Var.f2182a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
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
                                for (d0 d0Var : ((i0) objArr[(i2 << 3) + i4]).f4000a) {
                                    if (d0Var != null) {
                                        d0Var.d();
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            p0Var.a();
        }
    }

    public final void f(Object obj) {
        i0 i0Var = (i0) this.f4011a.k(obj);
        if (i0Var != null) {
            for (d0 d0Var : i0Var.f4000a) {
                if (d0Var != null) {
                    d0Var.d();
                }
            }
        }
    }

    public final void g(u0 u0Var, boolean z) {
        Object objG = this.f4011a.g(u0Var.getKey());
        objG.getClass();
        d0[] d0VarArr = ((i0) objG).f4000a;
        int length = d0VarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            d0 d0Var = d0VarArr[i2];
            int i4 = i3 + 1;
            if (d0Var != null) {
                long jI = u0Var.i(i3);
                long j2 = d0Var.f3965l;
                if (!androidx.compose.ui.unit.k.b(j2, 9223372034707292159L) && !androidx.compose.ui.unit.k.b(j2, jI)) {
                    long jC = androidx.compose.ui.unit.k.c(jI, j2);
                    androidx.compose.animation.core.b0 b0Var = d0Var.f3958e;
                    if (b0Var != null) {
                        long jC2 = androidx.compose.ui.unit.k.c(((androidx.compose.ui.unit.k) ((w2) d0Var.q).getValue()).f8732a, jC);
                        d0Var.h(jC2);
                        d0Var.g(true);
                        d0Var.f3960g = z;
                        kotlinx.coroutines.n.w(d0Var.f3955a, null, null, new LazyLayoutItemAnimation$animatePlacementDelta$1(d0Var, b0Var, jC2, null), 3);
                    }
                }
                d0Var.f3965l = jI;
            }
            i2++;
            i3 = i4;
        }
    }
}
