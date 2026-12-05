package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantCardExtraActionType f76829a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76830c;

    public e0(RestaurantCardExtraActionType restaurantCardExtraActionType, String str, String str2) {
        restaurantCardExtraActionType.getClass();
        this.f76829a = restaurantCardExtraActionType;
        this.b = str;
        this.f76830c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f76829a == e0Var.f76829a && this.b.equals(e0Var.b) && this.f76830c.equals(e0Var.f76830c);
    }

    public final int hashCode() {
        return this.f76830c.hashCode() + defpackage.w.b(this.f76829a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantCardExtraAction(type=");
        sb.append(this.f76829a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f76830c, ")");
    }
}
