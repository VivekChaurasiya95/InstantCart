package androidx.compose.runtime.snapshots;

import androidx.collection.q0;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends b {
    public final b o;
    public boolean p;

    public c(long j2, j jVar, Function1 function1, Function1 function2, b bVar) {
        super(j2, jVar, function1, function2);
        this.o = bVar;
        bVar.k();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void c() {
        if (this.f6717c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final in.swiggy.android.network.interceptors.v w() {
        c cVar;
        b bVar = this.o;
        if (bVar.f6704m || bVar.f6717c) {
            return new g(this);
        }
        q0 q0Var = this.f6699h;
        long j2 = this.b;
        HashMap mapB = q0Var != null ? m.b(bVar.g(), this, this.o.d()) : null;
        Object obj = m.f6749c;
        synchronized (obj) {
            try {
                m.c(this);
                if (q0Var == null || q0Var.f2190d == 0) {
                    cVar = this;
                    cVar.a();
                } else {
                    cVar = this;
                    in.swiggy.android.network.interceptors.v vVarZ = cVar.z(this.o.g(), q0Var, mapB, this.o.d());
                    if (!vVarZ.equals(h.f6726d)) {
                        return vVarZ;
                    }
                    q0 q0VarX = cVar.o.x();
                    if (q0VarX != null) {
                        q0VarX.j(q0Var);
                    } else {
                        cVar.o.B(q0Var);
                        cVar.f6699h = null;
                    }
                }
                if (Intrinsics.g(cVar.o.g(), j2) < 0) {
                    cVar.o.v();
                }
                b bVar2 = cVar.o;
                bVar2.r(bVar2.d().b(j2).a(cVar.f6701j));
                cVar.o.A(j2);
                b bVar3 = cVar.o;
                int i2 = cVar.f6718d;
                cVar.f6718d = -1;
                if (i2 >= 0) {
                    int[] iArr = bVar3.f6702k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i2;
                    bVar3.f6702k = iArrCopyOf;
                } else {
                    bVar3.getClass();
                }
                b bVar4 = cVar.o;
                j jVar = cVar.f6701j;
                bVar4.getClass();
                synchronized (obj) {
                    bVar4.f6701j = bVar4.f6701j.d(jVar);
                    b bVar5 = cVar.o;
                    int[] iArr2 = cVar.f6702k;
                    bVar5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = bVar5.f6702k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        bVar5.f6702k = iArr2;
                    }
                }
                cVar.f6704m = true;
                if (!cVar.p) {
                    cVar.p = true;
                    cVar.o.l();
                }
                return h.f6726d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
