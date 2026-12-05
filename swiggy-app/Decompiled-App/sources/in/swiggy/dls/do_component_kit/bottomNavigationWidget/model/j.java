package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82423a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82425d;

    public j(int i2, int i3, int i4, int i5) {
        this.f82423a = i2;
        this.b = i3;
        this.f82424c = i4;
        this.f82425d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f82423a == jVar.f82423a && this.b == jVar.b && this.f82424c == jVar.f82424c && this.f82425d == jVar.f82425d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82425d) + l.b(this.f82424c, l.b(this.b, Integer.hashCode(this.f82423a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f82424c, this.f82425d, ", bottom=", ")", w.u("WidgetMargin(left=", ", top=", this.f82423a, this.b, ", right="));
    }
}
