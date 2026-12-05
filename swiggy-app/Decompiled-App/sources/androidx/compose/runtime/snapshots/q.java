package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.z0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6759a = new Object();

    public static final void a(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static final boolean b(z zVar, int i2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar, boolean z) {
        boolean z2;
        synchronized (f6759a) {
            try {
                int i3 = zVar.f6795d;
                if (i3 == i2) {
                    zVar.f6794c = cVar;
                    z2 = true;
                    if (z) {
                        zVar.f6796e++;
                    }
                    zVar.f6795d = i3 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final int c(long[] jArr, long j2) {
        int length = jArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            long j3 = jArr[i3];
            if (j2 > j3) {
                i2 = i3 + 1;
            } else {
                if (j2 >= j3) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static f d() {
        return (f) m.b.j();
    }

    public static final z e(SnapshotStateList snapshotStateList) {
        z zVar = snapshotStateList.f6691a;
        zVar.getClass();
        return (z) m.t(zVar, snapshotStateList);
    }

    public static final int f(SnapshotStateList snapshotStateList) {
        z zVar = snapshotStateList.f6691a;
        zVar.getClass();
        return ((z) m.h(zVar)).f6796e;
    }

    public static f g(f fVar) {
        if (fVar instanceof j0) {
            j0 j0Var = (j0) fVar;
            if (j0Var.t == androidx.compose.runtime.internal.g.c()) {
                j0Var.r = null;
                return fVar;
            }
        }
        if (fVar instanceof k0) {
            k0 k0Var = (k0) fVar;
            if (k0Var.f6746i == androidx.compose.runtime.internal.g.c()) {
                k0Var.f6745h = null;
                return fVar;
            }
        }
        f fVarG = m.g(fVar, null, false);
        fVarG.j();
        return fVarG;
    }

    public static final boolean h(SnapshotStateList snapshotStateList, Function1 function1) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        Object objInvoke;
        f fVarJ;
        boolean zB;
        do {
            synchronized (f6759a) {
                z zVar = snapshotStateList.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.g gVarD = cVar.d();
            objInvoke = function1.invoke(gVarD);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarA = gVarD.a();
            if (Intrinsics.e(cVarA, cVar)) {
                break;
            }
            z zVar3 = snapshotStateList.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = b((z) m.w(zVar3, snapshotStateList, fVarJ), i2, cVarA, true);
            }
            m.n(fVarJ, snapshotStateList);
        } while (!zB);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static Object i(z0 z0Var, Function0 function0) {
        f j0Var;
        f fVar = (f) m.b.j();
        if (fVar instanceof j0) {
            j0 j0Var2 = (j0) fVar;
            if (j0Var2.t == androidx.compose.runtime.internal.g.c()) {
                Function1 function1 = j0Var2.r;
                Function1 function2 = j0Var2.s;
                try {
                    ((j0) fVar).r = m.k(z0Var, function1, true);
                    ((j0) fVar).s = function2;
                    return function0.invoke();
                } finally {
                    j0Var2.r = function1;
                    j0Var2.s = function2;
                }
            }
        }
        if (fVar == null || (fVar instanceof b)) {
            j0Var = new j0(fVar instanceof b ? (b) fVar : null, z0Var, null, true, false);
        } else {
            j0Var = fVar.u(z0Var);
        }
        try {
            f fVarJ = j0Var.j();
            try {
                Object objInvoke = function0.invoke();
                f.q(fVarJ);
                j0Var.c();
                return objInvoke;
            } catch (Throwable th) {
                f.q(fVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            j0Var.c();
            throw th2;
        }
    }

    public static void j(f fVar, f fVar2, Function1 function1) {
        if (fVar != fVar2) {
            fVar2.getClass();
            f.q(fVar);
            fVar2.c();
        } else if (fVar instanceof j0) {
            ((j0) fVar).r = function1;
        } else if (fVar instanceof k0) {
            ((k0) fVar).f6745h = function1;
        } else {
            com.google.gson.internal.c.j(fVar, "Non-transparent snapshot was reused: ");
        }
    }
}
