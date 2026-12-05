package androidx.compose.runtime;

import androidx.compose.runtime.internal.AtomicInt;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6551a;
    public final Object b;

    public i1() {
        this.f6551a = new androidx.collection.p0();
        this.b = new androidx.collection.p0();
    }

    public void a(b1 b1Var) {
        androidx.collection.p0 p0Var = (androidx.collection.p0) this.f6551a;
        Object objG = ((androidx.collection.p0) this.b).g(b1Var);
        if (objG != null) {
            int i2 = 19;
            if (!(objG instanceof androidx.collection.l0)) {
                androidx.compose.runtime.collection.a.c(p0Var, (z0) objG, new androidx.compose.foundation.o1(b1Var, i2));
                return;
            }
            androidx.collection.l0 l0Var = (androidx.collection.l0) objG;
            Object[] objArr = l0Var.f2162a;
            int i3 = l0Var.b;
            for (int i4 = 0; i4 < i3; i4++) {
                Object obj = objArr[i4];
                obj.getClass();
                androidx.compose.runtime.collection.a.c(p0Var, (z0) obj, new androidx.compose.foundation.o1(b1Var, i2));
            }
        }
    }

    @Override // androidx.compose.runtime.h
    public void cancel() {
        if (((AtomicInt) this.b).compareAndSet(1, 1)) {
            return;
        }
        ((androidx.compose.foundation.relocation.f) this.f6551a).invoke();
    }

    public i1(androidx.compose.foundation.relocation.f fVar) {
        this.f6551a = fVar;
        this.b = new AtomicInt(0);
    }
}
