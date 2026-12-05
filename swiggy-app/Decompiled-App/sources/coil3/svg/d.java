package coil3.svg;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13854a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f13856d;

    public d(float f2, float f3, float f4, float f5) {
        this.f13854a = f2;
        this.b = f3;
        this.f13855c = f4;
        this.f13856d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f13854a, dVar.f13854a) == 0 && Float.compare(this.b, dVar.b) == 0 && Float.compare(this.f13855c, dVar.f13855c) == 0 && Float.compare(this.f13856d, dVar.f13856d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13856d) + a1.c(this.f13855c, a1.c(this.b, Float.hashCode(this.f13854a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("ViewBox(left=", this.f13854a, ", top=", this.b, ", right="), this.f13855c, ", bottom=", this.f13856d, ")");
    }
}
