package in.swiggy.dls.im.componentkit.addbutton.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f83444a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83445c;

    public h(float f2, float f3, float f4) {
        this.f83444a = f2;
        this.b = f3;
        this.f83445c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f83444a, hVar.f83444a) == 0 && Float.compare(this.b, hVar.b) == 0 && Float.compare(this.f83445c, hVar.f83445c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f83445c) + a1.c(this.b, Float.hashCode(this.f83444a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f83445c, ")", w.t("QuantityLabelMetrics(fontSizeDp=", this.f83444a, ", lineHeightMultiplier=", this.b, ", letterSpacingEm="));
    }
}
