package in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f82844a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f82845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f82846d;

    public a(float f2, float f3, float f4, float f5) {
        this.f82844a = f2;
        this.b = f3;
        this.f82845c = f4;
        this.f82846d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f82844a, aVar.f82844a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f82845c, aVar.f82845c) == 0 && Float.compare(this.f82846d, aVar.f82846d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f82846d) + a1.c(this.f82845c, a1.c(this.b, Float.hashCode(this.f82844a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("DynamicArcData(arcStartAngle=", this.f82844a, ", arcSweep=", this.b, ", textStartAngle="), this.f82845c, ", textSweep=", this.f82846d, ")");
    }
}
