package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f46947a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CornerRadius f46949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46950e;

    public l(h hVar, int i2, int i3, CornerRadius cornerRadius, int i4) {
        this.f46947a = hVar;
        this.b = i2;
        this.f46948c = i3;
        this.f46949d = cornerRadius;
        this.f46950e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f46947a.equals(lVar.f46947a) && this.b == lVar.b && this.f46948c == lVar.f46948c && this.f46949d.equals(lVar.f46949d) && this.f46950e == lVar.f46950e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46950e) + ((this.f46949d.hashCode() + androidx.camera.camera2.internal.l.b(this.f46948c, androidx.camera.camera2.internal.l.b(this.b, this.f46947a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutRestaurantHorizontalTileGeometry(style=");
        sb.append(this.f46947a);
        sb.append(", imageWidthPx=");
        sb.append(this.b);
        sb.append(", imageHeightPx=");
        sb.append(this.f46948c);
        sb.append(", imageCornerRadius=");
        sb.append(this.f46949d);
        sb.append(", contentGapPx=");
        return androidx.camera.camera2.internal.l.r(sb, this.f46950e, ")");
    }
}
