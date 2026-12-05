package in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71823a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71825d;

    public b(float f2, float f3, float f4, float f5) {
        this.f71823a = f2;
        this.b = f3;
        this.f71824c = f4;
        this.f71825d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f71823a, bVar.f71823a) == 0 && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.f71824c, bVar.f71824c) == 0 && Float.compare(this.f71825d, bVar.f71825d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f71825d) + a1.c(this.f71824c, a1.c(this.b, Float.hashCode(this.f71823a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("DinersoneRestaurantGridCornerRadiusUiModel(topLeftDp=", this.f71823a, ", topRightDp=", this.b, ", bottomRightDp="), this.f71824c, ", bottomLeftDp=", this.f71825d, ")");
    }
}
