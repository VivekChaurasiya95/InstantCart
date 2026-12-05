package in.swiggy.android.widget.menu.header.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75557a;
    public final int b;

    public k(int i2, int i3) {
        this.f75557a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f75557a == kVar.f75557a && this.b == kVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f75557a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("BrandPagesLayoutMeasured(completeHeaderHeightPx=", ", restaurantCardHeightPx=", this.f75557a, this.b, ")");
    }
}
