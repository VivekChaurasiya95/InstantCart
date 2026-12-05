package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76817a;
    public final RestaurantCardExtraActionType b;

    public a1(String str, RestaurantCardExtraActionType restaurantCardExtraActionType) {
        str.getClass();
        restaurantCardExtraActionType.getClass();
        this.f76817a = str;
        this.b = restaurantCardExtraActionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.f76817a, a1Var.f76817a) && this.b == a1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f76817a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtraActionTap(restaurantId=" + this.f76817a + ", type=" + this.b + ")";
    }
}
