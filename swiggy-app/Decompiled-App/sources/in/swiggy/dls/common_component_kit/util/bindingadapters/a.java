package in.swiggy.dls.common_component_kit.util.bindingadapters;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79767a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79769d;

    public a(int i2, int i3, int i4, int i5) {
        this.f79767a = i2;
        this.b = i3;
        this.f79768c = i4;
        this.f79769d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f79767a == aVar.f79767a && this.b == aVar.b && this.f79768c == aVar.f79768c && this.f79769d == aVar.f79769d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f79769d) + l.b(this.f79768c, l.b(this.b, Integer.hashCode(this.f79767a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f79768c, this.f79769d, ", bottom=", ")", w.u("InitialPadding(left=", ", top=", this.f79767a, this.b, ", right="));
    }
}
