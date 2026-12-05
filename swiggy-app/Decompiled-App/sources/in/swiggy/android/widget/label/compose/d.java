package in.swiggy.android.widget.label.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f74563a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f74564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f74565d;

    public d(float f2, float f3, float f4, float f5) {
        this.f74563a = f2;
        this.b = f3;
        this.f74564c = f4;
        this.f74565d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f74563a, dVar.f74563a) == 0 && Float.compare(this.b, dVar.b) == 0 && Float.compare(this.f74564c, dVar.f74564c) == 0 && Float.compare(this.f74565d, dVar.f74565d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f74565d) + a1.c(this.f74564c, a1.c(this.b, Float.hashCode(this.f74563a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("LabelSpacing(startDp=", this.f74563a, ", topDp=", this.b, ", endDp="), this.f74564c, ", bottomDp=", this.f74565d, ")");
    }
}
