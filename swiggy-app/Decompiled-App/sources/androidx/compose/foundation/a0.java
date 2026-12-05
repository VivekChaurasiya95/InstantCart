package androidx.compose.foundation;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.x1 {
    public u q;
    public float r;
    public androidx.compose.ui.graphics.w s;
    public androidx.compose.ui.graphics.z0 t;
    public final androidx.compose.ui.draw.c u;

    public a0(float f2, androidx.compose.ui.graphics.w wVar, androidx.compose.ui.graphics.z0 z0Var) {
        this.r = f2;
        this.s = wVar;
        this.t = z0Var;
        androidx.compose.ui.draw.c cVar = new androidx.compose.ui.draw.c(new androidx.compose.ui.draw.d(), new w(this, 0));
        a1(cVar);
        this.u = cVar;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.y.n(b0Var, this.t);
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean k() {
        return false;
    }
}
