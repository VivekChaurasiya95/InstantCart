package in.swiggy.android.widget.horizontal.menu.item.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73172a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73173c;

    public g(int i2, int i3, boolean z) {
        this.f73172a = i2;
        this.b = i3;
        this.f73173c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73172a == gVar.f73172a && this.b == gVar.b && this.f73173c == gVar.f73173c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73173c) + l.b(this.b, Integer.hashCode(this.f73172a) * 31, 31);
    }

    public final String toString() {
        return w.q(w.u("HorizontalMenuItemPriceComparisonFlip(index=", ", completedFlips=", this.f73172a, this.b, ", reachedMax="), this.f73173c, ")");
    }
}
