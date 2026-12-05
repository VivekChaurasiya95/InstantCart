package in.swiggy.dls.componentkit.scenes.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81958a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81960d;

    public d(int i2, int i3, int i4, int i5) {
        this.f81958a = i2;
        this.b = i3;
        this.f81959c = i4;
        this.f81960d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81958a == dVar.f81958a && this.b == dVar.b && this.f81959c == dVar.f81959c && this.f81960d == dVar.f81960d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81960d) + l.b(this.f81959c, l.b(this.b, Integer.hashCode(this.f81958a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f81959c, this.f81960d, ", right=", ")", w.u("CountDownTimerBorderColors(top=", ", bottom=", this.f81958a, this.b, ", left="));
    }
}
