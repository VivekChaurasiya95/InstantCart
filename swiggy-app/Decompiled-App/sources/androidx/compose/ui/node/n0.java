package androidx.compose.ui.node;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 extends androidx.compose.ui.layout.t1 implements z0, androidx.compose.ui.layout.b1 {
    public static final Function1 o = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0 f7845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function1 f7846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s1 f7847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.ui.layout.u0 f7851l = new androidx.compose.ui.layout.u0(this, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w1 f7852m;
    public androidx.collection.p0 n;

    public static void T0(g1 g1Var) {
        g0 g0Var;
        g1 g1Var2 = g1Var.s;
        f0 f0Var = g1Var.p;
        if (!Intrinsics.e(g1Var2 != null ? g1Var2.p : null, f0Var)) {
            f0Var.H.p.y.g();
            return;
        }
        b bVarE = f0Var.H.p.e();
        if (bVarE == null || (g0Var = ((v0) bVarE).y) == null) {
            return;
        }
        g0Var.g();
    }

    @Override // androidx.compose.ui.layout.b1
    public final androidx.compose.ui.layout.a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        if ((i2 & (-16777216)) != 0 || ((-16777216) & i3) != 0) {
            androidx.compose.ui.internal.a.c("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new m0(i2, i3, map, function1, function2, this);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(f0 f0Var, androidx.compose.ui.layout.t tVar) {
        char c2;
        long j2;
        long j3;
        long j4;
        long[] jArr;
        long[] jArr2;
        long j5;
        int i2;
        char c3;
        long j6;
        long j7;
        int i3;
        int i4;
        int i5;
        androidx.collection.p0 p0Var = this.n;
        char c4 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (p0Var != null) {
            Object[] objArr = p0Var.f2183c;
            long[] jArr3 = p0Var.f2182a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i7 = 0;
                long j9 = 128;
                while (true) {
                    long j10 = jArr3[i7];
                    j3 = 255;
                    if ((((~j10) << c4) & j10 & j8) != j8) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j10 & 255) < j9) {
                                c3 = c4;
                                androidx.collection.q0 q0Var = (androidx.collection.q0) objArr[(i7 << 3) + i9];
                                j6 = j8;
                                Object[] objArr2 = q0Var.b;
                                long[] jArr4 = q0Var.f2188a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j7 = j9;
                                    int i10 = 0;
                                    int i11 = i6;
                                    while (true) {
                                        int i12 = length2;
                                        long j11 = jArr4[i10];
                                        jArr2 = jArr3;
                                        j5 = j10;
                                        if ((((~j11) << c3) & j11 & j6) != j6) {
                                            int i13 = 8 - ((~(i10 - i12)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j11 & 255) < j7) {
                                                    int i15 = (i10 << 3) + i14;
                                                    f0 f0Var2 = (f0) ((e2) objArr2[i15]).get();
                                                    i4 = i14;
                                                    if (f0Var2 != null) {
                                                        boolean zH = f0Var2.H();
                                                        i5 = i9;
                                                        if (zH) {
                                                        }
                                                    } else {
                                                        i5 = i9;
                                                    }
                                                    q0Var.m(i15);
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j11 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        length2 = i12;
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        jArr3 = jArr2;
                                        j10 = j5;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j5 = j10;
                                    i2 = i9;
                                    j7 = j9;
                                }
                                i3 = 8;
                            } else {
                                jArr2 = jArr3;
                                j5 = j10;
                                i2 = i9;
                                c3 = c4;
                                j6 = j8;
                                j7 = j9;
                                i3 = i6;
                            }
                            i6 = i3;
                            j10 = j5 >> i3;
                            c4 = c3;
                            j8 = j6;
                            j9 = j7;
                            i9 = i2 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c2 = c4;
                        j2 = j8;
                        j4 = j9;
                        if (i8 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c2 = c4;
                        j2 = j8;
                        j4 = j9;
                    }
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    c4 = c2;
                    j8 = j2;
                    j9 = j4;
                    jArr3 = jArr;
                    i6 = 8;
                }
            } else {
                c2 = 7;
                j2 = -9187201950435737472L;
                j3 = 255;
                j4 = 128;
            }
        } else {
            c2 = 7;
            j2 = -9187201950435737472L;
            j3 = 255;
            j4 = 128;
        }
        androidx.collection.p0 p0Var2 = this.n;
        if (p0Var2 != null) {
            long[] jArr5 = p0Var2.f2182a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i16 = 0;
                while (true) {
                    long j12 = jArr5[i16];
                    if ((((~j12) << c2) & j12 & j2) != j2) {
                        int i17 = 8 - ((~(i16 - length3)) >>> 31);
                        for (int i18 = 0; i18 < i17; i18++) {
                            if ((j12 & j3) < j4) {
                                int i19 = (i16 << 3) + i18;
                                if (((androidx.collection.q0) p0Var2.f2183c[i19]).g()) {
                                    p0Var2.l(i19);
                                }
                            }
                            j12 >>= 8;
                        }
                        if (i17 != 8) {
                            break;
                        }
                    }
                    if (i16 == length3) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        androidx.collection.p0 p0Var3 = this.n;
        if (p0Var3 == null) {
            p0Var3 = new androidx.collection.p0();
            this.n = p0Var3;
        }
        Object objG = p0Var3.g(tVar);
        if (objG == null) {
            objG = new androidx.collection.q0();
            p0Var3.m(tVar, objG);
        }
        ((androidx.collection.q0) objG).k(new e2(f0Var));
    }

    public abstract int I0(androidx.compose.ui.layout.a aVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void J0(final s1 s1Var, final long j2, final long j3) {
        boolean z;
        char c2;
        long j4;
        long j5;
        long j6;
        f0 f0Var;
        boolean z2;
        int i2;
        char c3;
        long j7;
        q1 snapshotObserver;
        androidx.collection.p0 p0Var = this.n;
        w1 w1Var = this.f7852m;
        if (w1Var == null) {
            w1Var = new w1();
            this.f7852m = w1Var;
        }
        w1 w1Var2 = w1Var;
        o1 o1Var = O0().o;
        if (o1Var != null && (snapshotObserver = o1Var.getSnapshotObserver()) != null) {
            snapshotObserver.f7864a.d(new Function0<Unit>() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$captureRulers$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    n0 n0Var = this.b;
                    n0Var.S0().f7834a = false;
                    n0Var.S0().b = j2;
                    n0Var.S0().f7835c = j3;
                    Function1 function1C = s1Var.f7876a.c();
                    if (function1C != null) {
                        function1C.invoke(n0Var.S0());
                    }
                    return Unit.f87273a;
                }
            }, s1Var, LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1.b);
        }
        boolean zM = M();
        androidx.collection.q0 q0Var = (androidx.collection.q0) w1Var2.f7907f;
        androidx.collection.q0 q0Var2 = (androidx.collection.q0) w1Var2.f7908g;
        int i3 = w1Var2.b;
        for (int i4 = 0; i4 < i3; i4++) {
            byte b = ((byte[]) w1Var2.f7906e)[i4];
            if (b == 3) {
                androidx.compose.ui.layout.t tVar = ((androidx.compose.ui.layout.t[]) w1Var2.f7904c)[i4];
                tVar.getClass();
                q0Var2.k(tVar);
            } else if (b != 0 && p0Var != null) {
                androidx.compose.ui.layout.t tVar2 = ((androidx.compose.ui.layout.t[]) w1Var2.f7904c)[i4];
                tVar2.getClass();
                androidx.collection.q0 q0Var3 = (androidx.collection.q0) p0Var.k(tVar2);
                if (q0Var3 != null) {
                    q0Var.j(q0Var3);
                }
            }
        }
        int i5 = w1Var2.b;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            byte[] bArr = (byte[]) w1Var2.f7906e;
            if (bArr[i7] == 2) {
                i6++;
            } else if (i6 > 0) {
                androidx.compose.ui.layout.t[] tVarArr = (androidx.compose.ui.layout.t[]) w1Var2.f7904c;
                tVarArr[i7 - i6] = tVarArr[i7];
            }
            bArr[i7] = 2;
        }
        int i8 = w1Var2.b;
        for (int i9 = i8 - i6; i9 < i8; i9++) {
            ((androidx.compose.ui.layout.t[]) w1Var2.f7904c)[i9] = null;
        }
        w1Var2.b -= i6;
        n0 n0VarQ0 = Q0();
        Object[] objArr = q0Var2.b;
        long[] jArr = q0Var2.f2188a;
        int length = jArr.length - 2;
        char c4 = 7;
        long j8 = -9187201950435737472L;
        int i10 = 8;
        if (length >= 0) {
            j5 = 128;
            int i11 = 0;
            while (true) {
                long j9 = jArr[i11];
                j6 = 255;
                if ((((~j9) << c4) & j9 & j8) != j8) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j9 & 255) < 128) {
                            c3 = c4;
                            androidx.compose.ui.layout.t tVar3 = (androidx.compose.ui.layout.t) objArr[(i11 << 3) + i13];
                            j7 = j8;
                            n0 n0Var = n0VarQ0 == null ? this : n0VarQ0;
                            i2 = i10;
                            n0 n0Var2 = n0Var;
                            while (true) {
                                w1 w1Var3 = n0Var2.f7852m;
                                if (w1Var3 != null) {
                                    z2 = zM;
                                    if (kotlin.collections.x.u((androidx.compose.ui.layout.t[]) w1Var3.f7904c, tVar3)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z2 = zM;
                                n0 n0VarQ1 = n0Var2.Q0();
                                if (n0VarQ1 == null) {
                                    break;
                                }
                                n0Var2 = n0VarQ1;
                                zM = z2;
                            }
                            androidx.collection.p0 p0Var2 = n0Var2.n;
                            androidx.collection.q0 q0Var4 = p0Var2 != null ? (androidx.collection.q0) p0Var2.k(tVar3) : null;
                            if (q0Var4 != null) {
                                n0Var.U0(q0Var4);
                            }
                        } else {
                            z2 = zM;
                            i2 = i10;
                            c3 = c4;
                            j7 = j8;
                        }
                        j9 >>= i2;
                        i13++;
                        c4 = c3;
                        j8 = j7;
                        i10 = i2;
                        zM = z2;
                    }
                    z = zM;
                    c2 = c4;
                    j4 = j8;
                    if (i12 != i10) {
                        break;
                    }
                } else {
                    z = zM;
                    c2 = c4;
                    j4 = j8;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                c4 = c2;
                j8 = j4;
                zM = z;
                i10 = 8;
            }
        } else {
            z = zM;
            c2 = 7;
            j4 = -9187201950435737472L;
            j5 = 128;
            j6 = 255;
        }
        q0Var2.b();
        Object[] objArr2 = q0Var.b;
        long[] jArr2 = q0Var.f2188a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j10 = jArr2[i14];
                if ((((~j10) << c2) & j10 & j4) != j4) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j10 & j6) < j5 && (f0Var = (f0) ((e2) objArr2[(i14 << 3) + i16]).get()) != null) {
                            if (z) {
                                f0Var.T(false);
                            } else {
                                f0Var.V(false);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i15 != 8) {
                        break;
                    }
                }
                if (i14 == length2) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        q0Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[LOOP:0: B:11:0x001b->B:21:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EDGE_INSN: B:48:0x0055->B:22:0x0055 BREAK  A[LOOP:0: B:11:0x001b->B:21:0x0052], SYNTHETIC] */
    public final void K0(androidx.compose.ui.layout.a1 a1Var) {
        long j2;
        long j3;
        androidx.collection.p0 p0Var = this.n;
        if (this.f7850k) {
            return;
        }
        Function1 function1C = a1Var.c();
        if (function1C != null) {
            boolean z = this.f7846g != function1C;
            if (z || !S0().f7834a) {
                j2 = 0;
                j3 = 9223372034707292159L;
            } else {
                androidx.compose.ui.layout.c0 c0VarM0 = M0();
                long jT = com.facebook.appevents.c.T(c0VarM0.Q(0L));
                long jG = c0VarM0.g();
                j3 = jT;
                j2 = jG;
                z = (androidx.compose.ui.unit.k.b(jT, S0().b) && androidx.compose.ui.unit.m.b(jG, S0().f7835c)) ? false : true;
            }
            if (z) {
                s1 s1Var = this.f7847h;
                if (s1Var != null) {
                    s1Var.f7876a = a1Var;
                } else {
                    s1Var = new s1(a1Var, this);
                    this.f7847h = s1Var;
                }
                J0(s1Var, j3, j2);
                this.f7846g = a1Var.c();
                return;
            }
            return;
        }
        if (p0Var != null) {
            Object[] objArr = p0Var.f2183c;
            long[] jArr = p0Var.f2182a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j4 = jArr[i2];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j4) < 128) {
                                U0((androidx.collection.q0) objArr[(i2 << 3) + i4]);
                            }
                            j4 >>= 8;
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

    public abstract n0 L0();

    @Override // androidx.compose.ui.layout.w
    public boolean M() {
        return false;
    }

    public abstract androidx.compose.ui.layout.c0 M0();

    public abstract boolean N0();

    public abstract f0 O0();

    public abstract androidx.compose.ui.layout.a1 P0();

    public abstract n0 Q0();

    public abstract long R0();

    public final l0 S0() {
        l0 l0Var = this.f7845f;
        if (l0Var != null) {
            return l0Var;
        }
        l0 l0Var2 = new l0(this);
        this.f7845f = l0Var2;
        return l0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(androidx.collection.q0 q0Var) {
        f0 f0Var;
        Object[] objArr = q0Var.b;
        long[] jArr = q0Var.f2188a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128 && (f0Var = (f0) ((e2) objArr[(i2 << 3) + i4]).get()) != null) {
                        if (M()) {
                            f0Var.T(false);
                        } else {
                            f0Var.V(false);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public abstract void V0();

    @Override // androidx.compose.ui.layout.t1
    public final int g0(androidx.compose.ui.layout.a aVar) {
        int iI0;
        if (!N0() || (iI0 = I0(aVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = aVar instanceof androidx.compose.ui.layout.e2;
        long j2 = this.f7714e;
        return iI0 + ((int) (z ? j2 >> 32 : 4294967295L & j2));
    }

    @Override // androidx.compose.ui.node.z0
    public final void o(boolean z) {
        n0 n0VarQ0 = Q0();
        f0 f0VarO0 = n0VarQ0 != null ? n0VarQ0.O0() : null;
        if (Intrinsics.e(f0VarO0, O0())) {
            this.f7848i = z;
            return;
        }
        if ((f0VarO0 != null ? f0VarO0.H.f7821d : null) != LayoutNode$LayoutState.LayingOut) {
            if ((f0VarO0 != null ? f0VarO0.H.f7821d : null) != LayoutNode$LayoutState.LookaheadLayingOut) {
                return;
            }
        }
        this.f7848i = z;
    }
}
