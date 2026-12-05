package in.swiggy.android.dls.textview;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45214a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45216d;

    public j(float f2, float f3, float f4, float f5) {
        this.f45214a = f2;
        this.b = f3;
        this.f45215c = f4;
        this.f45216d = f5;
    }

    public final float a() {
        return this.f45215c;
    }

    public final float b() {
        return this.f45216d;
    }

    public final float c() {
        return this.f45214a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f45214a, jVar.f45214a) == 0 && Float.compare(this.b, jVar.b) == 0 && Float.compare(this.f45215c, jVar.f45215c) == 0 && Float.compare(this.f45216d, jVar.f45216d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f45216d) + a1.c(this.f45215c, a1.c(this.b, Float.hashCode(this.f45214a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("GradientEndpoints(startX=", this.f45214a, ", startY=", this.b, ", endX="), this.f45215c, ", endY=", this.f45216d, ")");
    }
}
