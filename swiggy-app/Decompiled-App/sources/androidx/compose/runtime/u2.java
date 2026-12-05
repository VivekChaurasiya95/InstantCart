package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class u2 extends androidx.compose.runtime.snapshots.d0 implements androidx.compose.runtime.snapshots.o, y2, h1 {
    public t2 b;

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.b = (t2) e0Var;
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
        if (((t2) e0Var2).f6801c == ((t2) e0Var3).f6801c) {
            return e0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Long.valueOf(i());
    }

    public final long i() {
        return ((t2) androidx.compose.runtime.snapshots.m.t(this.b, this)).f6801c;
    }

    public final void j(long j2) {
        androidx.compose.runtime.snapshots.f fVarJ;
        t2 t2Var = (t2) androidx.compose.runtime.snapshots.m.h(this.b);
        if (t2Var.f6801c != j2) {
            t2 t2Var2 = this.b;
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                fVarJ = androidx.compose.runtime.snapshots.m.j();
                ((t2) androidx.compose.runtime.snapshots.m.o(t2Var2, this, fVarJ, t2Var)).f6801c = j2;
            }
            androidx.compose.runtime.snapshots.m.n(fVarJ, this);
        }
    }

    @Override // androidx.compose.runtime.h1
    public final void setValue(Object obj) {
        j(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((t2) androidx.compose.runtime.snapshots.m.h(this.b)).f6801c + ")@" + hashCode();
    }
}
