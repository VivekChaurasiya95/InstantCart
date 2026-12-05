package in.swiggy.android.listingkit.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55439a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55441d;

    public a(float f2, int i2, int i3, int i4) {
        this.f55439a = i2;
        this.b = f2;
        this.f55440c = i3;
        this.f55441d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f55439a == aVar.f55439a && Float.compare(this.b, aVar.b) == 0 && this.f55440c == aVar.f55440c && this.f55441d == aVar.f55441d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55441d) + l.b(this.f55440c, a1.c(this.b, Integer.hashCode(this.f55439a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelBindingAdapterAttributes(backgroundColor=");
        sb.append(this.f55439a);
        sb.append(", cornerRadius=");
        sb.append(this.b);
        sb.append(", strokeColor=");
        return androidx.compose.ui.unit.a.h(this.f55440c, this.f55441d, ", strokeWidth=", ")", sb);
    }
}
