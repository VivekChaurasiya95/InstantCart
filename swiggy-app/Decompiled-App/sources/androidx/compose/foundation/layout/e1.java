package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e1 extends androidx.compose.ui.p implements androidx.compose.ui.node.b2 {
    public x2 o;
    public x2 p;

    public e1() {
        o0 o0Var = z2.f3707a;
        this.o = o0Var;
        this.p = o0Var;
    }

    @Override // androidx.compose.ui.p
    public void S0() {
        androidx.compose.ui.node.k.l(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d1(this, 1));
        b1();
    }

    @Override // androidx.compose.ui.p
    public void T0() {
        this.p = this.o;
        androidx.compose.ui.node.k.n(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d1(this, 0));
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        this.o = z2.f3707a;
    }

    public abstract x2 a1(x2 x2Var);

    public void b1() {
        this.p = a1(this.o);
        androidx.compose.ui.node.k.n(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new d1(this, 0));
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
