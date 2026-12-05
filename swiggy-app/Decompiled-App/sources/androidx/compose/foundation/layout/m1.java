package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 extends o1 {
    public IntrinsicSize o;
    public boolean p;

    @Override // androidx.compose.foundation.layout.o1
    public final long a1(androidx.compose.ui.layout.y0 y0Var, long j2) {
        int iY = this.o == IntrinsicSize.Min ? y0Var.y(androidx.compose.ui.unit.b.i(j2)) : y0Var.b(androidx.compose.ui.unit.b.i(j2));
        if (iY < 0) {
            iY = 0;
        }
        if (iY < 0) {
            androidx.compose.ui.unit.j.a("height must be >= 0");
        }
        return androidx.compose.ui.unit.c.h(0, Integer.MAX_VALUE, iY, iY);
    }

    @Override // androidx.compose.foundation.layout.o1
    public final boolean b1() {
        return this.p;
    }

    @Override // androidx.compose.foundation.layout.o1, androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return this.o == IntrinsicSize.Min ? y0Var.y(i2) : y0Var.b(i2);
    }

    @Override // androidx.compose.foundation.layout.o1, androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return this.o == IntrinsicSize.Min ? y0Var.y(i2) : y0Var.b(i2);
    }
}
