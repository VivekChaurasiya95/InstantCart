package in.swiggy.dls.componentkit.restaurantcollection.uistate;

import com.appsflyer.internal.k;
import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81826a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81828d;

    public a(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f81826a = z;
        this.b = z2;
        this.f81827c = z3;
        this.f81828d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81826a == aVar.f81826a && this.b == aVar.b && this.f81827c == aVar.f81827c && this.f81828d == aVar.f81828d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81828d) + w.c(w.c(Boolean.hashCode(this.f81826a) * 31, 31, this.b), 31, this.f81827c);
    }

    public final String toString() {
        return k.k(x0.q("RestaurantCollectionUIState(isOfferVisible=", ", isOneLabelVisible=", ", isPromotedVisible=", this.f81826a, this.b), this.f81827c, ", isSpecialVisible=", this.f81828d, ")");
    }
}
