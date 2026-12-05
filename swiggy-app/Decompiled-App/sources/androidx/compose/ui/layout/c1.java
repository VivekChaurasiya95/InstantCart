package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7616a;
    public final y0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Enum f7617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enum f7618d;

    public /* synthetic */ c1(y0 y0Var, Enum r2, Enum r3, int i2) {
        this.f7616a = i2;
        this.b = y0Var;
        this.f7617c = r2;
        this.f7618d = r3;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        switch (this.f7616a) {
            case 0:
                break;
        }
        return this.b.H(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        switch (this.f7616a) {
            case 0:
                break;
        }
        return this.b.O(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final t1 R(long j2) {
        switch (this.f7616a) {
            case 0:
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight = (MeasuringIntrinsics$IntrinsicWidthHeight) this.f7618d;
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight2 = MeasuringIntrinsics$IntrinsicWidthHeight.Width;
                MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax = (MeasuringIntrinsics$IntrinsicMinMax) this.f7617c;
                y0 y0Var = this.b;
                if (measuringIntrinsics$IntrinsicWidthHeight == measuringIntrinsics$IntrinsicWidthHeight2) {
                    return new r(measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? y0Var.O(androidx.compose.ui.unit.b.h(j2)) : y0Var.H(androidx.compose.ui.unit.b.h(j2)), androidx.compose.ui.unit.b.d(j2) ? androidx.compose.ui.unit.b.h(j2) : 32767, 1);
                }
                return new r(androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : 32767, measuringIntrinsics$IntrinsicMinMax == MeasuringIntrinsics$IntrinsicMinMax.Max ? y0Var.b(androidx.compose.ui.unit.b.i(j2)) : y0Var.y(androidx.compose.ui.unit.b.i(j2)), 1);
            default:
                IntrinsicWidthHeight intrinsicWidthHeight = (IntrinsicWidthHeight) this.f7618d;
                IntrinsicWidthHeight intrinsicWidthHeight2 = IntrinsicWidthHeight.Width;
                IntrinsicMinMax intrinsicMinMax = (IntrinsicMinMax) this.f7617c;
                y0 y0Var2 = this.b;
                if (intrinsicWidthHeight == intrinsicWidthHeight2) {
                    return new r(intrinsicMinMax == IntrinsicMinMax.Max ? y0Var2.O(androidx.compose.ui.unit.b.h(j2)) : y0Var2.H(androidx.compose.ui.unit.b.h(j2)), androidx.compose.ui.unit.b.d(j2) ? androidx.compose.ui.unit.b.h(j2) : 32767, 0);
                }
                return new r(androidx.compose.ui.unit.b.e(j2) ? androidx.compose.ui.unit.b.i(j2) : 32767, intrinsicMinMax == IntrinsicMinMax.Max ? y0Var2.b(androidx.compose.ui.unit.b.i(j2)) : y0Var2.y(androidx.compose.ui.unit.b.i(j2)), 0);
        }
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        switch (this.f7616a) {
            case 0:
                break;
        }
        return this.b.b(i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final Object m() {
        switch (this.f7616a) {
            case 0:
                break;
        }
        return this.b.m();
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        switch (this.f7616a) {
            case 0:
                break;
        }
        return this.b.y(i2);
    }
}
