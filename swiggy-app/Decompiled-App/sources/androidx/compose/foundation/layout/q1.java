package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends o1 {
    public IntrinsicSize o;
    public boolean p;

    @Override // androidx.compose.foundation.layout.o1
    public final long a1(androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iH = this.o == IntrinsicSize.Min ? y0Var.H(androidx.compose.ui.unit.b.h(j2)) : y0Var.O(androidx.compose.ui.unit.b.h(j2));
        if (iH < 0) {
            iH = 0;
        }
        if (iH < 0) {
            androidx.compose.ui.unit.j.a("width must be >= 0");
        }
        return androidx.compose.ui.unit.c.h(iH, iH, 0, Integer.MAX_VALUE);
    }

    @Override // androidx.compose.foundation.layout.o1, androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return this.o == IntrinsicSize.Min ? y0Var.H(i2) : y0Var.O(i2);
    }

    @Override // androidx.compose.foundation.layout.o1
    public final boolean b1() {
        return this.p;
    }

    @Override // androidx.compose.foundation.layout.o1, androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return this.o == IntrinsicSize.Min ? y0Var.H(i2) : y0Var.O(i2);
    }
}
