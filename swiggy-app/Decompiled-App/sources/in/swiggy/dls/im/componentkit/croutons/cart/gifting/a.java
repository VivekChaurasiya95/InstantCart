package in.swiggy.dls.im.componentkit.croutons.cart.gifting;

import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83538a;
    public final double b;

    public a(String str, double d2) {
        this.f83538a = str;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f83538a.equals(aVar.f83538a) && Double.compare(this.b, aVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.f83538a.hashCode() * 961);
    }

    public final String toString() {
        StringBuilder sbL = k.l("GiftingCartBaseCroutonData(priceQuantityText=", this.f83538a, this.b, ", savingsText=, price=");
        sbL.append(")");
        return sbL.toString();
    }
}
