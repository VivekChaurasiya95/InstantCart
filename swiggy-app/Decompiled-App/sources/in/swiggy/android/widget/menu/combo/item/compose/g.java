package in.swiggy.android.widget.menu.combo.item.compose;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f74976a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74978d;

    public g(int i2, float f2, float f3, int i3) {
        this.f74976a = f2;
        this.b = f3;
        this.f74977c = i2;
        this.f74978d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return androidx.compose.ui.unit.g.c(this.f74976a, gVar.f74976a) && androidx.compose.ui.unit.g.c(this.b, gVar.b) && this.f74977c == gVar.f74977c && this.f74978d == gVar.f74978d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f74978d) + l.b(this.f74977c, a1.c(this.b, Float.hashCode(this.f74976a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f74977c, this.f74978d, ", sourceHeightPx=", ")", w.w("ResolvedComboImageSize(width=", androidx.compose.ui.unit.g.d(this.f74976a), ", height=", androidx.compose.ui.unit.g.d(this.b), ", sourceWidthPx="));
    }
}
