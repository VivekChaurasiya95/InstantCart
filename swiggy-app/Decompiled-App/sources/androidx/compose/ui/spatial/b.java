package androidx.compose.ui.spatial;

import android.os.Trace;
import androidx.collection.b0;
import androidx.collection.l0;
import androidx.compose.runtime.snapshots.x;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.i0;
import androidx.compose.ui.node.n1;
import androidx.compose.ui.node.t;
import androidx.compose.ui.node.v0;
import androidx.compose.ui.platform.l;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.unit.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f8272a;
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f8273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0 f8274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f8278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f8280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.ui.geometry.a f8281k;

    public b(u uVar) {
        this.f8272a = uVar;
        x xVar = new x();
        xVar.b = new long[192];
        xVar.f6789c = new long[192];
        this.b = xVar;
        this.f8273c = new e();
        this.f8274d = new l0();
        this.f8279i = -1L;
        this.f8280j = new Function0<Unit>() { // from class: androidx.compose.ui.spatial.RectManager$dispatchLambda$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b bVar = this.b;
                bVar.f8278h = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    bVar.a();
                    return Unit.f87273a;
                } finally {
                    Trace.endSection();
                }
            }
        };
        this.f8281k = new androidx.compose.ui.geometry.a();
    }

    public static boolean c(g1 g1Var) {
        n1 n1Var = g1Var.O;
        return (n1Var == null || in.swiggy.android.feature.logout.a.K(((o1) n1Var).b())) ? false : true;
    }

    public static long e(f0 f0Var) {
        c1 c1Var = f0Var.G;
        g1 g1Var = (g1) c1Var.f7781e;
        long jD = 0;
        for (g1 g1Var2 = (t) c1Var.f7780d; g1Var2 != null && g1Var2 != g1Var; g1Var2 = g1Var2.t) {
            if (c(g1Var2)) {
                return 9223372034707292159L;
            }
            jD = k.d(jD, g1Var2.C);
        }
        return jD;
    }

    public static void h(f0 f0Var) {
        if (!f0Var.f7803c || c((g1) f0Var.G.f7781e)) {
            return;
        }
        f0Var.f7803c = false;
        if (f0Var.f7805e) {
            f0Var.f7804d = e(f0Var);
            f0Var.f7805e = false;
        }
        if (k.b(f0Var.f7804d, 9223372034707292159L)) {
            return;
        }
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            h((f0) objArr[i3]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0240  */
    /* JADX WARN: Code duplicated, block: B:103:0x0249 A[LOOP:11: B:102:0x0247->B:103:0x0249, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0254 A[LOOP:9: B:95:0x0223->B:107:0x0254, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x025b A[ADDED_TO_REGION, LOOP:12: B:110:0x025b->B:111:0x025d, LOOP_START, PHI: r1
  0x025b: PHI (r1v9 androidx.compose.ui.spatial.d) = (r1v8 androidx.compose.ui.spatial.d), (r1v10 androidx.compose.ui.spatial.d) binds: [B:109:0x0259, B:111:0x025d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x025d A[LOOP:12: B:110:0x025b->B:111:0x025d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x026a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0257 A[EDGE_INSN: B:136:0x0257->B:108:0x0257 BREAK  A[LOOP:9: B:95:0x0223->B:107:0x0254], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0257 A[EDGE_INSN: B:137:0x0257->B:108:0x0257 BREAK  A[LOOP:9: B:95:0x0223->B:107:0x0254], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189 A[ADDED_TO_REGION, LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_START, PHI: r3
  0x0189: PHI (r3v7 androidx.compose.ui.spatial.d) = (r3v6 androidx.compose.ui.spatial.d), (r3v8 androidx.compose.ui.spatial.d) binds: [B:72:0x0187, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x018b A[LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x0222  */
    /* JADX WARN: Code duplicated, block: B:97:0x022f  */
    /* JADX WARN: Code duplicated, block: B:99:0x023a  */
    public final void a() {
        boolean z;
        long j2;
        int i2;
        long j3;
        long j4;
        int i3;
        Object[] objArr;
        long[] jArr;
        int length;
        d dVar;
        int i4;
        long j5;
        int i5;
        long j6;
        int i6;
        d dVar2;
        long[] jArr2;
        long[] jArr3;
        int i7;
        int i8;
        int i9;
        long j7;
        long j8;
        float[] fArr;
        d dVar3;
        long[] jArr4;
        long j9;
        long j10;
        l lVar = this.f8278h;
        if (lVar != null) {
            this.f8272a.removeCallbacks(lVar);
            this.f8278h = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f8275e;
        boolean z3 = z2 || this.f8276f;
        x xVar = this.b;
        boolean z4 = true;
        e eVar = this.f8273c;
        if (z2) {
            this.f8275e = false;
            l0 l0Var = this.f8274d;
            Object[] objArr2 = l0Var.f2162a;
            int i10 = l0Var.b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((Function0) objArr2[i11]).invoke();
            }
            long[] jArr5 = (long[]) xVar.b;
            int i12 = xVar.f6788a;
            int i13 = 0;
            while (i13 < jArr5.length - 2 && i13 < i12) {
                long j11 = jArr5[i13 + 2];
                boolean z5 = z4;
                int i14 = i12;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i13];
                    long j13 = jArr5[i13 + 1];
                    d dVar4 = (d) eVar.f8295a.b(((int) j11) & 33554431);
                    while (dVar4 != null) {
                        d dVar5 = dVar4.f8290d;
                        boolean z6 = z3;
                        long j14 = dVar4.f8293g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        dVar4.f8291e = j12;
                        dVar4.f8292f = j13;
                        if (z7) {
                            dVar4.f8293g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            dVar4.a(j9, j10, eVar.f8297d, eVar.f8298e, eVar.f8300g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        dVar4 = dVar5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i13 += 3;
                z4 = z5;
                i12 = i14;
                z3 = z3;
            }
            z = z3;
            j2 = 0;
            long[] jArr6 = (long[]) xVar.b;
            int i15 = xVar.f6788a;
            for (int i16 = 0; i16 < jArr6.length - 2 && i16 < i15; i16 += 3) {
                int i17 = i16 + 2;
                jArr6[i17] = jArr6[i17] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j2 = 0;
        }
        if (this.f8276f) {
            this.f8276f = false;
            long j15 = eVar.f8297d;
            long j16 = eVar.f8298e;
            float[] fArr2 = eVar.f8300g;
            b0 b0Var = eVar.f8295a;
            j3 = 128;
            Object[] objArr3 = b0Var.f2179c;
            long[] jArr7 = b0Var.f2178a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i18 = 0;
                int i19 = 8;
                j4 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i18];
                    int i20 = i19;
                    xVar = xVar;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i21 = 8 - ((~(i18 - length2)) >>> 31);
                        long j19 = j18;
                        int i22 = 0;
                        while (i22 < i21) {
                            if ((j19 & 255) < 128) {
                                d dVar6 = (d) objArr3[(i18 << 3) + i22];
                                while (dVar6 != null) {
                                    eVar.a(dVar6, j17, j16, fArr2, jCurrentTimeMillis);
                                    dVar6 = dVar6.f8290d;
                                    i20 = i20;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i23 = i20;
                            j19 >>= i23;
                            i22++;
                            j17 = j17;
                            i20 = i23;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i2 = i20;
                        j15 = j17;
                        if (i21 != i2) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i2 = i20;
                        j15 = j17;
                    }
                    if (i18 == length2) {
                        break;
                    }
                    i18++;
                    i19 = i2;
                    xVar = xVar;
                    jArr7 = jArr4;
                }
            } else {
                i2 = 8;
            }
            if (z) {
                j7 = eVar.f8297d;
                j8 = eVar.f8298e;
                fArr = eVar.f8300g;
                dVar3 = eVar.b;
                if (dVar3 != null) {
                    while (dVar3 != null) {
                        f0 f0VarJ = androidx.compose.ui.node.k.j(dVar3.b);
                        long jB = i0.a(f0VarJ).getRectManager().b(f0VarJ);
                        dVar3.f8291e = jB;
                        v0 v0Var = f0VarJ.H.p;
                        dVar3.f8292f = (((long) (v0Var.f7711a + ((int) (jB >> 32)))) << 32) | (((long) (v0Var.b + ((int) (jB & 4294967295L)))) & 4294967295L);
                        eVar.a(dVar3, j7, j8, fArr, jCurrentTimeMillis);
                        dVar3 = dVar3.f8290d;
                    }
                }
            }
            if (this.f8277g) {
                i3 = 0;
                this.f8277g = false;
                x xVar2 = xVar;
                jArr2 = (long[]) xVar2.b;
                int i24 = xVar2.f6788a;
                jArr3 = (long[]) xVar2.f6789c;
                i8 = 0;
                for (i7 = 0; i7 < jArr2.length - 2 && i8 < jArr3.length - 2 && i7 < i24; i7 += 3) {
                    i9 = i7 + 2;
                    if (jArr2[i9] != a.f8271c) {
                        jArr3[i8] = jArr2[i7];
                        jArr3[i8 + 1] = jArr2[i7 + 1];
                        jArr3[i8 + 2] = jArr2[i9];
                        i8 += 3;
                    }
                }
                xVar2.f6788a = i8;
                xVar2.b = jArr3;
                xVar2.f6789c = jArr2;
            } else {
                i3 = 0;
            }
            if (eVar.f8296c <= jCurrentTimeMillis) {
                b0 b0Var2 = eVar.f8295a;
                objArr = b0Var2.f2179c;
                jArr = b0Var2.f2178a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i4 = i3;
                    while (true) {
                        j5 = jArr[i4];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            i5 = 8 - ((~(i4 - length)) >>> 31);
                            j6 = j5;
                            for (i6 = i3; i6 < i5; i6++) {
                                if ((j6 & j4) < j3) {
                                    for (dVar2 = (d) objArr[(i4 << 3) + i6]; dVar2 != null; dVar2 = dVar2.f8290d) {
                                    }
                                }
                                j6 >>= i2;
                            }
                            if (i5 == i2) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                dVar = eVar.b;
                if (dVar != null) {
                    while (dVar != null) {
                        dVar = dVar.f8290d;
                    }
                }
                eVar.f8296c = -1L;
            }
            if (eVar.f8296c > j2) {
                i();
            }
        }
        i2 = 8;
        j3 = 128;
        j4 = 255;
        if (z) {
            j7 = eVar.f8297d;
            j8 = eVar.f8298e;
            fArr = eVar.f8300g;
            dVar3 = eVar.b;
            if (dVar3 != null) {
                while (dVar3 != null) {
                    f0 f0VarJ2 = androidx.compose.ui.node.k.j(dVar3.b);
                    long jB2 = i0.a(f0VarJ2).getRectManager().b(f0VarJ2);
                    dVar3.f8291e = jB2;
                    v0 v0Var2 = f0VarJ2.H.p;
                    dVar3.f8292f = (((long) (v0Var2.f7711a + ((int) (jB2 >> 32)))) << 32) | (((long) (v0Var2.b + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    eVar.a(dVar3, j7, j8, fArr, jCurrentTimeMillis);
                    dVar3 = dVar3.f8290d;
                }
            }
        }
        if (this.f8277g) {
            i3 = 0;
            this.f8277g = false;
            x xVar3 = xVar;
            jArr2 = (long[]) xVar3.b;
            int i25 = xVar3.f6788a;
            jArr3 = (long[]) xVar3.f6789c;
            i8 = 0;
            while (i7 < jArr2.length - 2) {
                i9 = i7 + 2;
                if (jArr2[i9] != a.f8271c) {
                    jArr3[i8] = jArr2[i7];
                    jArr3[i8 + 1] = jArr2[i7 + 1];
                    jArr3[i8 + 2] = jArr2[i9];
                    i8 += 3;
                }
            }
            xVar3.f6788a = i8;
            xVar3.b = jArr3;
            xVar3.f6789c = jArr2;
        } else {
            i3 = 0;
        }
        if (eVar.f8296c <= jCurrentTimeMillis) {
            b0 b0Var3 = eVar.f8295a;
            objArr = b0Var3.f2179c;
            jArr = b0Var3.f2178a;
            length = jArr.length - 2;
            if (length >= 0) {
                i4 = i3;
                while (true) {
                    j5 = jArr[i4];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        i5 = 8 - ((~(i4 - length)) >>> 31);
                        j6 = j5;
                        while (i6 < i5) {
                            if ((j6 & j4) < j3) {
                                while (dVar2 != null) {
                                }
                            }
                            j6 >>= i2;
                        }
                        if (i5 == i2) {
                            break;
                            break;
                        } else {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        }
                    }
                }
            }
            dVar = eVar.b;
            if (dVar != null) {
                while (dVar != null) {
                    dVar = dVar.f8290d;
                }
            }
            eVar.f8296c = -1L;
        }
        if (eVar.f8296c > j2) {
            i();
        }
    }

    public final long b(f0 f0Var) {
        long j2;
        int i2 = f0Var.b & 33554431;
        x xVar = this.b;
        long[] jArr = (long[]) xVar.b;
        int i3 = xVar.f6788a;
        int i4 = 0;
        while (true) {
            if (i4 >= jArr.length - 2 || i4 >= i3) {
                j2 = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                j2 = jArr[i4];
                break;
            }
            i4 += 3;
        }
        if (j2 == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j2)) & 4294967295L) | (((long) ((int) (j2 >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    public final void d(f0 f0Var) {
        boolean z;
        f0 f0VarV;
        int i2;
        boolean z2 = true;
        f0Var.f7803c = true;
        c1 c1Var = f0Var.G;
        v0 v0Var = f0Var.H.p;
        int iM0 = v0Var.m0();
        float fK0 = v0Var.k0();
        androidx.compose.ui.geometry.a aVar = this.f8281k;
        aVar.f6988a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        aVar.f6989c = iM0;
        aVar.f6990d = fK0;
        for (g1 g1Var = (g1) c1Var.f7781e; g1Var != null; g1Var = g1Var.t) {
            f0 f0Var2 = g1Var.p;
            if (g1Var == ((g1) f0Var2.G.f7781e) && !f0Var2.f7803c) {
                long jB = b(f0Var2);
                if (!k.b(jB, 9223372034707292159L)) {
                    aVar.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            n1 n1Var = g1Var.O;
            if (n1Var != null) {
                float[] fArrB = ((o1) n1Var).b();
                if (!in.swiggy.android.feature.logout.a.K(fArrB)) {
                    n0.c(fArrB, aVar);
                }
            }
            long j2 = g1Var.C;
            aVar.c((4294967295L & ((long) Float.floatToRawIntBits((int) (j2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
        }
        int i3 = (int) aVar.f6988a;
        int i4 = (int) aVar.b;
        int i5 = (int) aVar.f6989c;
        int i6 = (int) aVar.f6990d;
        int i7 = f0Var.b;
        boolean z3 = f0Var.f7807g;
        f0Var.f7807g = true;
        x xVar = this.b;
        if (z3) {
            int i8 = i7 & 33554431;
            long[] jArr = (long[]) xVar.b;
            int i9 = xVar.f6788a;
            int i10 = 0;
            while (true) {
                if (i10 >= jArr.length - 2 || i10 >= i9) {
                    z = z2;
                    f0VarV = f0Var.v();
                    if (f0VarV != null) {
                        i2 = f0VarV.b;
                    } else {
                        i2 = -1;
                    }
                    xVar.b(i7, i3, i4, i5, i6, (512 & 32) != 0 ? -1 : i2, c1Var.X(1024), c1Var.X(16), this.f8273c.f8295a.a(i7), -1);
                } else {
                    int i11 = i10 + 2;
                    long j3 = jArr[i11];
                    z = z2;
                    if ((((int) j3) & 33554431) == i8) {
                        jArr[i10] = (((long) i3) << 32) | (((long) i4) & 4294967295L);
                        jArr[i10 + 1] = (((long) i5) << 32) | (((long) i6) & 4294967295L);
                        jArr[i11] = (((j3 >> 63) & 1) << 60) | j3;
                    } else {
                        i10 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            f0VarV = f0Var.v();
            if (f0VarV != null) {
                i2 = f0VarV.b;
            } else {
                i2 = -1;
            }
            xVar.b(i7, i3, i4, i5, i6, (512 & 32) != 0 ? -1 : i2, c1Var.X(1024), c1Var.X(16), this.f8273c.f8295a.a(i7), -1);
        }
        f0Var.f7806f = false;
        this.f8275e = z;
        androidx.compose.runtime.collection.c cVarZ = f0Var.z();
        Object[] objArr = cVarZ.f6310a;
        int i12 = cVarZ.f6311c;
        for (int i13 = 0; i13 < i12; i13++) {
            f0 f0Var3 = (f0) objArr[i13];
            if (f0Var3.I()) {
                d(f0Var3);
            }
        }
    }

    public final void f(f0 f0Var) {
        long j2;
        boolean zI = f0Var.I();
        c1 c1Var = f0Var.G;
        if (zI && f0Var.f7806f) {
            f0 f0VarV = f0Var.v();
            if (f0VarV == null || f0VarV.f7803c) {
                j2 = f0VarV == null ? 0L : 9223372034707292159L;
            } else {
                if (f0VarV.f7805e) {
                    f0VarV.f7805e = false;
                    f0VarV.f7804d = e(f0VarV);
                }
                j2 = f0VarV.f7804d;
            }
            g1 g1Var = (g1) c1Var.f7781e;
            if (k.b(j2, 9223372034707292159L) || c(g1Var)) {
                d(f0Var);
            } else if (f0Var.f7803c) {
                d(f0Var);
                h(f0Var);
            } else {
                long jD = k.d(j2, g1Var.C);
                v0 v0Var = f0Var.H.p;
                int iM0 = v0Var.m0();
                int iK0 = v0Var.k0();
                int i2 = f0Var.b;
                boolean z = f0Var.f7807g;
                x xVar = this.b;
                long j3 = 4294967295L;
                if (!z) {
                    f0Var.f7807g = true;
                    boolean zX = c1Var.X(1024);
                    boolean zX2 = c1Var.X(16);
                    boolean zA = this.f8273c.f8295a.a(i2);
                    if (f0VarV != null) {
                        int i3 = f0VarV.b;
                        int i4 = (int) (jD >> 32);
                        int i5 = (int) (jD & 4294967295L);
                        int i6 = i2 & 33554431;
                        long[] jArr = (long[]) xVar.b;
                        for (int i7 = xVar.f6788a - 3; i7 >= 0; i7 -= 3) {
                            if ((((int) jArr[i7 + 2]) & 33554431) == i3) {
                                long j4 = jArr[i7];
                                int i8 = ((int) (j4 >> 32)) + i4;
                                int i9 = ((int) j4) + i5;
                                xVar.b(i6, i8, i9, i8 + iM0, i9 + iK0, i3, zX, zX2, zA, i7);
                                break;
                            }
                        }
                    } else {
                        int i10 = (int) (jD >> 32);
                        int i11 = (int) (jD & 4294967295L);
                        xVar.b(i2, i10, i11, i10 + iM0, i11 + iK0, (512 & 32) != 0 ? -1 : 0, zX, zX2, zA, -1);
                    }
                } else if (f0VarV != null) {
                    int i12 = f0VarV.b;
                    int i13 = (int) (jD >> 32);
                    int i14 = (int) (jD & 4294967295L);
                    int i15 = i2 & 33554431;
                    long[] jArr2 = (long[]) xVar.b;
                    int i16 = xVar.f6788a;
                    int i17 = 0;
                    loop0: while (i17 < jArr2.length - 2 && i17 < i16) {
                        long j5 = j3;
                        if ((((int) jArr2[i17 + 2]) & 33554431) == i12) {
                            long j6 = jArr2[i17];
                            int i18 = ((int) (j6 >> 32)) + i13;
                            int i19 = ((int) j6) + i14;
                            int i20 = i18 + iM0;
                            int i21 = i19 + iK0;
                            i17 += 3;
                            while (i17 < jArr2.length - 2 && i17 < i16) {
                                int i22 = i17 + 2;
                                int i23 = i12;
                                int i24 = i13;
                                long j7 = jArr2[i22];
                                int i25 = i14;
                                if ((((int) j7) & 33554431) == i15) {
                                    long j8 = jArr2[i17];
                                    long[] jArr3 = jArr2;
                                    int i26 = i18 - ((int) (j8 >> 32));
                                    int i27 = i19 - ((int) j8);
                                    jArr3[i17] = (((long) i19) & j5) | (((long) i18) << 32);
                                    jArr3[i17 + 1] = (((long) i20) << 32) | (((long) i21) & j5);
                                    jArr3[i22] = j7 | (((j7 >> 63) & 1) << 60);
                                    if (i26 != 0 || i27 != 0) {
                                        xVar.j(i26, i27, (j7 & a.b) | (((long) ((i17 + 3) & 33554431)) << 25));
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i17 += 3;
                                i12 = i23;
                                i13 = i24;
                                i14 = i25;
                            }
                        }
                        i17 += 3;
                        jArr2 = jArr2;
                        j3 = j5;
                        i12 = i12;
                        i13 = i13;
                        i14 = i14;
                    }
                } else {
                    int i28 = (int) (jD >> 32);
                    int i29 = (int) (jD & 4294967295L);
                    int i30 = iM0 + i28;
                    int i31 = i29 + iK0;
                    int i32 = i2 & 33554431;
                    long[] jArr4 = (long[]) xVar.b;
                    int i33 = xVar.f6788a;
                    for (int i34 = 0; i34 < jArr4.length - 2 && i34 < i33; i34 += 3) {
                        int i35 = i34 + 2;
                        long j9 = jArr4[i35];
                        if ((((int) j9) & 33554431) == i32) {
                            long j10 = jArr4[i34];
                            int i36 = i34;
                            jArr4[i36] = (((long) i28) << 32) | (((long) i29) & 4294967295L);
                            jArr4[i36 + 1] = (((long) i30) << 32) | (((long) i31) & 4294967295L);
                            jArr4[i35] = (((j9 >> 63) & 1) << 60) | j9;
                            int i37 = i28 - ((int) (j10 >> 32));
                            int i38 = i29 - ((int) j10);
                            if (!(i37 != 0) && !(i38 != 0)) {
                                break;
                            }
                            xVar.j(i37, i38, (a.b & j9) | (((long) ((i36 + 3) & 33554431)) << 25));
                            break;
                        }
                    }
                }
            }
            f0Var.f7806f = false;
            this.f8275e = true;
            i();
        }
    }

    public final void g(f0 f0Var) {
        if (f0Var.f7807g) {
            int i2 = f0Var.b & 33554431;
            x xVar = this.b;
            long[] jArr = (long[]) xVar.b;
            int i3 = xVar.f6788a;
            for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
                int i5 = i4 + 2;
                if ((((int) jArr[i5]) & 33554431) == i2) {
                    jArr[i4] = -1;
                    jArr[i4 + 1] = -1;
                    jArr[i5] = a.f8271c;
                    break;
                }
            }
            f0Var.f7807g = false;
            f0Var.f7806f = true;
            this.f8275e = true;
            this.f8277g = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i() {
        l lVar = this.f8278h;
        int i2 = 0;
        boolean z = lVar != null;
        long j2 = this.f8273c.f8296c;
        if (j2 >= 0 || !z) {
            if (this.f8279i == j2 && z) {
                return;
            }
            u uVar = this.f8272a;
            if (lVar != null) {
                uVar.removeCallbacks(lVar);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j2, 16 + jCurrentTimeMillis);
            this.f8279i = jMax;
            l lVar2 = new l(i2, this.f8280j);
            uVar.postDelayed(lVar2, jMax - jCurrentTimeMillis);
            this.f8278h = lVar2;
        }
    }
}
