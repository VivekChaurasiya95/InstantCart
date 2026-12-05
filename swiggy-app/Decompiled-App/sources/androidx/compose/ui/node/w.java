package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public interface w extends i {
    default int b(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i(new androidx.compose.ui.layout.y(n0Var, n0Var.getLayoutDirection()), new i1(y0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    default int d(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return new com.airbnb.lottie.network.d(this, 14).t(new androidx.compose.ui.layout.y(n0Var, n0Var.getLayoutDirection()), new i1(y0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int e(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return new in.swiggy.android.mvvm.home.e1(this).z(new androidx.compose.ui.layout.y(n0Var, n0Var.getLayoutDirection()), new i1(y0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13)).getHeight();
    }

    default int f(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return i(new androidx.compose.ui.layout.y(n0Var, n0Var.getLayoutDirection()), new i1(y0Var, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7)).getWidth();
    }

    androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2);
}
