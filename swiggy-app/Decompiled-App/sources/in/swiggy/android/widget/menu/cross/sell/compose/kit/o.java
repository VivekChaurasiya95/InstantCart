package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuCrossSellVariant f75130a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75133e;

    public o(MenuCrossSellVariant menuCrossSellVariant, int i2, int i3, int i4, boolean z) {
        menuCrossSellVariant.getClass();
        this.f75130a = menuCrossSellVariant;
        this.b = i2;
        this.f75131c = i3;
        this.f75132d = i4;
        this.f75133e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f75130a == oVar.f75130a && this.b == oVar.b && this.f75131c == oVar.f75131c && this.f75132d == oVar.f75132d && this.f75133e == oVar.f75133e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75133e) + androidx.camera.camera2.internal.l.b(this.f75132d, androidx.camera.camera2.internal.l.b(this.f75131c, androidx.camera.camera2.internal.l.b(this.b, this.f75130a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuCrossSellPresentationUiData(variant=");
        sb.append(this.f75130a);
        sb.append(", rowCount=");
        sb.append(this.b);
        sb.append(", cardHeightDp=");
        androidx.camera.camera2.internal.l.B(this.f75131c, this.f75132d, ", carouselViewportHeightDp=", ", useCompactItem=", sb);
        return w.q(sb, this.f75133e, ")");
    }
}
