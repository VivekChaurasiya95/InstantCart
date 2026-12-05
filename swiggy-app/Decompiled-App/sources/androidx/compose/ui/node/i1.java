package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements androidx.compose.ui.layout.y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.layout.y0 f7817a;
    public final NodeMeasuringIntrinsics$IntrinsicMinMax b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NodeMeasuringIntrinsics$IntrinsicWidthHeight f7818c;

    public i1(androidx.compose.ui.layout.y0 y0Var, NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax, NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
        this.f7817a = y0Var;
        this.b = nodeMeasuringIntrinsics$IntrinsicMinMax;
        this.f7818c = nodeMeasuringIntrinsics$IntrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        return this.f7817a.H(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        return this.f7817a.O(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) {
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight = NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width;
        androidx.compose.ui.layout.y0 y0Var = this.f7817a;
        NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight2 = this.f7818c;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = this.b;
        if (nodeMeasuringIntrinsics$IntrinsicWidthHeight2 == nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
            return new androidx.compose.ui.layout.r(nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? y0Var.O(androidx.compose.ui.unit.b.h(j2)) : y0Var.H(androidx.compose.ui.unit.b.h(j2)), androidx.compose.ui.unit.b.d(j2) ? androidx.compose.ui.unit.b.h(j2) : 32767, 2);
        }
        return new androidx.compose.ui.layout.r(androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : 32767, nodeMeasuringIntrinsics$IntrinsicMinMax == NodeMeasuringIntrinsics$IntrinsicMinMax.Max ? y0Var.b(androidx.compose.ui.unit.b.i(j2)) : y0Var.y(androidx.compose.ui.unit.b.i(j2)), 2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        return this.f7817a.b(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final Object m() {
        return this.f7817a.m();
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        return this.f7817a.y(i2);
    }
}
