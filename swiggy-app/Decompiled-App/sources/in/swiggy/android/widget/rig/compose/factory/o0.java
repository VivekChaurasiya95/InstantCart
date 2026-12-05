package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f77556a;
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.e b;

    public o0(ListingMenuItem listingMenuItem, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.e eVar) {
        this.f77556a = listingMenuItem;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f77556a.equals(o0Var.f77556a) && this.b.equals(o0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77556a.hashCode() * 31);
    }

    public final String toString() {
        return "DishOccurrence(item=" + this.f77556a + ", child=" + this.b + ")";
    }
}
