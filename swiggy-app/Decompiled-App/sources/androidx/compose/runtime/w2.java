package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2 extends androidx.compose.runtime.snapshots.d0 implements androidx.compose.runtime.snapshots.o {
    public final w0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v2 f6830c;

    public w2(Object obj, w0 w0Var) {
        this.b = w0Var;
        androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
        v2 v2Var = new v2(fVarJ.g(), obj);
        if (!(fVarJ instanceof androidx.compose.runtime.snapshots.a)) {
            v2Var.b = new v2(1L, obj);
        }
        this.f6830c = v2Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6830c = (v2) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.e0 c() {
        return this.f6830c;
    }

    @Override // androidx.compose.runtime.snapshots.o
    public final w0 e() {
        return this.b;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.e0 f(androidx.compose.runtime.snapshots.e0 e0Var, androidx.compose.runtime.snapshots.e0 e0Var2, androidx.compose.runtime.snapshots.e0 e0Var3) {
        if (this.b.a(((v2) e0Var2).f6819c, ((v2) e0Var3).f6819c)) {
            return e0Var2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((v2) androidx.compose.runtime.snapshots.m.t(this.f6830c, this)).f6819c;
    }

    @Override // androidx.compose.runtime.h1
    public final void setValue(Object obj) {
        androidx.compose.runtime.snapshots.f fVarJ;
        v2 v2Var = (v2) androidx.compose.runtime.snapshots.m.h(this.f6830c);
        if (this.b.a(v2Var.f6819c, obj)) {
            return;
        }
        v2 v2Var2 = this.f6830c;
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            fVarJ = androidx.compose.runtime.snapshots.m.j();
            ((v2) androidx.compose.runtime.snapshots.m.o(v2Var2, this, fVarJ, v2Var)).f6819c = obj;
        }
        androidx.compose.runtime.snapshots.m.n(fVarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((v2) androidx.compose.runtime.snapshots.m.h(this.f6830c)).f6819c + ")@" + hashCode();
    }
}
