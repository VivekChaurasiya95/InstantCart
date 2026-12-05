package androidx.compose.runtime;

import app.rive.Result;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6797a = new Object();
    public static final j0 b = new j0(0);

    public static final void a(int i2, int i3, List list) {
        int i4 = i(i2, list);
        if (i4 < 0) {
            i4 = -(i4 + 1);
        }
        while (i4 < list.size() && ((q0) list.get(i4)).b < i3) {
        }
    }

    public static void b(androidx.compose.runtime.composer.gapbuffer.k kVar, List list, z1 z1Var) {
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iC = kVar.c((androidx.compose.runtime.composer.gapbuffer.b) list.get(i2));
            int iP = kVar.P(kVar.r(iC), kVar.b);
            Object obj = iP < kVar.g(kVar.r(iC + 1), kVar.b) ? kVar.f6410c[kVar.h(iP)] : l.f6605a;
            y1 y1Var = obj instanceof y1 ? (y1) obj : null;
            if (y1Var != null) {
                y1Var.f6837a = z1Var;
            }
        }
    }

    public static final h1 c(kotlinx.coroutines.flow.g gVar, Object obj, CoroutineContext coroutineContext, m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        i0 i0Var = (i0) mVar;
        boolean zI = i0Var.i(coroutineContext) | i0Var.i(gVar);
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (zI || objU == w0Var) {
            objU = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1(coroutineContext, gVar, null);
            i0Var.t0(objU);
        }
        Function2 function2 = (Function2) objU;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = p(obj);
            i0Var.t0(objU2);
        }
        h1 h1Var = (h1) objU2;
        boolean zI2 = i0Var.i(function2);
        Object objU3 = i0Var.U();
        if (zI2 || objU3 == w0Var) {
            objU3 = new SnapshotStateKt__ProduceStateKt$produceState$3$1(function2, h1Var, null);
            i0Var.t0(objU3);
        }
        j.i(gVar, coroutineContext, (Function2) objU3, i0Var);
        return h1Var;
    }

    public static final h1 d(kotlinx.coroutines.flow.p0 p0Var, m mVar, int i2) {
        return c(p0Var, p0Var.getValue(), EmptyCoroutineContext.f87364a, mVar, (i2 & 14) | ((i2 << 3) & 896), 0);
    }

    public static final void e(androidx.compose.runtime.composer.gapbuffer.g gVar, ArrayList arrayList, int i2) {
        boolean zL = gVar.l(i2);
        int[] iArr = gVar.b;
        if (zL) {
            arrayList.add(gVar.n(i2));
            return;
        }
        int i3 = iArr[(i2 * 5) + 3] + i2;
        for (int i4 = i2 + 1; i4 < i3; i4 += iArr[(i4 * 5) + 3]) {
            e(gVar, arrayList, i4);
        }
    }

    public static final androidx.compose.runtime.collection.c f() {
        androidx.work.impl.model.z zVar = x2.b;
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) zVar.j();
        if (cVar != null) {
            return cVar;
        }
        androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new h0[0]);
        zVar.M(cVar2);
        return cVar2;
    }

    public static final a0 g(w0 w0Var, Function0 function0) {
        androidx.work.impl.model.z zVar = x2.f6834a;
        return new a0(w0Var, function0);
    }

    public static final a0 h(Function0 function0) {
        androidx.work.impl.model.z zVar = x2.f6834a;
        return new a0(null, function0);
    }

    public static final int i(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iF = Intrinsics.f(((q0) list.get(i4)).b, i2);
            if (iF < 0) {
                i3 = i4 + 1;
            } else {
                if (iF <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int j(m mVar) {
        mVar.getClass();
        return Long.hashCode(((i0) mVar).T);
    }

    public static final long k(m mVar) {
        return ((i0) mVar).T;
    }

    public static final Object l(Object obj, Object obj2, Object obj3) {
        r0 r0Var = obj instanceof r0 ? (r0) obj : null;
        if (r0Var == null) {
            return null;
        }
        if (Intrinsics.e(r0Var.a(), obj2) && Intrinsics.e(r0Var.b(), obj3)) {
            return obj;
        }
        Object objL = l(r0Var.a(), obj2, obj3);
        return objL == null ? l(r0Var.b(), obj2, obj3) : objL;
    }

    public static final void m() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final u2 n(long j2) {
        return new ParcelableSnapshotMutableLongState(j2);
    }

    public static final h1 o(Object obj, w0 w0Var) {
        return new ParcelableSnapshotMutableState(obj, w0Var);
    }

    public static h1 p(Object obj) {
        return new ParcelableSnapshotMutableState(obj, w0.f6823f);
    }

    public static final h1 q(m mVar, Object obj, Function2 function2) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = p(obj);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        Unit unit = Unit.f87273a;
        boolean zI = i0Var.i(function2);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new SnapshotStateKt__ProduceStateKt$produceState$1$1(function2, h1Var, null);
            i0Var.t0(objU2);
        }
        j.g(i0Var, unit, (Function2) objU2);
        return h1Var;
    }

    public static final h1 r(Result.Loading loading, Object obj, Object obj2, Object obj3, Function2 function2, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = p(loading);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zI = i0Var.i(function2);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new SnapshotStateKt__ProduceStateKt$produceState$4$1(function2, h1Var, null);
            i0Var.t0(objU2);
        }
        j.h(obj, obj2, obj3, (Function2) objU2, i0Var);
        return h1Var;
    }

    public static final h1 s(Result.Loading loading, Object obj, Function2 function2, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = p(loading);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zI = i0Var.i(function2);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new SnapshotStateKt__ProduceStateKt$produceState$2$1(function2, h1Var, null);
            i0Var.t0(objU2);
        }
        j.g(i0Var, obj, (Function2) objU2);
        return h1Var;
    }

    public static final h1 t(Object obj, Object[] objArr, Function2 function2, i0 i0Var) {
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = p(obj);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zI = i0Var.i(function2);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new SnapshotStateKt__ProduceStateKt$produceState$5$1(function2, h1Var, null);
            i0Var.t0(objU2);
        }
        j.j(objArrCopyOf, (Function2) objU2, i0Var);
        return h1Var;
    }

    public static final Object u(androidx.compose.runtime.internal.k kVar, v1 v1Var) {
        v1Var.getClass();
        Object objB = kVar.get(v1Var);
        if (objB == null) {
            objB = v1Var.b();
        }
        return ((c3) objB).a(kVar);
    }

    public static final g0 v(m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.f0(MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, o.f6623e);
        if (i0Var.S) {
            androidx.compose.runtime.composer.gapbuffer.k.z(i0Var.I);
        }
        Object objM = i0Var.M();
        n0 i2Var = objM instanceof n0 ? (n0) objM : null;
        if (i2Var == null) {
            i2Var = new i2(new f0(new g0(i0Var, i0Var.T, i0Var.q, i0Var.C, i0Var.f6545h.t)));
            i0Var.u0(i2Var);
        }
        f2 f2Var = i2Var.f6617a;
        f2Var.getClass();
        f0 f0Var = (f0) f2Var;
        f0Var.a().B(i0Var.m());
        i0Var.s(false);
        return f0Var.a();
    }

    public static final h1 w(Object obj, m mVar) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        if (objU == l.f6605a) {
            objU = p(obj);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        h1Var.setValue(obj);
        return h1Var;
    }

    public static final void x(androidx.compose.runtime.composer.gapbuffer.k kVar, int i2, Object obj) {
        int iH = kVar.h(i2);
        Object[] objArr = kVar.f6410c;
        Object obj2 = objArr[iH];
        objArr[iH] = l.f6605a;
        if (obj == obj2) {
            return;
        }
        o.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final kotlinx.coroutines.flow.f0 y(Function0 function0) {
        return new kotlinx.coroutines.flow.f0(new SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1(function0, null));
    }

    public static final androidx.compose.runtime.internal.k z(w1[] w1VarArr, androidx.compose.runtime.internal.k kVar, androidx.compose.runtime.internal.k kVar2) {
        androidx.compose.runtime.internal.k kVar3 = androidx.compose.runtime.internal.k.f6578g;
        androidx.compose.runtime.internal.j jVar = new androidx.compose.runtime.internal.j(kVar3);
        jVar.f6577g = kVar3;
        for (w1 w1Var : w1VarArr) {
            v1 v1Var = w1Var.f6825a;
            if (w1Var.f6829f || !kVar.containsKey(v1Var)) {
                jVar.put(v1Var, v1Var.d(w1Var, (c3) kVar2.get(v1Var)));
            }
        }
        return jVar.e();
    }
}
