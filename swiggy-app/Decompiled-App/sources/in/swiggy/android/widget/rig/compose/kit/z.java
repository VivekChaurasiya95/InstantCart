package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77851a;
    public final RigRestaurantCardCarouselChangeSource b;

    public z(int i2, RigRestaurantCardCarouselChangeSource rigRestaurantCardCarouselChangeSource) {
        rigRestaurantCardCarouselChangeSource.getClass();
        this.f77851a = i2;
        this.b = rigRestaurantCardCarouselChangeSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f77851a == zVar.f77851a && this.b == zVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f77851a) * 31);
    }

    public final String toString() {
        return "RigRestaurantCardCarouselPageImpression(index=" + this.f77851a + ", source=" + this.b + ")";
    }
}
