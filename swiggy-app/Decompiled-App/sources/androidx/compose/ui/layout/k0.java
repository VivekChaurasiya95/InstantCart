package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public kotlin.jvm.functions.c o;

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        return (a1) this.o.invoke(b1Var, y0Var, new androidx.compose.ui.unit.b(j2));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.o + ')';
    }
}
