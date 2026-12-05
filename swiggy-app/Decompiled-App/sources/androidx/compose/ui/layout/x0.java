package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements w0 {
    @Override // androidx.compose.ui.layout.w0
    public final c0 b(c0 c0Var) {
        v0 v0Var;
        v0 v0Var2 = c0Var instanceof v0 ? (v0) c0Var : null;
        if (v0Var2 != null) {
            return v0Var2;
        }
        androidx.compose.ui.node.g1 g1Var = (androidx.compose.ui.node.g1) c0Var;
        androidx.compose.ui.node.o0 o0VarF1 = g1Var.f1();
        return (o0VarF1 == null || (v0Var = o0VarF1.s) == null) ? g1Var : v0Var;
    }
}
