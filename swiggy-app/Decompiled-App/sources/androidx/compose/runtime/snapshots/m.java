package androidx.compose.runtime.snapshots;

import androidx.collection.q0;
import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.internal.AtomicInt;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f6748a = new v0(13);
    public static final androidx.work.impl.model.z b = new androidx.work.impl.model.z((byte) 0, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f6749c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static j f6750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f6751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f6752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f6753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static List f6754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static List f6755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f6756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicInt f6757k;

    static {
        j jVar = j.f6736e;
        f6750d = jVar;
        f6751e = 2L;
        i iVar = new i();
        iVar.b = new long[16];
        iVar.f6730c = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        iVar.f6731d = iArr;
        f6752f = iVar;
        x xVar = new x();
        xVar.b = new int[16];
        xVar.f6789c = new androidx.compose.runtime.internal.p[16];
        f6753g = xVar;
        EmptyList emptyList = EmptyList.f87280a;
        f6754h = emptyList;
        f6755i = emptyList;
        long j2 = f6751e;
        f6751e = 1 + j2;
        a aVar = new a(j2, jVar, null, new v0(12));
        f6750d = f6750d.f(aVar.b);
        f6756j = aVar;
        f6757k = new AtomicInt(0);
    }

    public static final void a() {
        e(f6748a);
    }

    public static final HashMap b(long j2, b bVar, j jVar) {
        long[] jArr;
        j jVar2;
        long[] jArr2;
        int i2;
        int i3;
        e0 e0VarS;
        q0 q0VarX = bVar.x();
        if (q0VarX != null) {
            long jG = bVar.g();
            j jVarD = bVar.d().f(jG).d(bVar.f6701j);
            Object[] objArr = q0VarX.b;
            long[] jArr3 = q0VarX.f2188a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                c0 c0Var = (c0) objArr[(i4 << 3) + i7];
                                e0 e0VarC = c0Var.c();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                e0 e0VarS2 = s(e0VarC, j2, jVar);
                                if (e0VarS2 != null && (e0VarS = s(e0VarC, jG, jVarD)) != null && !e0VarS2.equals(e0VarS)) {
                                    e0 e0VarS3 = s(e0VarC, jG, bVar.d());
                                    if (e0VarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    e0 e0VarF = c0Var.f(e0VarS, e0VarS2, e0VarS3);
                                    if (e0VarF == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(e0VarS2, e0VarF);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            jVarD = jVarD;
                        }
                        jArr = jArr3;
                        jVar2 = jVarD;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        jVar2 = jVarD;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    jVarD = jVar2;
                }
            }
        }
        return null;
    }

    public static final void c(f fVar) {
        long j2;
        if (f6750d.c(fVar.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(fVar.g());
        sb.append(", disposed=");
        sb.append(fVar.f6717c);
        sb.append(", applied=");
        b bVar = fVar instanceof b ? (b) fVar : null;
        sb.append(bVar != null ? Boolean.valueOf(bVar.f6704m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f6749c) {
            i iVar = f6752f;
            j2 = iVar.f6729a > 0 ? iVar.b[0] : -1L;
        }
        sb.append(j2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final j d(j jVar, long j2, long j3) {
        while (Intrinsics.g(j2, j3) < 0) {
            jVar = jVar.f(j2);
            j2++;
        }
        return jVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[LOOP:1: B:30:0x0059->B:43:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0096 A[EDGE_INSN: B:58:0x0096->B:44:0x0096 BREAK  A[LOOP:1: B:30:0x0059->B:43:0x0093], SYNTHETIC] */
    public static final Object e(Function1 function1) {
        q0 q0Var;
        Object objV;
        a aVar = f6756j;
        synchronized (f6749c) {
            try {
                q0Var = aVar.f6699h;
                if (q0Var != null) {
                    f6757k.addAndGet(1);
                }
                objV = v(aVar, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (q0Var != null) {
            try {
                List list = f6754h;
                androidx.compose.runtime.collection.e eVar = new androidx.compose.runtime.collection.e(q0Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Function2) list.get(i2)).invoke(eVar, aVar);
                }
                f6757k.addAndGet(-1);
            } catch (Throwable th2) {
                f6757k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f6749c) {
            f();
            if (q0Var != null) {
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((c0) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void f() {
        x xVar = f6753g;
        int i2 = xVar.f6788a;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            androidx.compose.runtime.internal.p pVar = ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i3];
            Object obj = pVar != null ? pVar.get() : null;
            if (obj != null && p((c0) obj)) {
                if (i4 != i3) {
                    ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i4] = pVar;
                    int[] iArr = (int[]) xVar.b;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i5] = null;
            ((int[]) xVar.b)[i5] = 0;
        }
        if (i4 != i2) {
            xVar.f6788a = i4;
        }
    }

    public static final f g(f fVar, Function1 function1, boolean z) {
        boolean z2 = fVar instanceof b;
        if (z2 || fVar == null) {
            return new j0(z2 ? (b) fVar : null, function1, null, false, z);
        }
        return new k0(fVar, function1, false, z);
    }

    public static final e0 h(e0 e0Var) {
        e0 e0VarS;
        f fVarJ = j();
        e0 e0VarS2 = s(e0Var, fVarJ.g(), fVarJ.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f6749c) {
            f fVarJ2 = j();
            e0VarS = s(e0Var, fVarJ2.g(), fVarJ2.d());
        }
        if (e0VarS != null) {
            return e0VarS;
        }
        r();
        throw null;
    }

    public static final e0 i(e0 e0Var, f fVar) {
        e0 e0VarS;
        e0 e0VarS2 = s(e0Var, fVar.g(), fVar.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f6749c) {
            e0VarS = s(e0Var, fVar.g(), fVar.d());
        }
        if (e0VarS != null) {
            return e0VarS;
        }
        r();
        throw null;
    }

    public static final f j() {
        f fVar = (f) b.j();
        return fVar == null ? f6756j : fVar;
    }

    public static final Function1 k(Function1 function1, Function1 function2, boolean z) {
        if (!z) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new k(function1, function2, 0);
    }

    public static final Function1 l(Function1 function1, Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new k(function1, function2, 1);
    }

    public static final e0 m(e0 e0Var, c0 c0Var) {
        long j2 = f6751e;
        i iVar = f6752f;
        if (iVar.f6729a > 0) {
            j2 = iVar.b[0];
        }
        long j3 = j2 - 1;
        e0 e0Var2 = null;
        e0 e0Var3 = null;
        for (e0 e0VarC = c0Var.c(); e0VarC != null; e0VarC = e0VarC.b) {
            long j4 = e0VarC.f6715a;
            if (j4 != 0) {
                if (j4 != 0 && Intrinsics.g(j4, j3) <= 0 && !j.f6736e.c(j4)) {
                    if (e0Var3 != null) {
                        if (Intrinsics.g(e0VarC.f6715a, e0Var3.f6715a) >= 0) {
                            e0Var2 = e0Var3;
                            break;
                        }
                        break;
                    }
                    e0Var3 = e0VarC;
                }
            }
            e0Var2 = e0VarC;
            break;
        }
        if (e0Var2 != null) {
            e0Var2.f6715a = Long.MAX_VALUE;
            return e0Var2;
        }
        e0 e0VarB = e0Var.b(Long.MAX_VALUE);
        e0VarB.b = c0Var.c();
        c0Var.b(e0VarB);
        return e0VarB;
    }

    public static final void n(f fVar, c0 c0Var) {
        fVar.t(fVar.h() + 1);
        Function1 function1I = fVar.i();
        if (function1I != null) {
            function1I.invoke(c0Var);
        }
    }

    public static final e0 o(e0 e0Var, d0 d0Var, f fVar, e0 e0Var2) {
        e0 e0VarM;
        if (fVar.f()) {
            fVar.n(d0Var);
        }
        long jG = fVar.g();
        if (e0Var2.f6715a == jG) {
            return e0Var2;
        }
        synchronized (f6749c) {
            e0VarM = m(e0Var, d0Var);
        }
        e0VarM.f6715a = jG;
        if (e0Var2.f6715a != 1) {
            fVar.n(d0Var);
        }
        return e0VarM;
    }

    public static final boolean p(c0 c0Var) {
        e0 e0Var;
        long j2 = f6751e;
        i iVar = f6752f;
        if (iVar.f6729a > 0) {
            j2 = iVar.b[0];
        }
        e0 e0Var2 = null;
        e0 e0VarC = null;
        int i2 = 0;
        for (e0 e0VarC2 = c0Var.c(); e0VarC2 != null; e0VarC2 = e0VarC2.b) {
            long j3 = e0VarC2.f6715a;
            if (j3 != 0) {
                if (Intrinsics.g(j3, j2) >= 0) {
                    i2++;
                } else if (e0Var2 == null) {
                    i2++;
                    e0Var2 = e0VarC2;
                } else {
                    if (Intrinsics.g(e0VarC2.f6715a, e0Var2.f6715a) < 0) {
                        e0Var = e0Var2;
                        e0Var2 = e0VarC2;
                    } else {
                        e0Var = e0VarC2;
                    }
                    if (e0VarC == null) {
                        e0VarC = c0Var.c();
                        e0 e0Var3 = e0VarC;
                        while (true) {
                            if (e0VarC == null) {
                                e0VarC = e0Var3;
                                break;
                            }
                            if (Intrinsics.g(e0VarC.f6715a, j2) >= 0) {
                                break;
                            }
                            if (Intrinsics.g(e0Var3.f6715a, e0VarC.f6715a) < 0) {
                                e0Var3 = e0VarC;
                            }
                            e0VarC = e0VarC.b;
                        }
                    }
                    e0Var2.f6715a = 0L;
                    e0Var2.a(e0VarC);
                    e0Var2 = e0Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void q(c0 c0Var) {
        if (p(c0Var)) {
            x xVar = f6753g;
            int i2 = xVar.f6788a;
            int iIdentityHashCode = System.identityHashCode(c0Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = xVar.f6788a - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) xVar.b)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        androidx.compose.runtime.internal.p pVar = ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i6];
                        if (c0Var == (pVar != null ? pVar.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) xVar.b)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = xVar.f6788a;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(xVar.f6788a + 1);
                                        break;
                                    }
                                    if (((int[]) xVar.b)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    androidx.compose.runtime.internal.p pVar2 = ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i6];
                                    if ((pVar2 != null ? pVar2.get() : null) == c0Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                androidx.compose.runtime.internal.p pVar3 = ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i8];
                                if ((pVar3 != null ? pVar3.get() : null) == c0Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            androidx.compose.runtime.internal.p[] pVarArr = (androidx.compose.runtime.internal.p[]) xVar.f6789c;
            int length = pVarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                androidx.compose.runtime.internal.p[] pVarArr2 = new androidx.compose.runtime.internal.p[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(pVarArr, i10, pVarArr2, i12, i2 - i10);
                System.arraycopy((androidx.compose.runtime.internal.p[]) xVar.f6789c, 0, pVarArr2, 0, i10);
                kotlin.collections.u.e(i12, (int[]) xVar.b, i10, iArr, i2);
                kotlin.collections.u.h(0, (int[]) xVar.b, i10, iArr, 6);
                xVar.f6789c = pVarArr2;
                xVar.b = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(pVarArr, i10, pVarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) xVar.b;
                kotlin.collections.u.e(i13, iArr2, i10, iArr2, i2);
            }
            ((androidx.compose.runtime.internal.p[]) xVar.f6789c)[i10] = new androidx.compose.runtime.internal.p(c0Var);
            ((int[]) xVar.b)[i10] = iIdentityHashCode;
            xVar.f6788a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final e0 s(e0 e0Var, long j2, j jVar) {
        e0 e0Var2 = null;
        while (e0Var != null) {
            long j3 = e0Var.f6715a;
            if (j3 != 0 && Intrinsics.g(j3, j2) <= 0 && !jVar.c(j3) && (e0Var2 == null || Intrinsics.g(e0Var2.f6715a, e0Var.f6715a) < 0)) {
                e0Var2 = e0Var;
            }
            e0Var = e0Var.b;
        }
        if (e0Var2 != null) {
            return e0Var2;
        }
        return null;
    }

    public static final e0 t(e0 e0Var, c0 c0Var) {
        e0 e0VarS;
        f fVarJ = j();
        Function1 function1E = fVarJ.e();
        if (function1E != null) {
            function1E.invoke(c0Var);
        }
        e0 e0VarS2 = s(e0Var, fVarJ.g(), fVarJ.d());
        if (e0VarS2 != null) {
            return e0VarS2;
        }
        synchronized (f6749c) {
            f fVarJ2 = j();
            e0 e0VarC = c0Var.c();
            e0VarC.getClass();
            e0VarS = s(e0VarC, fVarJ2.g(), fVarJ2.d());
            if (e0VarS == null) {
                r();
                throw null;
            }
        }
        return e0VarS;
    }

    public static final void u(int i2) {
        i iVar = f6752f;
        int i3 = iVar.f6731d[i2];
        iVar.b(i3, iVar.f6729a - 1);
        iVar.f6729a--;
        long[] jArr = iVar.b;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (Intrinsics.g(jArr[i5], j2) <= 0) {
                break;
            }
            iVar.b(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = iVar.b;
        int i6 = iVar.f6729a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < iVar.f6729a && Intrinsics.g(jArr2[i7], jArr2[i8]) < 0) {
                if (Intrinsics.g(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                iVar.b(i7, i3);
                i3 = i7;
            } else {
                if (Intrinsics.g(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                iVar.b(i8, i3);
                i3 = i8;
            }
        }
        iVar.f6731d[i2] = iVar.f6732e;
        iVar.f6732e = i2;
    }

    public static final Object v(a aVar, Function1 function1) {
        long j2 = aVar.b;
        Object objInvoke = function1.invoke(f6750d.b(j2));
        long j3 = f6751e;
        f6751e = 1 + j3;
        j jVarB = f6750d.b(j2);
        f6750d = jVarB;
        aVar.b = j3;
        aVar.f6716a = jVarB;
        aVar.f6698g = 0;
        aVar.f6699h = null;
        aVar.o();
        f6750d = f6750d.f(j3);
        return objInvoke;
    }

    public static final e0 w(e0 e0Var, c0 c0Var, f fVar) {
        e0 e0VarS;
        if (fVar.f()) {
            fVar.n(c0Var);
        }
        long jG = fVar.g();
        e0 e0VarS2 = s(e0Var, jG, fVar.d());
        if (e0VarS2 == null) {
            r();
            throw null;
        }
        if (e0VarS2.f6715a == fVar.g()) {
            return e0VarS2;
        }
        synchronized (f6749c) {
            e0VarS = s(c0Var.c(), jG, fVar.d());
            if (e0VarS == null) {
                r();
                throw null;
            }
            if (e0VarS.f6715a != jG) {
                e0 e0VarM = m(e0VarS, c0Var);
                e0VarM.a(e0VarS);
                e0VarM.f6715a = fVar.g();
                e0VarS = e0VarM;
            }
        }
        if (e0VarS2.f6715a != 1) {
            fVar.n(c0Var);
        }
        return e0VarS;
    }
}
