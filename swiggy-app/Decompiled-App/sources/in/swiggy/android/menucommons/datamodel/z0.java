package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56126a;

    public z0(boolean z) {
        this.f56126a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && this.f56126a == ((z0) obj).f56126a;
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.f56126a) * 31) + 731941717;
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("UpdateBottomSheetDraggingBehavior(isDraggable=", ", tag=MenuFragmentViewModel)", this.f56126a);
    }
}
