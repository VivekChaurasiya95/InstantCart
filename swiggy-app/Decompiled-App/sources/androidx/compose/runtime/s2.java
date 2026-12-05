package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class s2 extends androidx.compose.runtime.snapshots.d0 implements g1, androidx.compose.runtime.snapshots.o {
    public r2 b;

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.b = (r2) e0Var;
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
        if (((r2) e0Var2).f6644c == ((r2) e0Var3).f6644c) {
            return e0Var2;
        }
        return null;
    }

    public final int i() {
        return ((r2) androidx.compose.runtime.snapshots.m.t(this.b, this)).f6644c;
    }

    public final void j(int i2) {
        androidx.compose.runtime.snapshots.f fVarJ;
        r2 r2Var = (r2) androidx.compose.runtime.snapshots.m.h(this.b);
        if (r2Var.f6644c != i2) {
            r2 r2Var2 = this.b;
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                fVarJ = androidx.compose.runtime.snapshots.m.j();
                ((r2) androidx.compose.runtime.snapshots.m.o(r2Var2, this, fVarJ, r2Var)).f6644c = i2;
            }
            androidx.compose.runtime.snapshots.m.n(fVarJ, this);
        }
    }

    public final String toString() {
        return "MutableIntState(value=" + ((r2) androidx.compose.runtime.snapshots.m.h(this.b)).f6644c + ")@" + hashCode();
    }
}
