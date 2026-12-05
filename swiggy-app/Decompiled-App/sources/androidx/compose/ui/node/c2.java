package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends androidx.compose.runtime.a {
    @Override // androidx.compose.runtime.b
    public final void a(int i2, int i3, int i4) {
        ((f0) this.b).L(i2, i3, i4);
    }

    @Override // androidx.compose.runtime.b
    public final void b(int i2, int i3) {
        ((f0) this.b).R(i2, i3);
    }

    @Override // androidx.compose.runtime.b
    public final /* bridge */ /* synthetic */ void d(int i2, Object obj) {
    }

    @Override // androidx.compose.runtime.b
    public final void e() {
        o1 o1Var = ((f0) this.f6272a).o;
        if (o1Var != null) {
            ((androidx.compose.ui.platform.u) o1Var).x();
        }
    }

    @Override // androidx.compose.runtime.b
    public final void h(int i2, Object obj) {
        ((f0) this.b).B(i2, (f0) obj);
    }

    @Override // androidx.compose.runtime.b
    public final void j() {
        ((f0) this.b).b();
    }

    @Override // androidx.compose.runtime.a
    public final void o() {
        ((f0) this.f6272a).Q();
    }
}
