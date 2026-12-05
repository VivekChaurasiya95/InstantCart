package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class q2 extends androidx.compose.runtime.snapshots.d0 implements androidx.compose.runtime.snapshots.o, y2, h1 {
    public p2 b;

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.b = (p2) e0Var;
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
        if (((p2) e0Var2).f6627c == ((p2) e0Var3).f6627c) {
            return e0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Float.valueOf(i());
    }

    public final float i() {
        return ((p2) androidx.compose.runtime.snapshots.m.t(this.b, this)).f6627c;
    }

    public final void j(float f2) {
        androidx.compose.runtime.snapshots.f fVarJ;
        p2 p2Var = (p2) androidx.compose.runtime.snapshots.m.h(this.b);
        if (p2Var.f6627c == f2) {
            return;
        }
        p2 p2Var2 = this.b;
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            fVarJ = androidx.compose.runtime.snapshots.m.j();
            ((p2) androidx.compose.runtime.snapshots.m.o(p2Var2, this, fVarJ, p2Var)).f6627c = f2;
        }
        androidx.compose.runtime.snapshots.m.n(fVarJ, this);
    }

    @Override // androidx.compose.runtime.h1
    public final void setValue(Object obj) {
        j(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((p2) androidx.compose.runtime.snapshots.m.h(this.b)).f6627c + ")@" + hashCode();
    }
}
