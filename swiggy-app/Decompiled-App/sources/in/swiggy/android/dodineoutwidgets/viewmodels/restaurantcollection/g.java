package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46915a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46917d;

    public g(int i2, int i3, int i4, int i5) {
        this.f46915a = i2;
        this.b = i3;
        this.f46916c = i4;
        this.f46917d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f46915a == gVar.f46915a && this.b == gVar.b && this.f46916c == gVar.f46916c && this.f46917d == gVar.f46917d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46917d) + androidx.camera.camera2.internal.l.b(this.f46916c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f46915a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f46916c, this.f46917d, ", bottomPx=", ")", w.u("DineoutRestaurantCollectionResolvedPadding(leftPx=", ", topPx=", this.f46915a, this.b, ", rightPx="));
    }
}
