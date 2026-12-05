package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.q f7623a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7624c;

    public d1(androidx.compose.ui.q qVar, androidx.compose.ui.node.g1 g1Var, androidx.compose.ui.node.n1 n1Var) {
        this.f7623a = qVar;
        this.b = g1Var;
        this.f7624c = n1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModifierInfo(");
        sb.append(this.f7623a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        return androidx.camera.camera2.internal.l.s(sb, this.f7624c, ')');
    }
}
