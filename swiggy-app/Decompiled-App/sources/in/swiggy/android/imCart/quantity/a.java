package in.swiggy.android.imCart.quantity;

import defpackage.w;
import in.swiggy.android.instamart_base.product.Variation;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Variation f52438a;
    public final OpenItemIncrementEvent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f52439c;

    public a(Variation variation, OpenItemIncrementEvent openItemIncrementEvent, boolean z) {
        openItemIncrementEvent.getClass();
        this.f52438a = variation;
        this.b = openItemIncrementEvent;
        this.f52439c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f52438a.equals(aVar.f52438a) && this.b == aVar.b && this.f52439c == aVar.f52439c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + w.c((this.b.hashCode() + (this.f52438a.hashCode() * 31)) * 31, 31, this.f52439c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenItemIncrement(variation=");
        sb.append(this.f52438a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append(", showCrossSell=");
        return w.q(sb, this.f52439c, ", showAddAnimation=true)");
    }
}
