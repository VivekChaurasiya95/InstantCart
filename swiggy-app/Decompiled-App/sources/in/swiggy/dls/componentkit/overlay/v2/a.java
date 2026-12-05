package in.swiggy.dls.componentkit.overlay.v2;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.textview.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f81492a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81494d;

    public a(q qVar, int i2, int i3, int i4) {
        this.f81492a = qVar;
        this.b = i2;
        this.f81493c = i3;
        this.f81494d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81492a.equals(aVar.f81492a) && this.b == aVar.b && this.f81493c == aVar.f81493c && this.f81494d == aVar.f81494d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81494d) + l.b(this.f81493c, l.b(this.b, this.f81492a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferContainerConfig(offer=");
        sb.append(this.f81492a);
        sb.append(", colorResourceForDivider=");
        sb.append(this.b);
        sb.append(", containerPadding=");
        return androidx.compose.ui.unit.a.h(this.f81493c, this.f81494d, ", bottomMargin=", ")", sb);
    }
}
