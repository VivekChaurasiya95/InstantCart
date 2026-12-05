package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66904a;

    public v0(float f2) {
        this.f66904a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && Float.compare(this.f66904a, ((v0) obj).f66904a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f66904a);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("UpdateImmersiveAdsFabMarginWithHalfCardOffset(slideOffset=", this.f66904a, ")");
    }
}
