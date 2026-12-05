package in.swiggy.android.food.pmm;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f51032a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51034d;

    public h(int i2, int i3, int i4, int i5) {
        this.f51032a = i2;
        this.b = i3;
        this.f51033c = i4;
        this.f51034d = i5;
    }

    public static h a(h hVar, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = hVar.f51032a;
        }
        int i5 = hVar.f51033c;
        int i6 = hVar.f51034d;
        hVar.getClass();
        return new h(i2, i3, i5, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f51032a == hVar.f51032a && this.b == hVar.b && this.f51033c == hVar.f51033c && this.f51034d == hVar.f51034d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f51034d) + androidx.camera.camera2.internal.l.b(this.f51033c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f51032a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f51033c, this.f51034d, ", height=", ")", w.u("SearchBarBounds(start=", ", end=", this.f51032a, this.b, ", top="));
    }
}
