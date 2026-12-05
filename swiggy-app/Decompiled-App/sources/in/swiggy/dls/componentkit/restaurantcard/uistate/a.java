package in.swiggy.dls.componentkit.restaurantcard.uistate;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81801a;
    public final boolean b;

    public a(boolean z, boolean z2) {
        this.f81801a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81801a == aVar.f81801a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f81801a) * 31);
    }

    public final String toString() {
        return "RestaurantCardUIState(isOffersVisible=" + this.f81801a + ", isAdTagVisible=" + this.b + ")";
    }
}
