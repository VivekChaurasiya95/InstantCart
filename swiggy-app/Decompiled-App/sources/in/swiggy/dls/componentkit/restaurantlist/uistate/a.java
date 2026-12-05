package in.swiggy.dls.componentkit.restaurantlist.uistate;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81923a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f81926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81927f;

    public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f81923a = z;
        this.b = z2;
        this.f81924c = z3;
        this.f81925d = z4;
        this.f81926e = z5;
        this.f81927f = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81923a == aVar.f81923a && this.b == aVar.b && this.f81924c == aVar.f81924c && this.f81925d == aVar.f81925d && this.f81926e == aVar.f81926e && this.f81927f == aVar.f81927f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81927f) + w.c(w.c(w.c(w.c(Boolean.hashCode(this.f81923a) * 31, 31, this.b), 31, this.f81924c), 31, this.f81925d), 31, this.f81926e);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("RestaurantListUIState(isOfferVisible=", ", isCalloutVisible=", ", isOneLabelVisible=", this.f81923a, this.b);
        com.airbnb.lottie.compose.a.A(sbQ, this.f81924c, ", isFreeDeliveryVisible=", this.f81925d, ", isPromotedVisible=");
        return k.k(sbQ, this.f81926e, ", isSpecialVisible=", this.f81927f, ")");
    }
}
