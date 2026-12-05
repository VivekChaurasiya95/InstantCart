package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75566a;
    public final int b;

    public l0(int i2, int i3) {
        this.f75566a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f75566a == l0Var.f75566a && this.b == l0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f75566a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("BrandPagesLayoutMeasured(completeHeaderHeightPx=", ", restaurantCardHeightPx=", this.f75566a, this.b, ")");
    }
}
