package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RigRestaurantCardExplicitSignalAction f77706a;

    public h0(RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction) {
        rigRestaurantCardExplicitSignalAction.getClass();
        this.f77706a = rigRestaurantCardExplicitSignalAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && this.f77706a == ((h0) obj).f77706a;
    }

    public final int hashCode() {
        return this.f77706a.hashCode();
    }

    public final String toString() {
        return "RigRestaurantCardExplicitSignalActionClick(action=" + this.f77706a + ")";
    }
}
