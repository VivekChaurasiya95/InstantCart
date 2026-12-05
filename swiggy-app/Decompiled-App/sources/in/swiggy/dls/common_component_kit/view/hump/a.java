package in.swiggy.dls.common_component_kit.view.hump;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f79898a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f79900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f79901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f79902f;

    public a(float f2, float f3, float f4, float f5, float f6, int i2) {
        this.f79898a = f2;
        this.b = f3;
        this.f79899c = f4;
        this.f79900d = f5;
        this.f79901e = f6;
        this.f79902f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f79898a, aVar.f79898a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f79899c, aVar.f79899c) == 0 && Float.compare(this.f79900d, aVar.f79900d) == 0 && Float.compare(this.f79901e, aVar.f79901e) == 0 && this.f79902f == aVar.f79902f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f79902f) + a1.c(this.f79901e, a1.c(this.f79900d, a1.c(this.f79899c, a1.c(this.b, Float.hashCode(this.f79898a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("DineoutHumpDataModel(mainRadiusDp=", this.f79898a, ", cornerRadiusDp=", this.b, ", humpHeightDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f79899c, ", bottomLeftCornerRadiusDp=", this.f79900d, ", bottomRightCornerRadiusDp=");
        sbT.append(this.f79901e);
        sbT.append(", fillColor=");
        sbT.append(this.f79902f);
        sbT.append(")");
        return sbT.toString();
    }
}
