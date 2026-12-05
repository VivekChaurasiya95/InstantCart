package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77141a;
    public final RestaurantCardExtraActionType b;

    public x(String str, RestaurantCardExtraActionType restaurantCardExtraActionType) {
        str.getClass();
        restaurantCardExtraActionType.getClass();
        this.f77141a = str;
        this.b = restaurantCardExtraActionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f77141a, xVar.f77141a) && this.b == xVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77141a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtraActionTap(restaurantId=" + this.f77141a + ", type=" + this.b + ")";
    }
}
