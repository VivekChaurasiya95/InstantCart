package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public interface j0 extends androidx.compose.ui.o {
    default int b(androidx.compose.ui.node.n0 n0Var, y0 y0Var, int i2) {
        return i(new y(n0Var, n0Var.getLayoutDirection()), new c1(y0Var, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    default int d(androidx.compose.ui.node.n0 n0Var, y0 y0Var, int i2) {
        return i(new y(n0Var, n0Var.getLayoutDirection()), new c1(y0Var, MeasuringIntrinsics$IntrinsicMinMax.Min, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int e(androidx.compose.ui.node.n0 n0Var, y0 y0Var, int i2) {
        return i(new y(n0Var, n0Var.getLayoutDirection()), new c1(y0Var, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Height, 0), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int f(androidx.compose.ui.node.n0 n0Var, y0 y0Var, int i2) {
        return i(new y(n0Var, n0Var.getLayoutDirection()), new c1(y0Var, MeasuringIntrinsics$IntrinsicMinMax.Max, MeasuringIntrinsics$IntrinsicWidthHeight.Width, 0), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    a1 i(b1 b1Var, y0 y0Var, long j2);
}
