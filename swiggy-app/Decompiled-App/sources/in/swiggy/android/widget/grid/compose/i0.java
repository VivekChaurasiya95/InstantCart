package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridPresentationVariant f71617a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f71618c;

    public i0(GridPresentationVariant gridPresentationVariant, int i2, Float f2) {
        gridPresentationVariant.getClass();
        this.f71617a = gridPresentationVariant;
        this.b = i2;
        this.f71618c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f71617a == i0Var.f71617a && this.b == i0Var.b && Intrinsics.e(this.f71618c, i0Var.f71618c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f71617a.hashCode() * 31, 31);
        Float f2 = this.f71618c;
        return iB + (f2 == null ? 0 : f2.hashCode());
    }

    public final String toString() {
        return "GridPresentationUiModel(variant=" + this.f71617a + ", fixedPageIndicatorPageCount=" + this.b + ", itemHeightDp=" + this.f71618c + ")";
    }
}
