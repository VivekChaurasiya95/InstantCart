package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.h, androidx.compose.ui.node.j1 {
    public final androidx.compose.foundation.interaction.l q;
    public final boolean r;
    public final float s;
    public final androidx.compose.ui.graphics.d0 t;
    public androidx.compose.material.ripple.a u;

    public u0(androidx.compose.foundation.interaction.l lVar, boolean z, float f2, androidx.compose.ui.graphics.d0 d0Var) {
        this.q = lVar;
        this.r = z;
        this.s = f2;
        this.t = d0Var;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        androidx.compose.ui.node.c0.g(this, new s0(this, 0));
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.node.c0.g(this, new s0(this, 0));
    }
}
