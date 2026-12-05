package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends androidx.compose.ui.p implements androidx.compose.ui.node.r1 {
    public float o;
    public boolean p;

    @Override // androidx.compose.ui.node.r1
    public final Object r0(androidx.compose.ui.unit.d dVar, Object obj) {
        f2 f2Var = obj instanceof f2 ? (f2) obj : null;
        if (f2Var == null) {
            f2Var = new f2();
        }
        f2Var.f3567a = this.o;
        f2Var.b = this.p;
        return f2Var;
    }
}
