package androidx.compose.runtime;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o2 extends androidx.compose.runtime.snapshots.d0 implements androidx.compose.runtime.snapshots.o, y2, h1 {
    public n2 b;

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.b = (n2) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.e0 c() {
        return this.b;
    }

    @Override // androidx.compose.runtime.snapshots.o
    public final w0 e() {
        return w0.f6823f;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.e0 f(androidx.compose.runtime.snapshots.e0 e0Var, androidx.compose.runtime.snapshots.e0 e0Var2, androidx.compose.runtime.snapshots.e0 e0Var3) {
        if (((n2) e0Var2).f6619c == ((n2) e0Var3).f6619c) {
            return e0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Double.valueOf(((n2) androidx.compose.runtime.snapshots.m.t(this.b, this)).f6619c);
    }

    @Override // androidx.compose.runtime.h1
    public final void setValue(Object obj) {
        androidx.compose.runtime.snapshots.f fVarJ;
        double dDoubleValue = ((Number) obj).doubleValue();
        n2 n2Var = (n2) androidx.compose.runtime.snapshots.m.h(this.b);
        if (n2Var.f6619c == dDoubleValue) {
            return;
        }
        n2 n2Var2 = this.b;
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            fVarJ = androidx.compose.runtime.snapshots.m.j();
            ((n2) androidx.compose.runtime.snapshots.m.o(n2Var2, this, fVarJ, n2Var)).f6619c = dDoubleValue;
        }
        androidx.compose.runtime.snapshots.m.n(fVarJ, this);
    }

    public final String toString() {
        return "MutableDoubleState(value=" + ((n2) androidx.compose.runtime.snapshots.m.h(this.b)).f6619c + ")@" + hashCode();
    }
}
