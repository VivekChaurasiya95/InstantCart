package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77271a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77273d;

    public a(float f2, float f3, float f4, float f5) {
        this.f77271a = f2;
        this.b = f3;
        this.f77272c = f4;
        this.f77273d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f77271a, aVar.f77271a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f77272c, aVar.f77272c) == 0 && Float.compare(this.f77273d, aVar.f77273d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77273d) + a1.c(this.f77272c, a1.c(this.b, Float.hashCode(this.f77271a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("CornerRadiusDp(topLeft=", this.f77271a, ", topRight=", this.b, ", bottomRight="), this.f77272c, ", bottomLeft=", this.f77273d, ")");
    }
}
