package in.swiggy.android.dodineoutwidgets.viewmodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46686a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46688d;

    public b(int i2, int i3, int i4, int i5) {
        this.f46686a = i2;
        this.b = i3;
        this.f46687c = i4;
        this.f46688d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f46686a == bVar.f46686a && this.b == bVar.b && this.f46687c == bVar.f46687c && this.f46688d == bVar.f46688d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46688d) + l.b(this.f46687c, l.b(this.b, Integer.hashCode(this.f46686a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f46687c, this.f46688d, ", heightDp=", ")", w.u("BannerElementSize(widthPx=", ", heightPx=", this.f46686a, this.b, ", widthDp="));
    }
}
