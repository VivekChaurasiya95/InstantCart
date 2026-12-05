package in.swiggy.android.widget.entity.masthead.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71332a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71334d;

    public k(float f2, float f3, float f4, float f5) {
        this.f71332a = f2;
        this.b = f3;
        this.f71333c = f4;
        this.f71334d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f71332a, kVar.f71332a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.f71333c, kVar.f71333c) == 0 && Float.compare(this.f71334d, kVar.f71334d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f71334d) + a1.c(this.f71333c, a1.c(this.b, Float.hashCode(this.f71332a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("MastheadCornerRadiusDp(topLeft=", this.f71332a, ", topRight=", this.b, ", bottomRight="), this.f71333c, ", bottomLeft=", this.f71334d, ")");
    }
}
