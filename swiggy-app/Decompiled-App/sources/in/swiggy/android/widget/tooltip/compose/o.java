package in.swiggy.android.widget.tooltip.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78933a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f78935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f78936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f78937f;

    public o(float f2, float f3, float f4, boolean z, boolean z2, boolean z3) {
        this.f78933a = f2;
        this.b = f3;
        this.f78934c = f4;
        this.f78935d = z;
        this.f78936e = z2;
        this.f78937f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f78933a, oVar.f78933a) == 0 && Float.compare(this.b, oVar.b) == 0 && Float.compare(this.f78934c, oVar.f78934c) == 0 && this.f78935d == oVar.f78935d && this.f78936e == oVar.f78936e && this.f78937f == oVar.f78937f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f78937f) + w.c(w.c(a1.c(this.f78934c, a1.c(this.b, Float.hashCode(this.f78933a) * 31, 31), 31), 31, this.f78935d), 31, this.f78936e);
    }

    public final String toString() {
        StringBuilder sbT = w.t("SpotlightTooltipPosition(x=", this.f78933a, ", y=", this.b, ", arrowOffset=");
        com.appsflyer.internal.k.z(sbT, this.f78934c, ", isArrowPointingUp=", this.f78935d, ", isLeftClamped=");
        return com.appsflyer.internal.k.k(sbT, this.f78936e, ", isRightClamped=", this.f78937f, ")");
    }
}
