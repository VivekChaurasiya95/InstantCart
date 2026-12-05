package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77679a;

    public d1(float f2) {
        this.f77679a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && Float.compare(this.f77679a, ((d1) obj).f77679a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77679a);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("RigRestaurantCardVisibilityChanged(visibleFraction=", this.f77679a, ")");
    }
}
