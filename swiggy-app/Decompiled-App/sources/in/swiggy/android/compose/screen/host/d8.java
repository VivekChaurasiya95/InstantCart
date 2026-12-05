package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34805a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34807d;

    public d8(int i2, int i3, boolean z, boolean z2) {
        this.f34805a = z;
        this.b = z2;
        this.f34806c = i2;
        this.f34807d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) obj;
        return this.f34805a == d8Var.f34805a && this.b == d8Var.b && this.f34806c == d8Var.f34806c && this.f34807d == d8Var.f34807d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34807d) + androidx.camera.camera2.internal.l.b(this.f34806c, defpackage.w.c(Boolean.hashCode(this.f34805a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f34806c, this.f34807d, ", restaurantCardHeightPx=", ")", com.swiggy.assure.v1.x0.q("MenuBrandPagesHostUiState(isAvailable=", ", isMenuRevealed=", ", completeHeaderHeightPx=", this.f34805a, this.b));
    }
}
