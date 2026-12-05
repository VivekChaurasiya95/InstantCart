package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75245a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75247d;

    public a(int i2, int i3, int i4, int i5) {
        this.f75245a = i2;
        this.b = i3;
        this.f75246c = i4;
        this.f75247d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f75245a == aVar.f75245a && this.b == aVar.b && this.f75246c == aVar.f75246c && this.f75247d == aVar.f75247d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f75247d) + androidx.camera.camera2.internal.l.b(this.f75246c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f75245a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f75246c, this.f75247d, ", height=", ")", w.u("MenuFilterAnchorBounds(left=", ", top=", this.f75245a, this.b, ", width="));
    }
}
