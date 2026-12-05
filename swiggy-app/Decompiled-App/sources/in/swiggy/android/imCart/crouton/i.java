package in.swiggy.android.imCart.crouton;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f52129a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52131d;

    public i(double d2, double d3, int i2, int i3) {
        this.f52129a = d2;
        this.b = d3;
        this.f52130c = i2;
        this.f52131d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Double.compare(this.f52129a, iVar.f52129a) == 0 && Double.compare(this.b, iVar.b) == 0 && this.f52130c == iVar.f52130c && this.f52131d == iVar.f52131d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f52131d) + androidx.camera.camera2.internal.l.b(this.f52130c, a1.b(this.b, Double.hashCode(this.f52129a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = a1.p("CroutonPriceData(price=", ", savings=", this.f52129a);
        sbP.append(this.b);
        sbP.append(", rawItemCount=");
        sbP.append(this.f52130c);
        sbP.append(", inStockItemCount=");
        sbP.append(this.f52131d);
        sbP.append(")");
        return sbP.toString();
    }
}
