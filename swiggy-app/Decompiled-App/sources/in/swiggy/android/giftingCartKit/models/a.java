package in.swiggy.android.giftingCartKit.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.i f51673a;
    public final in.swiggy.android.repositories.cart.interfaces.cart.a b;

    public a(in.swiggy.android.imCart.data.i iVar, in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        this.f51673a = iVar;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51673a, aVar.f51673a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        in.swiggy.android.imCart.data.i iVar = this.f51673a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.b;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "GiftingCartData(imCart=" + this.f51673a + ", foodCart=" + this.b + ")";
    }
}
